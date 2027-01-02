package com.dipo33.moneymod.item;

import com.dipo33.moneymod.util.NbtUtils;
import com.dipo33.moneymod.world.AccountWorldSavedData;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.World;

import java.util.UUID;

/**
 * The owner, number and failed PIN attempts of a credit card, kept in the stack's NBT.
 */
public class CreditCardData {

    private static final String HAS_OWNER_KEY = "HasOwner";
    private static final String OWNER_KEY = "Owner";
    private static final String OWNER_NAME_KEY = "OwnerName";
    private static final String NUMBER_KEY = "Number";
    private static final String FAILED_ATTEMPTS_KEY = "FailedAttempts";

    private final ItemStack stack;

    private CreditCardData(ItemStack stack) {
        this.stack = stack;
    }

    public static CreditCardData get(ItemStack stack) {
        return new CreditCardData(stack);
    }

    public void init(UUID owner, World world) {
        final NBTTagCompound nbt = NbtUtils.getOrCreateTag(stack);
        nbt.setBoolean(HAS_OWNER_KEY, true);
        NbtUtils.setUniqueId(nbt, OWNER_KEY, owner);
        nbt.setInteger(NUMBER_KEY, AccountWorldSavedData.get(world).getNextCardID());
        setFailedAttempts(0);
    }

    public boolean hasOwner() {
        return stack.hasTagCompound() && stack.getTagCompound().getBoolean(HAS_OWNER_KEY);
    }

    public UUID getOwner() {
        return NbtUtils.getUniqueId(stack.getTagCompound(), OWNER_KEY);
    }

    public String getOwnerName() {
        return stack.hasTagCompound() ? stack.getTagCompound().getString(OWNER_NAME_KEY) : "";
    }

    public void setOwnerName(String ownerName) {
        NbtUtils.getOrCreateTag(stack).setString(OWNER_NAME_KEY, ownerName);
    }

    public int getCardNumber() {
        return stack.getTagCompound().getInteger(NUMBER_KEY);
    }

    public int getFailedAttempts() {
        return stack.hasTagCompound() ? stack.getTagCompound().getInteger(FAILED_ATTEMPTS_KEY) : 0;
    }

    public void setFailedAttempts(int failedAttempts) {
        NbtUtils.getOrCreateTag(stack).setInteger(FAILED_ATTEMPTS_KEY, failedAttempts);
    }
}
