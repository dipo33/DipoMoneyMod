package com.dipo33.moneymod.inventory;

import com.dipo33.moneymod.item.WalletItem;
import com.dipo33.moneymod.util.NbtUtils;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.IInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraftforge.common.util.Constants;

public class WalletInventory implements IInventory {

    public static final int INV_SIZE = 27;

    private static final String ITEMS_KEY = "WalletItems";
    private static final String SLOT_KEY = "Slot";

    private final ItemStack wallet;
    private final ItemStack[] inventory = new ItemStack[INV_SIZE];

    public WalletInventory(ItemStack stack) {
        this.wallet = stack;

        readFromNBT(NbtUtils.getOrCreateTag(stack));
    }

    @Override
    public int getSizeInventory() {
        return inventory.length;
    }

    @Override
    public ItemStack getStackInSlot(int slot) {
        return inventory[slot];
    }

    @Override
    public ItemStack decrStackSize(int slot, int count) {
        ItemStack stack = getStackInSlot(slot);
        if (stack != null) {
            if (stack.stackSize > count) {
                stack = stack.splitStack(count);
                onInventoryChanged();
            } else {
                setInventorySlotContents(slot, null);
            }
        }

        return stack;
    }

    @Override
    public ItemStack getStackInSlotOnClosing(int slot) {
        ItemStack stack = getStackInSlot(slot);
        setInventorySlotContents(slot, null);

        return stack;
    }

    @Override
    public void setInventorySlotContents(int slot, ItemStack stack) {
        inventory[slot] = stack;

        if (stack != null && stack.stackSize > getInventoryStackLimit()) {
            stack.stackSize = getInventoryStackLimit();
        }

        onInventoryChanged();
    }

    @Override
    public String getInventoryName() {
        return wallet.getDisplayName();
    }

    @Override
    public boolean hasCustomInventoryName() {
        return wallet.hasDisplayName();
    }

    @Override
    public int getInventoryStackLimit() {
        return 64;
    }

    @Override
    public void markDirty() {
        onInventoryChanged();
    }

    @Override
    public boolean isUseableByPlayer(EntityPlayer player) {
        return true;
    }

    @Override
    public boolean isItemValidForSlot(int slot, ItemStack stack) {
        return WalletItem.canHold(stack);
    }

    @Override
    public void openInventory() {
    }

    @Override
    public void closeInventory() {
    }

    private void onInventoryChanged() {
        for (int slot = 0; slot < getSizeInventory(); ++slot) {
            if (getStackInSlot(slot) != null && getStackInSlot(slot).stackSize == 0) {
                inventory[slot] = null;
            }
        }

        writeToNBT(wallet.getTagCompound());
    }

    private void readFromNBT(NBTTagCompound nbt) {
        NBTTagList itemList = nbt.getTagList(ITEMS_KEY, Constants.NBT.TAG_COMPOUND);

        for (int index = 0; index < itemList.tagCount(); ++index) {
            NBTTagCompound itemTag = itemList.getCompoundTagAt(index);
            int slot = itemTag.getByte(SLOT_KEY) & 255;

            if (slot < getSizeInventory()) {
                inventory[slot] = ItemStack.loadItemStackFromNBT(itemTag);
            }
        }
    }

    private void writeToNBT(NBTTagCompound nbt) {
        NBTTagList itemList = new NBTTagList();

        for (int slot = 0; slot < this.inventory.length; ++slot) {
            if (this.inventory[slot] != null) {
                NBTTagCompound itemTag = new NBTTagCompound();
                itemTag.setByte(SLOT_KEY, (byte) slot);
                this.inventory[slot].writeToNBT(itemTag);
                itemList.appendTag(itemTag);
            }
        }

        nbt.setTag(ITEMS_KEY, itemList);
    }
}
