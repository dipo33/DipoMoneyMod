package com.dipo33.moneymod.datagen;

import com.dipo33.moneymod.MoneyMod;
import com.dipo33.moneymod.datagen.tag.ModItemTags;
import com.dipo33.moneymod.item.MoneyItem;
import com.dipo33.moneymod.util.MoneyUtils;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.ItemTagsProvider;
import net.minecraft.item.Item;
import net.minecraft.tags.ITag;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.common.data.ForgeBlockTagsProvider;

public class ModItemTagsProvider extends ItemTagsProvider {

    public ModItemTagsProvider(DataGenerator generator, ForgeBlockTagsProvider blockTags, ExistingFileHelper existingFileHelper) {
        super(generator, blockTags, MoneyMod.MOD_ID, existingFileHelper);
    }

    @Override
    protected void registerTags() {
        for (int cents : MoneyUtils.DENOMINATIONS) {
            ITag.INamedTag<Item> tag = ModItemTags.denomination(cents);
            Builder<Item> builder = getOrCreateBuilder(tag);
            MoneyItem item = MoneyItem.getByValue().get(cents);
            if (item != null) {
                builder.add(item);
            }
            getOrCreateBuilder(ModItemTags.MONEY).addTag(tag);
        }
    }
}
