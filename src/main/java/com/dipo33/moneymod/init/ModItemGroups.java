package com.dipo33.moneymod;

import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;
import com.dipo33.moneymod.item.MoneyItems;

public class MoneyTab extends CreativeTabs {

    public MoneyTab() {
        super("money_tab");
    }

    @Override
    public Item getTabIconItem() {
        return MoneyItems.euro2;
    }
}