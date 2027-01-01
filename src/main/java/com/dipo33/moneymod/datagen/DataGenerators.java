package com.dipo33.moneymod.datagen;

import net.minecraft.data.DataGenerator;
import net.minecraftforge.common.data.ForgeBlockTagsProvider;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.GatherDataEvent;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD)
public class DataGenerators {

    @SubscribeEvent
    public static void gatherData(GatherDataEvent event) {
        DataGenerator generator = event.getGenerator();
        ForgeBlockTagsProvider blockTags = new ForgeBlockTagsProvider(generator, event.getExistingFileHelper());
        if (event.includeClient()) {
            generator.addProvider(new ModBlockStateProvider(generator, event.getExistingFileHelper()));
            generator.addProvider(new ModItemModelProvider(generator, event.getExistingFileHelper()));
        }
        if (event.includeServer()) {
            generator.addProvider(new ModRecipeProvider(generator));
            generator.addProvider(new ModLootTableProvider(generator));
            generator.addProvider(new ModItemTagsProvider(generator, blockTags, event.getExistingFileHelper()));
        }
    }
}