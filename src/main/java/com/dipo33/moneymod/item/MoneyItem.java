package com.dipo33.moneymod.item;

import com.dipo33.moneymod.init.ModItemGroups;
import com.dipo33.moneymod.util.Reference;
import net.minecraft.item.Item;

public class MoneyItem extends Item {

    public MoneyItem(String name) {
        setTextureName(Reference.MODID + ":" + name);
        setCreativeTab(ModItemGroups.MOD_ITEM_GROUP);
        setUnlocalizedName(name);
    }
}
