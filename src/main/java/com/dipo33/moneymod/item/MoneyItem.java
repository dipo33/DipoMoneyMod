package com.dipo33.moneymod.item;

import com.dipo33.moneymod.init.ModItemGroups;
import net.minecraft.item.Item;

public class MoneyItem extends Item {

    public MoneyItem(String name) {
        setTranslationKey(name);
        setRegistryName(name);
        setCreativeTab(ModItemGroups.MOD_ITEM_GROUP);
    }
}
