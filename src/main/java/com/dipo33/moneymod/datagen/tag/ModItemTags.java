package com.dipo33.moneymod.datagen.tag;

import com.dipo33.moneymod.MoneyMod;
import com.dipo33.moneymod.util.MoneyUtils;
import net.minecraft.item.Item;
import net.minecraft.tags.ITag;
import net.minecraft.tags.ItemTags;

import java.util.HashMap;
import java.util.Map;

public class ModItemTags {

    public static final ITag.INamedTag<Item> MONEY = tag("money");

    private static final Map<Integer, ITag.INamedTag<Item>> DENOMINATIONS = new HashMap<>();

    static {
        for (int cents : MoneyUtils.DENOMINATIONS) {
            DENOMINATIONS.put(cents, tag("money/" + cents + "_cents"));
        }
    }

    public static ITag.INamedTag<Item> denomination(int cents) {
        return DENOMINATIONS.get(cents);
    }

    private static ITag.INamedTag<Item> tag(String name) {
        return ItemTags.makeWrapperTag(MoneyMod.MOD_ID + ":" + name);
    }
}
