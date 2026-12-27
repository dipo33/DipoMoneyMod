package com.dipo33.moneymod.datagen;

import net.minecraft.data.DataGenerator;
import net.minecraft.data.ItemTagsProvider;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.common.data.ForgeBlockTagsProvider;
import com.dipo33.moneymod.MoneyMod;
import com.dipo33.moneymod.datagen.tag.ModItemTags;
import com.dipo33.moneymod.init.ModItems;

public class ModItemTagsProvider extends ItemTagsProvider {

    public ModItemTagsProvider(DataGenerator generator, ForgeBlockTagsProvider blockTags, ExistingFileHelper existingFileHelper) {
        super(generator, blockTags, MoneyMod.MODID, existingFileHelper);
    }

    @Override
    protected void registerTags() {
        super.registerTags();
        getOrCreateBuilder(ModItemTags.MONEY).add(ModItems.CENT_1.get(), ModItems.CENT_2.get(), ModItems.CENT_5.get(),
                ModItems.CENT_10.get(), ModItems.CENT_20.get(), ModItems.CENT_50.get(), ModItems.EURO_1.get(),
                ModItems.EURO_2.get(), ModItems.EURO_5.get(), ModItems.EURO_10.get(), ModItems.EURO_20.get(),
                ModItems.EURO_50.get(), ModItems.EURO_100.get(), ModItems.EURO_200.get(), ModItems.EURO_500.get());
    }
}
