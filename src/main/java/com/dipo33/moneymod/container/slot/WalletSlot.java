package com.dipo33.moneymod.container.slot;

import com.dipo33.moneymod.util.MoneyUtils;
import net.minecraft.item.ItemStack;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.SlotItemHandler;

public class WalletSlot extends SlotItemHandler {

    public WalletSlot(IItemHandler inventory, int i, int x, int y) {
        super(inventory, i, x, y);
    }

    @Override
    public boolean isItemValid(ItemStack stack) {
        return MoneyUtils.isItemMoney(stack);
    }
}
