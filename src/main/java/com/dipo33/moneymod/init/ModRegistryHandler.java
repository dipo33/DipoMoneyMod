package com.dipo33.moneymod.init;

import com.dipo33.moneymod.MoneyMod;
import com.dipo33.moneymod.item.MoneyItem;
import com.dipo33.moneymod.item.WalletItem;
import net.minecraft.item.Item;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.registry.VillagerRegistry.VillagerProfession;

@Mod.EventBusSubscriber(modid = MoneyMod.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class ModRegistryHandler {

    @SubscribeEvent
    public static void onItemRegister(final RegistryEvent.Register<Item> event) {
        event.getRegistry().registerAll(
            createMoneyItem("cent1", 1),
            createMoneyItem("cent2", 2),
            createMoneyItem("cent5", 5),
            createMoneyItem("cent10", 10),
            createMoneyItem("cent20", 20),
            createMoneyItem("cent50", 50),
            createMoneyItem("euro1", 100),
            createMoneyItem("euro2", 200),
            createMoneyItem("euro5", 500),
            createMoneyItem("euro10", 1000),
            createMoneyItem("euro20", 2000),
            createMoneyItem("euro50", 5000),
            createMoneyItem("euro100", 10000),
            createMoneyItem("euro200", 20000),
            createMoneyItem("euro500", 50000),
            new WalletItem(properties()).setRegistryName(new ResourceLocation(MoneyMod.MOD_ID, "wallet"))
        );
    }

    @SubscribeEvent
    public static void onVillagerRegister(final RegistryEvent.Register<VillagerProfession> event) {
        event.getRegistry().register(new VillagerProfession(MoneyMod.MOD_ID + ":exchanger", MoneyMod.MOD_ID + ":textures/entity/exchanger.png",
            MoneyMod.MOD_ID + ":textures/entity/zombie_exchanger.png"));
    }

    private static Item createMoneyItem(String name, int value) {
        return new MoneyItem(properties(), value)
            .setRegistryName(new ResourceLocation(MoneyMod.MOD_ID, name));
    }

    private static Item.Properties properties() {
        return new Item.Properties().group(ModItemGroups.MOD_ITEM_GROUP);
    }
}
