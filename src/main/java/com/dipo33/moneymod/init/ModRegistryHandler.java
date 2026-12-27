package com.dipo33.moneymod.init;

import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraftforge.client.event.ModelRegistryEvent;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.registry.VillagerRegistry.VillagerProfession;
import net.minecraftforge.registries.IForgeRegistry;
import com.dipo33.moneymod.config.MoneyConfig;
import com.dipo33.moneymod.util.IHasModel;
import com.dipo33.moneymod.util.Reference;

@Mod.EventBusSubscriber(modid = Reference.MODID)
public class ModRegistryHandler {

    @SubscribeEvent
    public static void onItemRegister(RegistryEvent.Register<Item> event) {
        event.getRegistry().registerAll(ModItems.ITEMS.toArray(new Item[0]));
    }

    @SubscribeEvent
    public static void onBlockRegister(RegistryEvent.Register<Block> event) {
        event.getRegistry().registerAll(ModBlocks.BLOCKS.toArray(new Block[0]));
    }

    @SubscribeEvent
    public static void onModelRegister(ModelRegistryEvent event) {
        for (Item item : ModItems.ITEMS) {
            if (item instanceof IHasModel) {
                ((IHasModel) item).registerModels();
            }
        }

        for (Block block : ModBlocks.BLOCKS) {
            if (block instanceof IHasModel) {
                ((IHasModel) block).registerModels();
            }
        }
    }

    @SubscribeEvent
    public static void onVillagerRegister(final RegistryEvent.Register<VillagerProfession> event) {
        final IForgeRegistry<VillagerProfession> registry = event.getRegistry();

        if (MoneyConfig.allowVillager)
            registry.register(new VillagerProfession(Reference.MODID + ":exchanger", Reference.MODID + ":textures/entity/exchanger.png",
                    Reference.MODID + ":textures/entity/exchanger.png"));
    }
}