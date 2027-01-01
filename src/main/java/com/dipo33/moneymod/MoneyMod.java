package com.dipo33.moneymod;

import com.dipo33.moneymod.capability.CreditCardInfo;
import com.dipo33.moneymod.capability.ICreditCardInfo;
import com.dipo33.moneymod.capability.storage.CreditCardStorage;
import com.dipo33.moneymod.config.MoneyConfig;
import com.dipo33.moneymod.entity.villager.ExchangerSelectionFilter;
import com.dipo33.moneymod.entity.villager.ModVillagerTrades;
import com.dipo33.moneymod.network.ModPacketHandler;
import net.minecraftforge.common.capabilities.CapabilityManager;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(MoneyMod.MOD_ID)
public class MoneyMod {

    public static final String MOD_ID = "dipomoneymod";

    public MoneyMod() {
        FMLJavaModLoadingContext.get().getModEventBus().addListener(this::setup);

        ModLoadingContext.get().registerConfig(ModConfig.Type.COMMON, MoneyConfig.COMMON_SPEC);
    }

    private void setup(final FMLCommonSetupEvent event) {
        ModVillagerTrades.associateCareersAndTrades();
        if (!MoneyConfig.allowExchanger)
            ExchangerSelectionFilter.install();

        CapabilityManager.INSTANCE.register(ICreditCardInfo.class, new CreditCardStorage(), CreditCardInfo::new);

        ModPacketHandler.registerMessages();
    }
}
