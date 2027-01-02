package com.dipo33.moneymod.world;

import com.dipo33.moneymod.MoneyMod;
import com.dipo33.moneymod.util.NbtUtils;
import com.dipo33.moneymod.util.TriConsumer;
import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import com.google.gson.stream.JsonReader;
import cpw.mods.fml.common.StartupQuery;
import net.minecraft.nbt.CompressedStreamTools;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.world.World;
import net.minecraft.world.WorldSavedData;
import net.minecraft.world.storage.MapStorage;
import net.minecraftforge.common.util.Constants;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import javax.annotation.Nullable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.function.Function;

public class AccountWorldSavedData extends WorldSavedData {

    private static final String DATA_NAME = MoneyMod.MOD_ID + "_AccountData";
    private static final int STARTING_BALANCE = 50000;
    private static final Logger LOGGER = LogManager.getLogger();

    private final Map<UUID, PlayerAccount> accounts = new HashMap<>();
    private final Map<Integer, String> pinCodes = new HashMap<>();
    private int nextCardID = 0;

    private boolean oldBalancesImported;

    /**
     * The game loads saved data through this constructor.
     */
    public AccountWorldSavedData(String name) {
        super(name);
    }

    /**
     * The map storage is shared by all dimensions.
     */
    public static AccountWorldSavedData get(World world) {
        final MapStorage storage = world.mapStorage;
        AccountWorldSavedData data = (AccountWorldSavedData) storage.loadData(AccountWorldSavedData.class, DATA_NAME);
        if (data == null) {
            data = new AccountWorldSavedData(DATA_NAME);
            storage.setData(DATA_NAME, data);
        }
        return data;
    }

    /**
     * The game starts over with empty data when it can't read the file, and would then save that over the accounts.
     * Must be called before the accounts are first used.
     */
    public static void verifyIntegrity(World world) {
        final File file = new File(new File(world.getSaveHandler().getWorldDirectory(), "data"), DATA_NAME + ".dat");
        if (!file.exists())
            return;

        try (InputStream in = Files.newInputStream(file.toPath())) {
            CompressedStreamTools.readCompressed(in);
        } catch (Exception e) {
            abort(file, e);
        }
    }

    private static void abort(File file, Exception e) {
        LOGGER.error("Could not read bank accounts from {}", file, e);
        StartupQuery.notify("Dipo's Money Mod could not read the bank accounts from:\n" + file.getAbsolutePath()
            + "\n\nThe world was not loaded. Repair the file, or move it away to give up the accounts in it.");
        StartupQuery.abort();
    }

    public boolean hasAccount(UUID player) {
        return accounts.containsKey(player);
    }

    public String getPlayerName(UUID player) {
        return accounts.get(player).getPlayerName();
    }

    public int getBalance(UUID player) {
        return accounts.get(player).getBalance();
    }

    public void setBalance(UUID player, int balance) {
        accounts.get(player).setBalance(balance);
        this.markDirty();
    }

    public void deposit(UUID player, int amount) {
        accounts.get(player).deposit(amount);
        this.markDirty();
    }

    public void withdraw(UUID player, int amount) {
        accounts.get(player).withdraw(amount);
        this.markDirty();
    }

    /**
     * @return whether a new account was created
     */
    public boolean createAccount(UUID player, String name) {
        if (accounts.containsKey(player)) {
            Migration.nameImportedAccount(this, player, name);
            return false;
        }
        accounts.put(player, new PlayerAccount(name));
        this.markDirty();
        return true;
    }

    public int getNextCardID() {
        this.markDirty();
        return this.nextCardID++;
    }

    @Nullable
    public String getCardPIN(int cardNumber) {
        return pinCodes.get(cardNumber);
    }

    public void setCardPIN(int cardNumber, String pinCode) {
        this.pinCodes.put(cardNumber, pinCode);
        this.markDirty();
    }

    private <K, V> void readMap(NBTTagCompound nbt, String nbtKey, Map<K, V> map,
                                Function<NBTTagCompound, K> keyReader, Function<NBTTagCompound, V> valueReader) {
        map.clear();
        final NBTTagList list = nbt.getTagList(nbtKey, Constants.NBT.TAG_COMPOUND);
        for (int i = 0; i < list.tagCount(); i++) {
            final NBTTagCompound entry = list.getCompoundTagAt(i);
            map.put(keyReader.apply(entry), valueReader.apply(entry));
        }
    }

