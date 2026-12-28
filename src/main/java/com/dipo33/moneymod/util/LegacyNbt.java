package com.dipo33.moneymod.util;

import net.minecraft.nbt.CompoundNBT;

import java.util.UUID;

/**
 * Reads NBT written by versions of the mod for older Minecraft.
 */
public final class LegacyNbt {

    private LegacyNbt() {
    }

    /**
     * Reads a player ID, also in the two-number format that 1.15 wrote.
     */
    public static UUID readUniqueId(CompoundNBT nbt, String key) {
        if (nbt.contains(key + "Most"))
            return new UUID(nbt.getLong(key + "Most"), nbt.getLong(key + "Least"));
        return nbt.getUniqueId(key);
    }
}
