package com.dipo33.moneymod.init;

import com.dipo33.moneymod.MoneyMod;
import com.dipo33.moneymod.item.MoneyItem;
import com.dipo33.moneymod.item.WalletItem;
import net.minecraft.item.Item;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = MoneyMod.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class ModRegistryHandler {

    @SubscribeEvent
    public static void onItemRegister(final RegistryEvent.Register<Item> event) {
        event.getRegistry().registerAll(
            create("cent1", 1),
            create("cent2", 2),
            create("cent5", 5),
            create("cent10", 10),
            create("cent20", 20),
            create("cent50", 50),
            create("euro1", 100),
            create("euro2", 200),
            create("euro5", 500),
            create("euro10", 1000),
            create("euro20", 2000),
            create("euro50", 5000),
            create("euro100", 10000),
            create("euro200", 20000),
            create("euro500", 50000),
            new WalletItem(properties()).setRegistryName(new ResourceLocation(MoneyMod.MOD_ID, "wallet"))
        );
    }

    private static Item create(String name, int value) {
        return new MoneyItem(properties(), value)
            .setRegistryName(new ResourceLocation(MoneyMod.MOD_ID, name));
    }

    private static Item.Properties properties() {
        return new Item.Properties().group(ModItemGroups.MOD_ITEM_GROUP);
    }
}
