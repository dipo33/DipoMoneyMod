package com.dipo33.moneymod;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import net.minecraft.item.Item;
import net.minecraft.item.ItemGroup;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import com.dipo33.moneymod.item.ModItems;
import com.dipo33.moneymod.util.Reference;

@Mod(Reference.MODID)
public class MoneyMod {

    public static MoneyMod instance;
    private static final Logger LOGGER = LogManager.getLogger(Reference.MODID);

    public MoneyMod() {
        instance = this;

        FMLJavaModLoadingContext.get().getModEventBus().addListener(this::setup);
        FMLJavaModLoadingContext.get().getModEventBus().addListener(this::clientRegistries);

        MinecraftForge.EVENT_BUS.register(this);
    }

    // Pre-Init
    private void setup(final FMLCommonSetupEvent event) {
        LOGGER.info("Setup method registered.");
    }

    // Pre-Init
    private void clientRegistries(final FMLClientSetupEvent event) {
        LOGGER.info("ClientRegistries method registered.");
    }

    @Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD)
    public static class RegistryEvents {

        @SubscribeEvent
        public static void registerItems(final RegistryEvent.Register<Item> event) {

            event.getRegistry().registerAll(
                    ModItems.cent1 = new Item(new Item.Properties().group(ItemGroup.MISC)).setRegistryName(location("cent1")),
                    ModItems.cent2 = new Item(new Item.Properties().group(ItemGroup.MISC)).setRegistryName(location("cent2")),
                    ModItems.cent5 = new Item(new Item.Properties().group(ItemGroup.MISC)).setRegistryName(location("cent5")),
                    ModItems.cent10 = new Item(new Item.Properties().group(ItemGroup.MISC)).setRegistryName(location("cent10")),
                    ModItems.cent20 = new Item(new Item.Properties().group(ItemGroup.MISC)).setRegistryName(location("cent20")),
                    ModItems.cent50 = new Item(new Item.Properties().group(ItemGroup.MISC)).setRegistryName(location("cent50")),
                    ModItems.euro1 = new Item(new Item.Properties().group(ItemGroup.MISC)).setRegistryName(location("euro1")),
                    ModItems.euro2 = new Item(new Item.Properties().group(ItemGroup.MISC)).setRegistryName(location("euro2")),
                    ModItems.euro5 = new Item(new Item.Properties().group(ItemGroup.MISC)).setRegistryName(location("euro5")),
                    ModItems.euro10 = new Item(new Item.Properties().group(ItemGroup.MISC)).setRegistryName(location("euro10")),
                    ModItems.euro20 = new Item(new Item.Properties().group(ItemGroup.MISC)).setRegistryName(location("euro20")),
                    ModItems.euro50 = new Item(new Item.Properties().group(ItemGroup.MISC)).setRegistryName(location("euro50")),
                    ModItems.euro100 = new Item(new Item.Properties().group(ItemGroup.MISC)).setRegistryName(location("euro100")),
                    ModItems.euro200 = new Item(new Item.Properties().group(ItemGroup.MISC)).setRegistryName(location("euro200")),
                    ModItems.euro500 = new Item(new Item.Properties().group(ItemGroup.MISC)).setRegistryName(location("euro500"))
            );

            LOGGER.info("Items registered.");
        }
    }

    private static ResourceLocation location(String name) {
        return new ResourceLocation(Reference.MODID, name);
    }
}
