package com.dipo33.moneymod.datagen.tag;

import net.minecraft.item.Item;
import net.minecraft.tags.ITag;
import net.minecraft.tags.ItemTags;
import com.dipo33.moneymod.MoneyMod;

public class ModItemTags {

    public static final ITag.INamedTag<Item> MONEY = tag("money");

    private static ITag.INamedTag<Item> tag(String name) {
        return ItemTags.makeWrapperTag(MoneyMod.MODID + ":" + name);
    }
}
