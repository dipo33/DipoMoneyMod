package com.dipo33.moneymod.container.slot;

import net.minecraft.item.ItemStack;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.SlotItemHandler;

/**
 * Only the ATM itself puts items in, the player can just take them.
 */
public class AtmOutputSlot extends SlotItemHandler {

    public AtmOutputSlot(IItemHandler inventory, int index, int x, int y) {
        super(inventory, index, x, y);
    }

    @Override
    public boolean isItemValid(ItemStack stack) {
        return false;
    }
}
