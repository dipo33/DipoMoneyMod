package com.dipo33.moneymod.init;

import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;

public class ModItemGroups extends CreativeTabs {

    public ModItemGroups() {
        super("money_tab");
    }

    @Override
    public Item getTabIconItem() {
        return ModItems.euro2;
    }
}