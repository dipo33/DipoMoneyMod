package com.dipo33.moneymod.container;

import com.dipo33.moneymod.container.slot.LockedSlot;
import com.dipo33.moneymod.container.slot.WalletSlot;
import com.dipo33.moneymod.inventory.WalletInventory;
import com.dipo33.moneymod.item.WalletItem;
import com.dipo33.moneymod.util.ClickType;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;

public class WalletContainer extends Container {

    public static final int COLUMNS = 9;
    public static final int SLOT_SIZE = 18;
    public static final int ROWS = WalletInventory.INV_SIZE / COLUMNS;
    public static final int AUTO_PICKUP_BUTTON = 0;

    /**
     * Player inventory index of the opened wallet.
     */
    private final int openedWalletIndex;
    private final ItemStack wallet;
    private final IInventory walletInventory;

    public WalletContainer(InventoryPlayer playerInventory, IInventory walletInventory) {
        this.openedWalletIndex = playerInventory.currentItem;
        this.wallet = playerInventory.getStackInSlot(this.openedWalletIndex);
        this.walletInventory = walletInventory;

        for (int row = 0; row < ROWS; ++row) {
            for (int col = 0; col < COLUMNS; ++col) {
                this.addSlotToContainer(new WalletSlot(walletInventory, col + row * COLUMNS, 8 + col * SLOT_SIZE, 18 + row * SLOT_SIZE));
            }
        }

        for (int row = 0; row < 3; ++row) {
            for (int col = 0; col < COLUMNS; ++col) {
                this.addSlotToContainer(new Slot(playerInventory, col + row * COLUMNS + COLUMNS,
                    8 + col * SLOT_SIZE, 31 + ROWS * SLOT_SIZE + row * SLOT_SIZE));
            }
        }

        for (int col = 0; col < COLUMNS; ++col) {
            int x = 8 + col * SLOT_SIZE;
            int y = 89 + ROWS * SLOT_SIZE;
            this.addSlotToContainer(col == this.openedWalletIndex ? new LockedSlot(playerInventory, col, x, y) : new Slot(playerInventory, col, x, y));
        }
    }

    /**
     * The inventory to use for changing the wallet's contents. An open screen keeps its own copy of them and would
     * overwrite what is added through another one.
     */
    public static IInventory getWalletInventory(EntityPlayer player, ItemStack wallet) {
        if (player.openContainer instanceof WalletContainer) {
            WalletContainer container = (WalletContainer) player.openContainer;
            if (container.wallet == wallet)
                return container.walletInventory;
        }
        return new WalletInventory(wallet);
    }

    @Override
    public boolean canInteractWith(EntityPlayer player) {
        return player.inventory.getStackInSlot(this.openedWalletIndex) == this.wallet;
    }

    public boolean isAutoPickupEnabled(InventoryPlayer playerInventory) {
        return WalletItem.isAutoPickupEnabled(playerInventory.getStackInSlot(this.openedWalletIndex));
    }

    /**
     * Handles the screen's buttons. Runs on both sides.
     */
    @Override
    public boolean enchantItem(EntityPlayer player, int id) {
        if (id != AUTO_PICKUP_BUTTON)
            return false;
        WalletItem.toggleAutoPickup(player.inventory.getStackInSlot(this.openedWalletIndex));
        return true;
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
            } else if (!WalletItem.canHold(slotStack) || !this.mergeItemStack(slotStack, 0, WalletInventory.INV_SIZE, false)) {
                return null;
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
    public ItemStack slotClick(int slotId, int dragType, int clickType, EntityPlayer player) {
        // A swap only asks the hovered slot, not the one it swaps with
        if (clickType == ClickType.SWAP && dragType == this.openedWalletIndex) {
            return null;
        }

        return super.slotClick(slotId, dragType, clickType, player);
    }
}
