package com.dipo33.moneymod.init;

import com.dipo33.moneymod.MoneyMod;
import com.dipo33.moneymod.config.MoneyConfig;
import com.dipo33.moneymod.item.CreditCardItem;
import com.dipo33.moneymod.item.MoneyItem;
import com.dipo33.moneymod.item.WalletItem;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraftforge.client.event.ModelRegistryEvent;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraftforge.fml.common.registry.VillagerRegistry.VillagerProfession;
import net.minecraftforge.registries.IForgeRegistry;

import java.util.Objects;

@Mod.EventBusSubscriber(modid = MoneyMod.MOD_ID)
public class ModRegistryHandler {

    @SubscribeEvent
    public static void onItemRegister(RegistryEvent.Register<Item> event) {
        event.getRegistry().registerAll(
            new MoneyItem("cent1", 1),
            new MoneyItem("cent2", 2),
            new MoneyItem("cent5", 5),
            new MoneyItem("cent10", 10),
            new MoneyItem("cent20", 20),
            new MoneyItem("cent50", 50),
            new MoneyItem("euro1", 100),
            new MoneyItem("euro2", 200),
            new MoneyItem("euro5", 500),
            new MoneyItem("euro10", 1000),
            new MoneyItem("euro20", 2000),
            new MoneyItem("euro50", 5000),
            new MoneyItem("euro100", 10000),
            new MoneyItem("euro200", 20000),
            new MoneyItem("euro500", 50000),
            new WalletItem("wallet"),
            new CreditCardItem("credit_card"),
            new ItemBlock(ModBlocks.atm).setRegistryName(Objects.requireNonNull(ModBlocks.atm.getRegistryName()))
        );
    }

    @SubscribeEvent
    public static void onBlockRegister(RegistryEvent.Register<Block> event) {
        event.getRegistry().registerAll(ModBlocks.BLOCKS.toArray(new Block[0]));
    }

    @SubscribeEvent
    public static void onModelRegister(ModelRegistryEvent event) {
        for (Item item : ForgeRegistries.ITEMS) {
            if (MoneyMod.MOD_ID.equals(Objects.requireNonNull(item.getRegistryName()).getNamespace()))
                MoneyMod.proxy.registerItemRenderer(item, 0, "inventory");
        }
    }

    @SubscribeEvent
    public static void onVillagerRegister(final RegistryEvent.Register<VillagerProfession> event) {
        final IForgeRegistry<VillagerProfession> registry = event.getRegistry();

        if (MoneyConfig.allowVillager)
            registry.register(new VillagerProfession(MoneyMod.MOD_ID + ":exchanger", MoneyMod.MOD_ID + ":textures/entity/exchanger.png",
                MoneyMod.MOD_ID + ":textures/entity/exchanger.png"));
    }
}
