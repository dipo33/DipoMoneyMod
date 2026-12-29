package com.dipo33.moneymod.item;

import com.dipo33.moneymod.MoneyMod;
import com.dipo33.moneymod.init.ModItemGroups;
import net.minecraft.item.Item;

public class MoneyItem extends Item {

    public MoneyItem(String name) {
        setUnlocalizedName(name);
        setTextureName(MoneyMod.MOD_ID + ":" + name);
        setCreativeTab(ModItemGroups.MOD_ITEM_GROUP);
    }
}
