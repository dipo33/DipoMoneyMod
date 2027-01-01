package com.dipo33.moneymod.util;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.IInventory;
import net.minecraft.item.ItemStack;

public final class ItemUtils {

    private ItemUtils() {
    }

    /**
     * Puts the stack in the player's inventory and drops at the player whatever doesn't fit.
     */
    public static void giveItemToPlayer(EntityPlayer player, ItemStack stack) {
        if (!player.inventory.addItemStackToInventory(stack))
            player.dropPlayerItemWithRandomChoice(stack, false);
    }

    /**
     * Moves as much of the stack as fits into the inventory, topping up existing stacks before using empty slots.
     * The moved amount is taken off the given stack.
     */
    public static void insertItemStacked(IInventory inventory, ItemStack stack) {
        insertItemStacked(inventory, stack, 0, inventory.getSizeInventory());
    }

    /**
     * Like {@link #insertItemStacked(IInventory, ItemStack)}, but only uses the slots from first up to end, not
     * including it.
     */
    public static void insertItemStacked(IInventory inventory, ItemStack stack, int first, int end) {
        for (int slot = first; slot < end && stack.stackSize > 0; slot++) {
            ItemStack existing = inventory.getStackInSlot(slot);
            if (existing != null && existing.isItemEqual(stack) && ItemStack.areItemStackTagsEqual(existing, stack)) {
                int limit = Math.min(inventory.getInventoryStackLimit(), existing.getMaxStackSize());
                int moved = Math.min(limit - existing.stackSize, stack.stackSize);
                existing.stackSize += moved;
                stack.stackSize -= moved;
                inventory.setInventorySlotContents(slot, existing);
            }
        }

        for (int slot = first; slot < end && stack.stackSize > 0; slot++) {
            if (inventory.getStackInSlot(slot) == null && inventory.isItemValidForSlot(slot, stack)) {
                int limit = Math.min(inventory.getInventoryStackLimit(), stack.getMaxStackSize());
                inventory.setInventorySlotContents(slot, stack.splitStack(Math.min(limit, stack.stackSize)));
            }
        }
    }
}
