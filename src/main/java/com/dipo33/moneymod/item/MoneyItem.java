package com.dipo33.moneymod.item;

import com.dipo33.moneymod.init.ModItemGroups;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

public class MoneyItem extends Item {

    private final int value;

    public MoneyItem(String name, int value) {
        setTranslationKey(name);
        setRegistryName(name);
        setCreativeTab(ModItemGroups.MOD_ITEM_GROUP);
        this.value = value;
    }

    public static int getValueInCents(ItemStack stack) {
        if (stack.getItem() instanceof MoneyItem)
            return ((MoneyItem) stack.getItem()).value * stack.getCount();
        return 0;
    }
}
