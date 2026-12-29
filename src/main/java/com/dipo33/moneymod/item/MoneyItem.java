package com.dipo33.moneymod.item;

import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

public class MoneyItem extends Item {

    private final int value;

    public MoneyItem(Properties properties, int value) {
        super(properties);
        this.value = value;
    }

    public static int getValueInCents(ItemStack stack) {
        if (stack.getItem() instanceof MoneyItem)
            return ((MoneyItem) stack.getItem()).value * stack.getCount();
        return 0;
    }
}
