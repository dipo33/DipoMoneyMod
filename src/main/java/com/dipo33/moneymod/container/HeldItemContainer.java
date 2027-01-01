package com.dipo33.moneymod.container;

import com.dipo33.moneymod.container.slot.LockedSlot;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.ClickType;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumHand;

/**
 * The screen of a held item. Keeps the item in its place, and closes if it leaves anyway.
 */
public abstract class HeldItemContainer extends Container {

    public static final int COLUMNS = 9;
    public static final int SLOT_SIZE = 18;

    private static final int INVENTORY_ROWS = 3;
    private static final int HOTBAR_OFFSET = 58;
    private static final int OFFHAND_SLOT = 40;

    /**
     * Player inventory index of the held item.
     */
    protected final int heldIndex;
    protected final ItemStack heldStack;

    protected HeldItemContainer(InventoryPlayer playerInventory, EnumHand hand) {
        this.heldIndex = hand == EnumHand.MAIN_HAND ? playerInventory.currentItem : OFFHAND_SLOT;
        this.heldStack = playerInventory.player.getHeldItem(hand);
    }

    protected void addPlayerSlots(InventoryPlayer playerInventory, int left, int top) {
        for (int row = 0; row < INVENTORY_ROWS; ++row) {
            for (int col = 0; col < COLUMNS; ++col) {
                this.addSlotToContainer(new Slot(playerInventory, col + row * COLUMNS + COLUMNS, left + col * SLOT_SIZE, top + row * SLOT_SIZE));
            }
        }

        for (int col = 0; col < COLUMNS; ++col) {
            int x = left + col * SLOT_SIZE;
            int y = top + HOTBAR_OFFSET;
            this.addSlotToContainer(col == this.heldIndex ? new LockedSlot(playerInventory, col, x, y) : new Slot(playerInventory, col, x, y));
        }
    }

    @Override
    public boolean canInteractWith(EntityPlayer player) {
        return player.inventory.getStackInSlot(this.heldIndex) == this.heldStack;
    }

    @Override
    public ItemStack slotClick(int slotId, int dragType, ClickType clickType, EntityPlayer player) {
        // A swap only asks the hovered slot, not the one it swaps with
        if (clickType == ClickType.SWAP && dragType == this.heldIndex)
            return ItemStack.EMPTY;

        return super.slotClick(slotId, dragType, clickType, player);
    }
}
