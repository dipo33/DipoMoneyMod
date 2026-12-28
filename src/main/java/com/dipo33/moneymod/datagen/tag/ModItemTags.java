package com.dipo33.moneymod.datagen.tag;

import com.dipo33.moneymod.MoneyMod;
import net.minecraft.item.Item;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.Tag;
import net.minecraft.util.ResourceLocation;

public class ModItemTags {

    public static final Tag<Item> MONEY = tag("money");

    private static Tag<Item> tag(String name) {
        return new ItemTags.Wrapper(new ResourceLocation(MoneyMod.MOD_ID, name));
    }
}
