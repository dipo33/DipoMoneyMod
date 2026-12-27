package com.dipo33.moneymod.proxy;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import com.dipo33.moneymod.config.MoneyConfig;
import com.dipo33.moneymod.entity.villager.MoneyVillager;
import com.dipo33.moneymod.init.ModOreDictionary;
import com.dipo33.moneymod.init.ModRegistration;
import com.dipo33.moneymod.network.ModPacketHandler;

public class CommonProxy {

    public void registerItemRenderer(Item item, int meta, String id) {
    }

    public void preInit(FMLPreInitializationEvent event) {
        ModPacketHandler.registerPackets();
        ModRegistration.registerTileEntities();
        MoneyConfig.loadConfiguration(event);
    }

    public void init(FMLInitializationEvent event) {
        ModOreDictionary.registerOreDicts();
        ModRegistration.registerHandlers();
        if (MoneyConfig.allowVillager)
            MoneyVillager.associateCareersAndTrades();
    }

    public EntityPlayer getPlayerEntity(MessageContext ctx) {
        return ctx.getServerHandler().player;
    }
}