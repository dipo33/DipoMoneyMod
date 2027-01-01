package com.dipo33.moneymod.container;

import com.dipo33.moneymod.container.slot.WalletSlot;
import com.dipo33.moneymod.inventory.WalletInventory;
import com.dipo33.moneymod.item.WalletItem;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;

public class WalletContainer extends HeldItemContainer {

    public static final int ROWS = WalletInventory.INV_SIZE / COLUMNS;
    public static final int AUTO_PICKUP_BUTTON = 0;

    private static final int SLOTS_LEFT = 8;
    private static final int SLOTS_TOP = 18;
    private static final int INVENTORY_GAP = 13;

    private final IInventory walletInventory;

    public WalletContainer(InventoryPlayer playerInventory, IInventory walletInventory) {
        super(playerInventory);
        this.walletInventory = walletInventory;

        for (int row = 0; row < ROWS; ++row) {
            for (int col = 0; col < COLUMNS; ++col) {
                this.addSlotToContainer(new WalletSlot(walletInventory, col + row * COLUMNS,
                    SLOTS_LEFT + col * SLOT_SIZE, SLOTS_TOP + row * SLOT_SIZE));
            }
        }

        addPlayerSlots(playerInventory, SLOTS_LEFT, SLOTS_TOP + ROWS * SLOT_SIZE + INVENTORY_GAP);
    }

    /**
     * The inventory to use for changing the wallet's contents. An open screen keeps its own copy of them and would
     * overwrite what is added through another one.
     */
    public static IInventory getWalletInventory(EntityPlayer player, ItemStack wallet) {
        if (player.openContainer instanceof WalletContainer) {
            WalletContainer container = (WalletContainer) player.openContainer;
            if (container.heldStack == wallet)
                return container.walletInventory;
        }
        return new WalletInventory(wallet);
    }

    public boolean isAutoPickupEnabled(InventoryPlayer playerInventory) {
        return WalletItem.isAutoPickupEnabled(playerInventory.getStackInSlot(this.heldIndex));
    }

    /**
     * Handles the screen's buttons. Runs on both sides.
     */
    @Override
    public boolean enchantItem(EntityPlayer player, int id) {
        if (id != AUTO_PICKUP_BUTTON)
            return false;
        WalletItem.toggleAutoPickup(player.inventory.getStackInSlot(this.heldIndex));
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
}
