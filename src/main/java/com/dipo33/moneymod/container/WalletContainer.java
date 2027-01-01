package com.dipo33.moneymod.container;

import com.dipo33.moneymod.capability.provider.WalletProvider;
import com.dipo33.moneymod.item.WalletItem;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumHand;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.SlotItemHandler;

public class WalletContainer extends HeldItemContainer {

    public static final int ROWS = WalletProvider.INV_SIZE / COLUMNS;
    public static final int AUTO_PICKUP_BUTTON = 0;

    private static final int SLOTS_LEFT = 8;
    private static final int SLOTS_TOP = 18;
    private static final int INVENTORY_GAP = 13;

    public WalletContainer(InventoryPlayer playerInventory, EnumHand hand) {
        super(playerInventory, hand);

        IItemHandler walletInventory = WalletItem.getInventory(this.heldStack);

        for (int row = 0; row < ROWS; ++row) {
            for (int col = 0; col < COLUMNS; ++col) {
                this.addSlotToContainer(new SlotItemHandler(walletInventory, col + row * COLUMNS,
                    SLOTS_LEFT + col * SLOT_SIZE, SLOTS_TOP + row * SLOT_SIZE));
            }
        }

        addPlayerSlots(playerInventory, SLOTS_LEFT, SLOTS_TOP + ROWS * SLOT_SIZE + INVENTORY_GAP);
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
        ItemStack returnStack = ItemStack.EMPTY;
        Slot slot = this.inventorySlots.get(index);

        if (slot != null && slot.getHasStack()) {
            ItemStack slotStack = slot.getStack();
            returnStack = slotStack.copy();

            if (index < WalletProvider.INV_SIZE) {
                if (!this.mergeItemStack(slotStack, WalletProvider.INV_SIZE, this.inventorySlots.size(), true)) {
                    return ItemStack.EMPTY;
                }
            } else if (!WalletItem.canHold(slotStack) || !this.mergeItemStack(slotStack, 0, WalletProvider.INV_SIZE, false)) {
                return ItemStack.EMPTY;
            }

            if (slotStack.isEmpty()) {
                slot.putStack(ItemStack.EMPTY);
            } else {
                slot.onSlotChanged();
            }

            if (slotStack.getCount() == returnStack.getCount()) {
                return ItemStack.EMPTY;
            }

            slot.onTake(player, slotStack);
        }

        return returnStack;
    }
}
