package com.dipo33.moneymod.util;

import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;

import java.util.UUID;

/**
 * NBT helpers that later versions of the game have built in.
 */
public final class NbtUtils {

    private NbtUtils() {
    }

    /**
     * The stack's NBT tag, added to the stack first if it has none.
     */
    public static NBTTagCompound getOrCreateTag(ItemStack stack) {
        NBTTagCompound tag = stack.getTagCompound();
        if (tag == null) {
            tag = new NBTTagCompound();
            stack.setTagCompound(tag);
        }
        return tag;
    }

    public static void setUniqueId(NBTTagCompound nbt, String key, UUID value) {
        nbt.setLong(key + "Most", value.getMostSignificantBits());
        nbt.setLong(key + "Least", value.getLeastSignificantBits());
    }

    public static UUID getUniqueId(NBTTagCompound nbt, String key) {
        return new UUID(nbt.getLong(key + "Most"), nbt.getLong(key + "Least"));
    }
}
