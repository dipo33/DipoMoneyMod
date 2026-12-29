package com.dipo33.moneymod.item;

import net.minecraft.item.Item;

import java.util.Collections;
import java.util.NavigableMap;
import java.util.TreeMap;

public class MoneyItem extends Item {

    private static final NavigableMap<Integer, MoneyItem> BY_VALUE = new TreeMap<>();

    private final int value;

    public MoneyItem(Properties properties, int value) {
        super(properties);
        this.value = value;
        BY_VALUE.put(value, this);
    }

    public static NavigableMap<Integer, MoneyItem> getByValue() {
        return Collections.unmodifiableNavigableMap(BY_VALUE);
    }

    public int getValue() {
        return value;
    }
}
