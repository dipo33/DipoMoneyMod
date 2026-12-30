package com.dipo33.moneymod.container;

import com.dipo33.moneymod.container.slot.LockedSlot;
import com.dipo33.moneymod.container.slot.WalletSlot;
import com.dipo33.moneymod.inventory.WalletInventory;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;

public class WalletContainer extends Container {

    private final IInventory walletInventory;

    private static final int INV_START = WalletInventory.INV_SIZE, INV_END = INV_START + 26, HOTBAR_START = INV_END + 1,
        HOTBAR_END = HOTBAR_START + 8;

    /**
     * Player inventory index of the opened wallet.
     */
    private final int walletSlot;

    public WalletContainer(InventoryPlayer playerInventory, IInventory inventory) {
        walletSlot = playerInventory.currentItem;
        walletInventory = inventory;

        for (int j = 0; j < 3; ++j) {
            for (int k = 0; k < 9; ++k) {
                this.addSlotToContainer(new WalletSlot(walletInventory, k + j * 9, 8 + k * 18, 17 + j * 18));
            }
        }

        for (int j = 0; j < 3; ++j) {
            for (int k = 0; k < 9; ++k) {
                this.addSlotToContainer(new Slot(playerInventory, k + j * 9 + 9, 8 + k * 18, 84 + j * 18));
            }
        }

        for (int j = 0; j < 9; ++j) {
            int x = 8 + j * 18;
            int y = 142;
            this.addSlotToContainer(j == walletSlot ? new LockedSlot(playerInventory, j, x, y) : new Slot(playerInventory, j, x, y));
        }
    }

    @Override
    public boolean canInteractWith(EntityPlayer player) {
        return walletInventory.isUseableByPlayer(player);
    }

    @Override
    public ItemStack transferStackInSlot(EntityPlayer player, int index) {
        ItemStack itemstack = null;
        Slot slot = this.inventorySlots.get(index);

        if (slot != null && slot.getHasStack()) {
            ItemStack itemstack1 = slot.getStack();
            itemstack = itemstack1.copy();

            if (index < INV_START) {
                if (!this.mergeItemStack(itemstack1, INV_START, HOTBAR_END + 1, true)) {
                    return null;
                }

                slot.onSlotChange(itemstack1, itemstack);
            } else {
                WalletSlot slotOut = (WalletSlot) this.inventorySlots.get(0);
                if (slotOut.isItemValid(itemstack1)) {
                    if (!this.mergeItemStack(itemstack1, 0, INV_START, false)) {
                        return null;
                    }
                }
            }

            if (itemstack1.stackSize == 0) {
                slot.putStack(null);
            } else {
                slot.onSlotChanged();
            }

            if (itemstack1.stackSize == itemstack.stackSize) {
                return null;
            }

            slot.onPickupFromSlot(player, itemstack1);
        }

        return itemstack;
    }

    @Override
    public ItemStack slotClick(int slot, int button, int mode, EntityPlayer player) {
        // A swap only asks the hovered slot, not the one it swaps with
        if (mode == 2 && button == walletSlot) {
            return null;
        }

        return super.slotClick(slot, button, mode, player);
    }
}
