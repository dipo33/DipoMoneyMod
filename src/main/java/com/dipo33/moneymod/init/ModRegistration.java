package com.dipo33.moneymod.init;

import com.dipo33.moneymod.MoneyMod;
import com.dipo33.moneymod.config.MoneyConfig;
import com.dipo33.moneymod.entity.villager.ModVillagerTrades;
import com.dipo33.moneymod.event.EventHandler;
import com.dipo33.moneymod.network.GuiHandler;
import com.dipo33.moneymod.network.MainThreadTasks;
import com.dipo33.moneymod.tileentity.AtmTileEntity;
import cpw.mods.fml.common.FMLCommonHandler;
import cpw.mods.fml.common.network.NetworkRegistry;
import cpw.mods.fml.common.registry.GameRegistry;
import cpw.mods.fml.common.registry.VillagerRegistry;
import net.minecraftforge.common.MinecraftForge;

public class ModRegistration {

    public static void registerHandlers() {
        NetworkRegistry.INSTANCE.registerGuiHandler(MoneyMod.instance, new GuiHandler());

        final EventHandler eventHandler = new EventHandler();
        MinecraftForge.EVENT_BUS.register(eventHandler);
        // Player login events are posted on FML's bus.
        FMLCommonHandler.instance().bus().register(eventHandler);
        FMLCommonHandler.instance().bus().register(new MainThreadTasks());
    }

    public static void registerTileEntities() {
        GameRegistry.registerTileEntity(AtmTileEntity.class, MoneyMod.MOD_ID + ":te_atm");
    }

    public static void registerVillagers() {
        VillagerRegistry.instance().registerVillageTradeHandler(ModVillagerTrades.VILLAGER_EXCHANGER_ID,
            new ModVillagerTrades());
        // Not a synced registry, it only adds the ID to the random professions of new villagers.
        if (MoneyConfig.allowExchanger)
            VillagerRegistry.instance().registerVillagerId(ModVillagerTrades.VILLAGER_EXCHANGER_ID);
    }
}
