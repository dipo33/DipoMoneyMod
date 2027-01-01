package com.dipo33.moneymod.init;

import com.dipo33.moneymod.MoneyMod;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.ItemStack;

import java.util.function.Supplier;

public class ModItemGroups {

    public static final CreativeTabs MOD_ITEM_GROUP = new ModItemGroup(MoneyMod.MOD_ID,
        () -> new ItemStack(ModItems.EURO_2));

    public static class ModItemGroup extends CreativeTabs {

        private final Supplier<ItemStack> iconSupplier;

        public ModItemGroup(final String name, final Supplier<ItemStack> iconSupplier) {
            super(name);
            this.iconSupplier = iconSupplier;
        }

        @Override
        public ItemStack createIcon() {
            return iconSupplier.get();
        }
    }
}
