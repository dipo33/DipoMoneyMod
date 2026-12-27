package com.dipo33.moneymod.init;

import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.ItemStack;

public class ModItemGroups extends CreativeTabs {

    public ModItemGroups() {
        super("money_tab");
    }

    @Override
    public ItemStack createIcon() {
        return new ItemStack(ModItems.euro2);
    }
}