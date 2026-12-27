package com.dipo33.moneymod.item;

import net.minecraft.item.Item;
import com.dipo33.moneymod.MoneyMod;
import com.dipo33.moneymod.utils.Reference;

public class MoneyItem extends Item {

    public MoneyItem(String name) {
        setTextureName(Reference.MODID + ":" + name);
        setCreativeTab(MoneyMod.moneyTab);
        setUnlocalizedName(name);
    }
}