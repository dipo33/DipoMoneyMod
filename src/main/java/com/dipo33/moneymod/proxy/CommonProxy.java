package com.dipo33.moneymod.proxy;

import com.dipo33.moneymod.capability.CreditCardInfo;
import com.dipo33.moneymod.capability.ICreditCardInfo;
import com.dipo33.moneymod.capability.storage.CreditCardStorage;
import com.dipo33.moneymod.config.MoneyConfig;
import com.dipo33.moneymod.entity.villager.ExchangerSelectionFilter;
import com.dipo33.moneymod.entity.villager.ModVillagerTrades;
import com.dipo33.moneymod.init.ModOreDictionary;
import com.dipo33.moneymod.init.ModRegistration;
import com.dipo33.moneymod.network.ModPacketHandler;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraftforge.common.capabilities.CapabilityManager;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;

public class CommonProxy {

    public void registerItemRenderer(Item item, int meta, String id) {
    }

    public void preInit(FMLPreInitializationEvent event) {
        CapabilityManager.INSTANCE.register(ICreditCardInfo.class, new CreditCardStorage(), CreditCardInfo::new);
        ModPacketHandler.registerMessages();
        ModRegistration.registerTileEntities();
        MoneyConfig.loadConfiguration(event);
    }

    public void init(FMLInitializationEvent event) {
        ModOreDictionary.registerEntries();
        ModRegistration.registerHandlers();
        ModVillagerTrades.associateCareersAndTrades();
        if (!MoneyConfig.allowExchanger)
            ExchangerSelectionFilter.install();
    }

    public EntityPlayer getPlayerEntity(MessageContext ctx) {
        return ctx.getServerHandler().player;
    }
}
