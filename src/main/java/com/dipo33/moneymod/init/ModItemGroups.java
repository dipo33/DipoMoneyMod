package com.dipo33.moneymod;

import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.ItemStack;
import com.dipo33.moneymod.item.MoneyItems;

public class MoneyTab extends CreativeTabs {

    public MoneyTab() {
        super("money_tab");
    }

    @Override
    public ItemStack createIcon() {
        return new ItemStack(MoneyItems.euro2);
    }
}