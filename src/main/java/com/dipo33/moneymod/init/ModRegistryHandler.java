package com.dipo33.moneymod.init;

import com.dipo33.moneymod.util.Reference;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroup;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = Reference.MODID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class ModRegistryHandler {

    @SubscribeEvent
    public static void onItemRegister(final RegistryEvent.Register<Item> event) {
        event.getRegistry().registerAll(
            create("cent1"),
            create("cent2"),
            create("cent5"),
            create("cent10"),
            create("cent20"),
            create("cent50"),
            create("euro1"),
            create("euro2"),
            create("euro5"),
            create("euro10"),
            create("euro20"),
            create("euro50"),
            create("euro100"),
            create("euro200"),
            create("euro500")
        );
    }

    private static Item create(String name) {
        return new Item(new Item.Properties().group(ItemGroup.MISC))
            .setRegistryName(new ResourceLocation(Reference.MODID, name));
    }
}
