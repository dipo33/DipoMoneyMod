package com.dipo33.moneymod.item;

import net.minecraft.item.Item;
import com.dipo33.moneymod.MoneyMod;
import com.dipo33.moneymod.init.ModItems;
import com.dipo33.moneymod.util.IHasModel;

public class MoneyItem extends Item implements IHasModel {

    public MoneyItem(String name) {
        setTranslationKey(name);
        setRegistryName(name);
        setCreativeTab(MoneyMod.moneyTab);

        ModItems.ITEMS.add(this);
    }

    @Override
    public void registerModels() {
        MoneyMod.proxy.registerItemRenderer(this, 0, "inventory");
    }
}
