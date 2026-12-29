package com.dipo33.moneymod.datagen;

import com.dipo33.moneymod.datagen.tag.ModItemTags;
import com.dipo33.moneymod.item.MoneyItem;
import com.dipo33.moneymod.util.MoneyUtils;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.ItemTagsProvider;
import net.minecraft.item.Item;
import net.minecraft.tags.Tag;

public class ModItemTagsProvider extends ItemTagsProvider {

    public ModItemTagsProvider(DataGenerator generator) {
        super(generator);
    }

    @Override
    protected void registerTags() {
        for (int cents : MoneyUtils.DENOMINATIONS) {
            Tag<Item> tag = ModItemTags.denomination(cents);
            Tag.Builder<Item> builder = getBuilder(tag);
            MoneyItem item = MoneyItem.getByValue().get(cents);
            if (item != null) {
                builder.add(item);
            }
            getBuilder(ModItemTags.MONEY).add(tag);
        }
    }
}
