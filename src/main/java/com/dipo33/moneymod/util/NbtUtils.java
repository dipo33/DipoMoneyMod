package com.dipo33.moneymod.util;

import java.util.UUID;

import net.minecraft.nbt.NBTTagCompound;

/**
 * UUIDs in NBT, stored the way later versions of the game store them.
 */
public final class NbtUtils {

    private NbtUtils() {
    }

    public static void setUniqueId(NBTTagCompound nbt, String key, UUID value) {
        nbt.setLong(key + "Most", value.getMostSignificantBits());
        nbt.setLong(key + "Least", value.getLeastSignificantBits());
    }

    public static UUID getUniqueId(NBTTagCompound nbt, String key) {
        return new UUID(nbt.getLong(key + "Most"), nbt.getLong(key + "Least"));
    }
}
