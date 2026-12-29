package com.dipo33.moneymod.item;

import com.dipo33.moneymod.MoneyMod;
import com.dipo33.moneymod.init.ModItemGroups;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

import java.util.Collections;
import java.util.NavigableMap;
import java.util.TreeMap;

public class MoneyItem extends Item {

    private static final NavigableMap<Integer, MoneyItem> BY_VALUE = new TreeMap<>();

    private final int value;

    public MoneyItem(String name, int value) {
        setUnlocalizedName(name);
        setTextureName(MoneyMod.MOD_ID + ":" + name);
        setCreativeTab(ModItemGroups.MOD_ITEM_GROUP);
        this.value = value;
        BY_VALUE.put(value, this);
    }

    public static NavigableMap<Integer, MoneyItem> getByValue() {
        return Collections.unmodifiableNavigableMap(BY_VALUE);
    }

    public static int getValueInCents(ItemStack stack) {
        if (stack != null && stack.getItem() instanceof MoneyItem)
            return ((MoneyItem) stack.getItem()).value * stack.stackSize;
        return 0;
    }
}
