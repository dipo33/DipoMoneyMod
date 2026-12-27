package com.dipo33.moneymod.datagen.tag;

import net.minecraft.item.Item;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.Tag;
import net.minecraft.util.ResourceLocation;
import com.dipo33.moneymod.MoneyMod;

public class ModItemTags {

    public static final Tag<Item> MONEY = tag("money");

    private static Tag<Item> tag(String name) {
        return new ItemTags.Wrapper(new ResourceLocation(MoneyMod.MODID, name));
    }
}
