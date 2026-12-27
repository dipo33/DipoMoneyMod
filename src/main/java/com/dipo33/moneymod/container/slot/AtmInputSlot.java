package com.dipo33.moneymod.container.slot;

import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;
import com.dipo33.moneymod.util.MoneyUtils;

public class AtmInputSlot extends Slot {

    public AtmInputSlot(IInventory inventory, int i, int x, int y) {
        super(inventory, i, x, y);
    }

    @Override
    public boolean isItemValid(ItemStack stack) {
        return MoneyUtils.isItemMoney(stack);
    }
}