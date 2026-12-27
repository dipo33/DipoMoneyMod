package com.dipo33.moneymod.proxy;

import cpw.mods.fml.common.event.FMLInitializationEvent;
import cpw.mods.fml.common.event.FMLPostInitializationEvent;
import cpw.mods.fml.common.event.FMLPreInitializationEvent;
import cpw.mods.fml.common.event.FMLServerStartingEvent;
import cpw.mods.fml.common.network.simpleimpl.MessageContext;
import net.minecraft.entity.player.EntityPlayer;
import com.dipo33.moneymod.MoneyMod;
import com.dipo33.moneymod.config.MoneyConfig;
import com.dipo33.moneymod.init.ModBlocks;
import com.dipo33.moneymod.init.ModItems;
import com.dipo33.moneymod.init.ModOreDictionary;
import com.dipo33.moneymod.init.ModRecipes;
import com.dipo33.moneymod.init.ModRegistration;
import com.dipo33.moneymod.network.ModPacketHandler;

public class CommonProxy {

    public void preInit(FMLPreInitializationEvent event) {
        ModItems.register();
        ModBlocks.register();
        ModPacketHandler.registerPackets();
        MoneyConfig.loadConfiguration(event);
        MoneyMod.LOGGER.info("FMLPreInitializationEvent on Server side");
    }

    public void init(FMLInitializationEvent event) {
        ModOreDictionary.registerOreDicts();
        ModRecipes.registerRecipes();
        if (MoneyConfig.allowVillager)
            ModRegistration.registerVillagers();
        ModRegistration.registerHandlers();
        ModRegistration.registerEventHandlers();
        ModRegistration.registerTileEntities();
        MoneyMod.LOGGER.info("FMLInitializationEvent on Server side");
    }

    public void postInit(FMLPostInitializationEvent event) {
        MoneyMod.LOGGER.info("FMLPostInitializationEvent on Server side");
    }

    public void serverStarting(FMLServerStartingEvent event) {
    }

    public EntityPlayer getPlayerEntity(MessageContext ctx) {
        return ctx.getServerHandler().playerEntity;
    }
}