package com.dipo33.moneymod.item;

import com.dipo33.moneymod.MoneyMod;
import com.dipo33.moneymod.init.ModItemGroups;
import net.minecraft.item.Item;

public class MoneyItem extends Item {

    private final int value;

    public MoneyItem(String name, int value) {
        setUnlocalizedName(name);
        setTextureName(MoneyMod.MOD_ID + ":" + name);
        setCreativeTab(ModItemGroups.MOD_ITEM_GROUP);
        this.value = value;
    }

    public static int getCoinValue(Item item) {
        if (item instanceof MoneyItem)
            return ((MoneyItem) item).value;
        return 0;
    }
}