    private <K, V> NBTTagList writeMap(Map<K, V> map, TriConsumer<NBTTagCompound, K, V> writer) {
        NBTTagList list = new NBTTagList();
        map.forEach((key, value) -> {
            NBTTagCompound entry = new NBTTagCompound();
            writer.accept(entry, key, value);
            list.appendTag(entry);
        });
        return list;
    }

    @Override
    public void readFromNBT(NBTTagCompound nbt) {
        this.nextCardID = nbt.getInteger("NextCardID");
        this.oldBalancesImported = nbt.getBoolean("OldBalancesImported");
        readMap(nbt, "Accounts", accounts,
            entry -> NbtUtils.getUniqueId(entry, "Player"),
            entry -> new PlayerAccount(entry.getString("PlayerName"), entry.getInteger("Balance"))
        );
        readMap(nbt, "PinCodes", pinCodes,
            entry -> entry.getInteger("CardNumber"),
            entry -> entry.getString("PIN")
        );
    }

    @Override
    public void writeToNBT(NBTTagCompound compound) {
        compound.setInteger("NextCardID", this.nextCardID);
        compound.setTag("Accounts", writeMap(accounts, (entry, player, account) -> {
            NbtUtils.setUniqueId(entry, "Player", player);
            entry.setString("PlayerName", account.getPlayerName());
            entry.setInteger("Balance", account.getBalance());
        }));
        compound.setTag("PinCodes", writeMap(pinCodes, (entry, cardNumber, pinCode) -> {
            entry.setInteger("CardNumber", cardNumber);
            entry.setString("PIN", pinCode);
        }));
        compound.setBoolean("OldBalancesImported", this.oldBalancesImported);
    }

    static class PlayerAccount {

        private String playerName;
        private int balance;

        public PlayerAccount(String playerName, int balance) {
            this.playerName = playerName;
            this.balance = balance;
        }

        public PlayerAccount(String playerName) {
            this(playerName, STARTING_BALANCE);
        }

        public String getPlayerName() {
            return playerName;
        }

        public void setPlayerName(String playerName) {
            this.playerName = playerName;
        }

        public int getBalance() {
            return balance;
        }

        public void setBalance(int balance) {
            this.balance = balance;
        }

        public void deposit(int amount) {
            this.balance += amount;
        }

        public void withdraw(int amount) {
            balance -= Math.max(Math.min(amount, balance), 0);
        }
    }

    /**
     * One-time import of the balances that older versions kept in a JSON file.
     */
    public static final class Migration {

        private static final String BALANCE_SUFFIX = ".Balance";

        private Migration() {
        }

        /**
         * Imports the old balances once and leaves the file in place as a backup.
         * Stops the world from loading if the accounts can't be read, so that nobody starts over by accident.
         */
        public static void run(World world) {
            final File worldFolder = world.getSaveHandler().getWorldDirectory();
            final File oldFile = new File(new File(worldFolder, "dipomoney"), "Players.json");

            final AccountWorldSavedData data = get(world);
            if (data.oldBalancesImported)
                return;

            if (oldFile.exists()) {
                try {
                    final Map<UUID, PlayerAccount> imported = load(oldFile);
                    data.accounts.putAll(imported);
                    LOGGER.info("Imported {} bank accounts from {}", imported.size(), oldFile);
                } catch (Exception e) {
                    abort(oldFile, e);
                }
            }
            data.oldBalancesImported = true;
            data.markDirty();
        }

        /**
         * The old file had no names, so an imported account gets one when its owner is next seen.
         */
        private static void nameImportedAccount(AccountWorldSavedData data, UUID player, String name) {
            final PlayerAccount account = data.accounts.get(player);
            if (account.getPlayerName().isEmpty()) {
                account.setPlayerName(name);
                data.markDirty();
            }
        }

        /**
         * The file is a flat JSON object with "<player id>.Balance" keys.
         */
        private static Map<UUID, PlayerAccount> load(File file) throws IOException {
            final Map<UUID, PlayerAccount> loaded = new HashMap<>();
            try (Reader reader = Files.newBufferedReader(file.toPath(), StandardCharsets.UTF_8)) {
                for (Map.Entry<String, JsonElement> entry : new JsonParser().parse(new JsonReader(reader)).getAsJsonObject().entrySet()) {
                    final String key = entry.getKey();
                    if (key.endsWith(BALANCE_SUFFIX)) {
                        final UUID player = UUID.fromString(key.substring(0, key.length() - BALANCE_SUFFIX.length()));
                        loaded.put(player, new PlayerAccount("", entry.getValue().getAsInt()));
                    }
                }
            }
            return loaded;
        }
    }
}
