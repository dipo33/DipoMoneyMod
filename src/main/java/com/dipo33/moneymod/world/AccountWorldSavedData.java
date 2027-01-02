package com.dipo33.moneymod.world;

import com.dipo33.moneymod.MoneyMod;
import net.minecraft.nbt.CompressedStreamTools;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.World;
import net.minecraft.world.dimension.DimensionType;
import net.minecraft.world.storage.WorldSavedData;
import net.minecraft.world.storage.WorldSavedDataStorage;
import net.minecraftforge.common.util.Constants;
import org.apache.logging.log4j.util.TriConsumer;

import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.function.Function;
import javax.annotation.Nullable;

public class AccountWorldSavedData extends WorldSavedData {

    private static final String DATA_NAME = MoneyMod.MOD_ID + "_AccountData";
    private static final int STARTING_BALANCE = 50000;

    private final Map<UUID, PlayerAccount> accounts = new HashMap<>();
    private final Map<Integer, String> pinCodes = new HashMap<>();
    private int nextCardID = 0;

    /**
     * The game loads saved data through this constructor.
     */
    public AccountWorldSavedData(String name) {
        super(name);
    }

    /**
     * Accounts are shared by all dimensions, so they are stored as the overworld's data.
     */
    public static AccountWorldSavedData get(World world) {
        final WorldSavedDataStorage storage = Objects.requireNonNull(world.getMapStorage());
        AccountWorldSavedData data = storage.func_212426_a(DimensionType.OVERWORLD, AccountWorldSavedData::new, DATA_NAME);
        if (data == null) {
            data = new AccountWorldSavedData(DATA_NAME);
            storage.func_212424_a(DimensionType.OVERWORLD, DATA_NAME, data);
        }
        return data;
    }

    /**
     * The game starts over with empty data when it can't read the file, and would then save that over the accounts.
     * Must be called before the accounts are first used.
     */
    public static void verifyIntegrity(MinecraftServer server) {
        final Path file = server.getWorld(DimensionType.OVERWORLD).getSaveHandler().getWorldDirectory().toPath()
            .resolve("data").resolve(DATA_NAME + ".dat");
        if (!Files.exists(file))
            return;

        try (InputStream in = Files.newInputStream(file)) {
            CompressedStreamTools.readCompressed(in);
        } catch (Exception e) {
            abort(file, e);
        }
    }

    private static void abort(Path file, Exception e) {
        throw new IllegalStateException("Dipo's Money Mod could not read the bank accounts from:\n" + file.toAbsolutePath()
            + "\n\nThe world was not loaded. Repair the file, or move it away to give up the accounts in it.", e);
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
        nbt.getList(nbtKey, Constants.NBT.TAG_COMPOUND).forEach(entry ->
            map.put(keyReader.apply((NBTTagCompound) entry), valueReader.apply((NBTTagCompound) entry))
        );
    }

    private <K, V> NBTTagList writeMap(Map<K, V> map, TriConsumer<NBTTagCompound, K, V> writer) {
        NBTTagList list = new NBTTagList();
        map.forEach((key, value) -> {
            NBTTagCompound entry = new NBTTagCompound();
            writer.accept(entry, key, value);
            list.add(entry);
        });
        return list;
    }

    @Override
    public void read(NBTTagCompound nbt) {
        this.nextCardID = nbt.getInt("NextCardID");
        readMap(nbt, "Accounts", accounts,
            entry -> entry.getUniqueId("Player"),
            entry -> new PlayerAccount(entry.getString("PlayerName"), entry.getInt("Balance"))
        );
        readMap(nbt, "PinCodes", pinCodes,
            entry -> entry.getInt("CardNumber"),
            entry -> entry.getString("PIN")
        );
    }

    @Override
    public NBTTagCompound write(NBTTagCompound compound) {
        compound.setInt("NextCardID", this.nextCardID);
        compound.setTag("Accounts", writeMap(accounts, (entry, player, account) -> {
            entry.setUniqueId("Player", player);
            entry.setString("PlayerName", account.getPlayerName());
            entry.setInt("Balance", account.getBalance());
        }));
        compound.setTag("PinCodes", writeMap(pinCodes, (entry, cardNumber, pinCode) -> {
            entry.setInt("CardNumber", cardNumber);
            entry.setString("PIN", pinCode);
        }));
        return compound;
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
}
