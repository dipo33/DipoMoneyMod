package com.dipo33.moneymod;

import com.dipo33.moneymod.item.ModItems;
import com.dipo33.moneymod.util.Reference;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroup;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod(Reference.MODID)
public class MoneyMod {

    public static MoneyMod instance;

    public MoneyMod() {
        instance = this;

        MinecraftForge.EVENT_BUS.register(this);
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
        }
    }

    private static ResourceLocation location(String name) {
        return new ResourceLocation(Reference.MODID, name);
    }
}
