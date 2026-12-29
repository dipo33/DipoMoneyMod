package com.dipo33.moneymod.item;

import net.minecraft.item.Item;

public class MoneyItem extends Item {

    private final int value;

    public MoneyItem(Properties properties, int value) {
        super(properties);
        this.value = value;
    }

    public static int getCoinValue(Item item) {
        if (item instanceof MoneyItem)
            return ((MoneyItem) item).value;
        return 0;
    }
}
