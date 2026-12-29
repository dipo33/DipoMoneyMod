package com.dipo33.moneymod.datagen.tag;

import com.dipo33.moneymod.MoneyMod;
import com.dipo33.moneymod.util.MoneyUtils;
import net.minecraft.item.Item;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.Tag;
import net.minecraft.util.ResourceLocation;

import java.util.HashMap;
import java.util.Map;

public class ModItemTags {

    public static final Tag<Item> MONEY = tag("money");

    private static final Map<Integer, Tag<Item>> DENOMINATIONS = new HashMap<>();

    static {
        for (int cents : MoneyUtils.DENOMINATIONS) {
            DENOMINATIONS.put(cents, tag("money/" + cents + "_cents"));
        }
    }

    public static Tag<Item> denomination(int cents) {
        return DENOMINATIONS.get(cents);
    }

    private static Tag<Item> tag(String name) {
        return new ItemTags.Wrapper(new ResourceLocation(MoneyMod.MOD_ID, name));
    }
}
