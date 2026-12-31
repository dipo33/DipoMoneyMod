package com.dipo33.moneymod;

import com.dipo33.moneymod.config.MoneyConfig;
import com.dipo33.moneymod.entity.villager.ExchangerSelectionFilter;
import com.dipo33.moneymod.entity.villager.ModVillagerTrades;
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
    }
}
