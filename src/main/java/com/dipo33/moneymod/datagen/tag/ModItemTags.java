package com.dipo33.moneymod.datagen.tag;

import com.dipo33.moneymod.MoneyMod;
import net.minecraft.item.Item;
import net.minecraft.tags.ITag;
import net.minecraft.tags.ItemTags;

public class ModItemTags {

    public static final ITag.INamedTag<Item> MONEY = tag("money");

    private static ITag.INamedTag<Item> tag(String name) {
        return ItemTags.makeWrapperTag(MoneyMod.MOD_ID + ":" + name);
    }
}
