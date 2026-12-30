package com.dipo33.moneymod.inventory;

import com.dipo33.moneymod.util.MoneyUtils;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.IInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;

public class WalletInventory implements IInventory {

    public static final int INV_SIZE = 27;

    private final ItemStack wallet;
    private final ItemStack[] inventory = new ItemStack[INV_SIZE];
    private String customName;

    public WalletInventory(ItemStack stack) {
        this.wallet = stack;

        if (!stack.hasTagCompound()) {
            stack.setTagCompound(new NBTTagCompound());
        }

        readFromNBT(stack.getTagCompound());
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
        return hasCustomInventoryName() ? customName : "container.wallet";
    }

    @Override
    public boolean hasCustomInventoryName() {
        return customName != null && !customName.isEmpty();
    }

    @Override
    public int getInventoryStackLimit() {
        return 64;
    }

    @Override
    public void markDirty() {
    }

    @Override
    public boolean isUseableByPlayer(EntityPlayer player) {
        return true;
    }

    @Override
    public boolean isItemValidForSlot(int slot, ItemStack stack) {
        return MoneyUtils.isMoney(stack);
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

    public void readFromNBT(NBTTagCompound nbt) {
        NBTTagList itemList = nbt.getTagList("WalletItems", 10);

        for (int index = 0; index < itemList.tagCount(); ++index) {
            NBTTagCompound itemTag = itemList.getCompoundTagAt(index);
            int slot = itemTag.getByte("Slot") & 255;

            if (slot < getSizeInventory()) {
                inventory[slot] = ItemStack.loadItemStackFromNBT(itemTag);
            }
        }

        NBTTagCompound display = nbt.getCompoundTag("display");
        if (display != null && display.hasKey("Name", 8)) {
            customName = display.getString("Name");
        }
    }

    public NBTTagCompound writeToNBT(NBTTagCompound nbt) {
        NBTTagList itemList = new NBTTagList();

        for (int slot = 0; slot < this.inventory.length; ++slot) {
            if (this.inventory[slot] != null) {
                NBTTagCompound itemTag = new NBTTagCompound();
                itemTag.setByte("Slot", (byte) slot);
                this.inventory[slot].writeToNBT(itemTag);
                itemList.appendTag(itemTag);
            }
        }

        nbt.setTag("WalletItems", itemList);

        return nbt;
    }
}
