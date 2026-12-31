package com.dipo33.moneymod.container;

import com.dipo33.moneymod.container.slot.LockedSlot;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.container.ClickType;
import net.minecraft.inventory.container.Container;
import net.minecraft.inventory.container.ContainerType;
import net.minecraft.inventory.container.Slot;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Hand;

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

    protected HeldItemContainer(ContainerType<?> type, int windowId, PlayerInventory playerInventory, Hand hand) {
        super(type, windowId);
        this.heldIndex = hand == Hand.MAIN_HAND ? playerInventory.currentItem : OFFHAND_SLOT;
        this.heldStack = playerInventory.player.getHeldItem(hand);
    }

    protected void addPlayerSlots(PlayerInventory playerInventory, int left, int top) {
        for (int row = 0; row < INVENTORY_ROWS; ++row) {
            for (int col = 0; col < COLUMNS; ++col) {
                this.addSlot(new Slot(playerInventory, col + row * COLUMNS + COLUMNS, left + col * SLOT_SIZE, top + row * SLOT_SIZE));
            }
        }

        for (int col = 0; col < COLUMNS; ++col) {
            int x = left + col * SLOT_SIZE;
            int y = top + HOTBAR_OFFSET;
            this.addSlot(col == this.heldIndex ? new LockedSlot(playerInventory, col, x, y) : new Slot(playerInventory, col, x, y));
        }
    }

    @Override
    public boolean canInteractWith(PlayerEntity player) {
        return player.inventory.getStackInSlot(this.heldIndex) == this.heldStack;
    }

    @Override
    public ItemStack slotClick(int slotId, int dragType, ClickType clickType, PlayerEntity player) {
        // A swap only asks the hovered slot, not the one it swaps with
        if (clickType == ClickType.SWAP && dragType == this.heldIndex)
            return ItemStack.EMPTY;

        return super.slotClick(slotId, dragType, clickType, player);
    }
}
