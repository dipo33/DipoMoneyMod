package com.dipo33.moneymod.container.slot;

import net.minecraft.item.ItemStack;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.SlotItemHandler;
import com.dipo33.moneymod.utils.Utils;

public class SlotATMInput extends SlotItemHandler {

    public SlotATMInput(IItemHandler inventory, int i, int x, int y) {
        super(inventory, i, x, y);
    }

    @Override
    public boolean isItemValid(ItemStack stack) {
        return Utils.isItemMoney(stack);
    }
}