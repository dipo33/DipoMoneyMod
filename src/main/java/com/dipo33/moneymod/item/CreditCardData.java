package com.dipo33.moneymod.item;

import com.dipo33.moneymod.util.NbtUtils;
import com.dipo33.moneymod.world.AccountWorldSavedData;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.World;

import java.util.UUID;

/**
 * The owner and number of a credit card, kept in the stack's NBT.
 */
public class CreditCardData {

    private final ItemStack stack;

    private CreditCardData(ItemStack stack) {
        this.stack = stack;
    }

    public static CreditCardData get(ItemStack stack) {
        return new CreditCardData(stack);
    }

    public void init(UUID owner, World world) {
        if (!stack.hasTagCompound())
            stack.setTagCompound(new NBTTagCompound());

        final NBTTagCompound nbt = stack.getTagCompound();
        nbt.setBoolean("HasOwner", true);
        NbtUtils.setUniqueId(nbt, "Owner", owner);
        nbt.setInteger("Number", AccountWorldSavedData.get(world).getNextCardID());
    }

    public boolean hasOwner() {
        return stack.hasTagCompound() && stack.getTagCompound().getBoolean("HasOwner");
    }

    public UUID getOwner() {
        return NbtUtils.getUniqueId(stack.getTagCompound(), "Owner");
    }

    public int getCardNumber() {
        return stack.getTagCompound().getInteger("Number");
    }
}
