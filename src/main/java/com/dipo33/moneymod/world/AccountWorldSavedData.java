package com.dipo33.moneymod.world;

import com.dipo33.moneymod.MoneyMod;
import net.minecraft.nbt.CompoundNBT;
import net.minecraft.nbt.CompressedStreamTools;
import net.minecraft.nbt.ListNBT;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.World;
import net.minecraft.world.dimension.DimensionType;
import net.minecraft.world.server.ServerWorld;
import net.minecraft.world.storage.WorldSavedData;
import net.minecraftforge.common.util.Constants;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.util.TriConsumer;

import javax.annotation.Nullable;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.FileVisitResult;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.SimpleFileVisitor;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.function.Function;

public class AccountWorldSavedData extends WorldSavedData {

    private static final String DATA_NAME = MoneyMod.MOD_ID + "_AccountData";
    private static final int STARTING_BALANCE = 50000;

    private final Map<UUID, PlayerAccount> accounts = new HashMap<>();
    private final Map<Integer, String> pinCodes = new HashMap<>();
    private int nextCardID = 0;

    private boolean dimensionsMerged;

    public AccountWorldSavedData() {
        super(DATA_NAME);
    }

    public static AccountWorldSavedData get(World world) {
        return get((ServerWorld) world);
    }

    /**
     * Accounts are shared by all dimensions, so they live in the overworld's data.
     */
    public static AccountWorldSavedData get(ServerWorld world) {
        return get(world.getServer());
    }

    private static AccountWorldSavedData get(MinecraftServer server) {
        return server.getWorld(DimensionType.OVERWORLD).getSavedData().getOrCreate(AccountWorldSavedData::new, DATA_NAME);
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

    private <K, V> void readMap(CompoundNBT nbt, String nbtKey, Map<K, V> map,
                                Function<CompoundNBT, K> keyReader, Function<CompoundNBT, V> valueReader) {
        map.clear();
        nbt.getList(nbtKey, Constants.NBT.TAG_COMPOUND).forEach(entry ->
            map.put(keyReader.apply((CompoundNBT) entry), valueReader.apply((CompoundNBT) entry))
        );
    }

    private <K, V> ListNBT writeMap(Map<K, V> map, TriConsumer<CompoundNBT, K, V> writer) {
        ListNBT list = new ListNBT();
        map.forEach((key, value) -> {
            CompoundNBT entry = new CompoundNBT();
            writer.accept(entry, key, value);
            list.add(entry);
        });
        return list;
    }

    @Override
    public void read(CompoundNBT nbt) {
        this.nextCardID = nbt.getInt("NextCardID");
        this.dimensionsMerged = nbt.getBoolean("DimensionsMerged");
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
    public CompoundNBT write(CompoundNBT compound) {
        compound.putInt("NextCardID", this.nextCardID);
        compound.put("Accounts", writeMap(accounts, (entry, player, account) -> {
            entry.putUniqueId("Player", player);
            entry.putString("PlayerName", account.getPlayerName());
            entry.putInt("Balance", account.getBalance());
        }));
        compound.put("PinCodes", writeMap(pinCodes, (entry, cardNumber, pinCode) -> {
            entry.putInt("CardNumber", cardNumber);
            entry.putString("PIN", pinCode);
        }));
        compound.putBoolean("DimensionsMerged", this.dimensionsMerged);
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

    /**
     * One-time move from a separate set of accounts per dimension to a single shared one.
     */
    public static final class Migration {

        private static final Logger LOGGER = LogManager.getLogger();

        private Migration() {
        }

        /**
         * Older versions kept a separate set of accounts in every dimension. Adds them to the overworld's once.
         * The old files are left in place as a backup.
         */
        public static void run(MinecraftServer server) {
            final AccountWorldSavedData data = get(server);
            if (data.dimensionsMerged)
                return;

            final Path worldFolder = server.getWorld(DimensionType.OVERWORLD).getSaveHandler().getWorldDirectory().toPath().normalize();
            final Path overworldFile = worldFolder.resolve("data").resolve(DATA_NAME + ".dat");
            final List<AccountWorldSavedData> others = new ArrayList<>();
            try {
                for (Path file : findDataFiles(worldFolder)) {
                    if (!file.equals(overworldFile)) {
                        others.add(load(file));
                        LOGGER.info("Merging bank accounts from {}", file);
                    }
                }
            } catch (Exception e) {
                LOGGER.error("Could not read all bank account files, nothing was merged. Will retry on the next start.", e);
                return;
            }

            merge(data, others);
            data.dimensionsMerged = true;
            data.markDirty();
        }

        private static List<Path> findDataFiles(Path worldFolder) throws IOException {
            final List<Path> files = new ArrayList<>();
            Files.walkFileTree(worldFolder, new SimpleFileVisitor<Path>() {
                @Override
                public FileVisitResult preVisitDirectory(Path dir, BasicFileAttributes attrs) {
                    // A subfolder with its own level.dat is a copy of a world, not a dimension.
                    return !dir.equals(worldFolder) && Files.exists(dir.resolve("level.dat"))
                        ? FileVisitResult.SKIP_SUBTREE
                        : FileVisitResult.CONTINUE;
                }

                @Override
                public FileVisitResult visitFile(Path file, BasicFileAttributes attrs) {
                    if (file.getFileName().toString().equals(DATA_NAME + ".dat"))
                        files.add(file);
                    return FileVisitResult.CONTINUE;
                }
            });
            return files;
        }

        private static AccountWorldSavedData load(Path file) throws IOException {
            try (InputStream in = Files.newInputStream(file)) {
                final AccountWorldSavedData data = new AccountWorldSavedData();
                data.read(CompressedStreamTools.readCompressed(in).getCompound("data"));
                return data;
            } catch (IOException | RuntimeException e) {
                throw new IOException("Could not read " + file, e);
            }
        }

        /**
         * Sums the balances, skipping untouched accounts outside the overworld.
         * A card number with different PINs loses its PIN, so the card has to be signed again.
         */
        private static void merge(AccountWorldSavedData data, List<AccountWorldSavedData> others) {
            final Map<UUID, Long> totals = new HashMap<>();
            data.accounts.forEach((player, account) -> totals.put(player, (long) account.getBalance()));

            final Set<Integer> clashingCards = new HashSet<>();

            for (AccountWorldSavedData other : others) {
                other.accounts.forEach((player, account) -> {
                    data.accounts.putIfAbsent(player, new PlayerAccount(account.getPlayerName()));
                    if (account.getBalance() != STARTING_BALANCE)
                        totals.merge(player, (long) account.getBalance(), Long::sum);
                });
                other.pinCodes.forEach((cardNumber, pinCode) -> {
                    final String existing = data.pinCodes.putIfAbsent(cardNumber, pinCode);
                    if (existing != null && !existing.equals(pinCode))
                        clashingCards.add(cardNumber);
                });
                data.nextCardID = Math.max(data.nextCardID, other.nextCardID);
            }

            data.pinCodes.keySet().removeAll(clashingCards);
            data.accounts.forEach((player, account) -> account.setBalance(
                (int) Math.min(totals.getOrDefault(player, (long) STARTING_BALANCE), Integer.MAX_VALUE)));
        }
    }
}
