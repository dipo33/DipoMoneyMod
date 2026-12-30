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

    /**
     * Player inventory index of the opened wallet.
     */
    private final int openedWalletIndex;
    private final ItemStack wallet;

    public WalletContainer(InventoryPlayer playerInventory, IInventory walletInventory) {
        openedWalletIndex = playerInventory.currentItem;
        wallet = playerInventory.getStackInSlot(openedWalletIndex);

        for (int row = 0; row < 3; ++row) {
            for (int col = 0; col < 9; ++col) {
                this.addSlotToContainer(new WalletSlot(walletInventory, col + row * 9, 8 + col * 18, 17 + row * 18));
            }
        }

        for (int row = 0; row < 3; ++row) {
            for (int col = 0; col < 9; ++col) {
                this.addSlotToContainer(new Slot(playerInventory, col + row * 9 + 9, 8 + col * 18, 84 + row * 18));
            }
        }

        for (int col = 0; col < 9; ++col) {
            int x = 8 + col * 18;
            int y = 142;
            this.addSlotToContainer(col == openedWalletIndex ? new LockedSlot(playerInventory, col, x, y) : new Slot(playerInventory, col, x, y));
        }
    }

    @Override
    public boolean canInteractWith(EntityPlayer player) {
        return player.inventory.getStackInSlot(openedWalletIndex) == wallet;
    }

    @Override
    public ItemStack transferStackInSlot(EntityPlayer player, int index) {
        ItemStack returnStack = null;
        Slot slot = this.inventorySlots.get(index);

        if (slot != null && slot.getHasStack()) {
            ItemStack slotStack = slot.getStack();
            returnStack = slotStack.copy();

            if (index < WalletInventory.INV_SIZE) {
                if (!this.mergeItemStack(slotStack, WalletInventory.INV_SIZE, this.inventorySlots.size(), true)) {
                    return null;
                }

                slot.onSlotChange(slotStack, returnStack);
            } else {
                WalletSlot moneySlot = (WalletSlot) this.inventorySlots.get(0);
                if (moneySlot.isItemValid(slotStack)) {
                    if (!this.mergeItemStack(slotStack, 0, WalletInventory.INV_SIZE, false)) {
                        return null;
                    }
                }
            }

            if (slotStack.stackSize == 0) {
                slot.putStack(null);
            } else {
                slot.onSlotChanged();
            }

            if (slotStack.stackSize == returnStack.stackSize) {
                return null;
            }

            slot.onPickupFromSlot(player, slotStack);
        }

        return returnStack;
    }

    @Override
    public ItemStack slotClick(int slotId, int dragType, int mode, EntityPlayer player) {
        // A swap only asks the hovered slot, not the one it swaps with
        if (mode == 2 && dragType == openedWalletIndex) {
            return null;
        }

        return super.slotClick(slotId, dragType, mode, player);
    }
}
