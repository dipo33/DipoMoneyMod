package com.dipo33.moneymod.item;

import com.dipo33.moneymod.MoneyMod;
import com.dipo33.moneymod.init.ModItemGroups;
import com.dipo33.moneymod.init.ModItems;
import com.dipo33.moneymod.util.IHasModel;
import net.minecraft.item.Item;

public class MoneyItem extends Item implements IHasModel {

    public MoneyItem(String name) {
        setTranslationKey(name);
        setRegistryName(name);
        setCreativeTab(ModItemGroups.MOD_ITEM_GROUP);

        ModItems.ITEMS.add(this);
    }

    @Override
    public void registerModels() {
        MoneyMod.proxy.registerItemRenderer(this, 0, "inventory");
    }
}
