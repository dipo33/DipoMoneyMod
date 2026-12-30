package com.dipo33.moneymod.container.slot;

import com.dipo33.moneymod.util.MoneyUtils;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;

public class WalletSlot extends Slot {

    public WalletSlot(IInventory inventory, int index, int x, int y) {
        super(inventory, index, x, y);
    }

    @Override
    public boolean isItemValid(ItemStack stack) {
        return MoneyUtils.isMoney(stack);
    }
}
