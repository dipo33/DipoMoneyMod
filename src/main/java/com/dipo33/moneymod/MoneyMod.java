package com.dipo33.moneymod;

import com.dipo33.moneymod.capability.CreditCardInfo;
import com.dipo33.moneymod.capability.ICreditCardInfo;
import com.dipo33.moneymod.capability.storage.CreditCardStorage;
import com.dipo33.moneymod.config.MoneyConfig;
import com.dipo33.moneymod.init.ModBlocks;
import com.dipo33.moneymod.init.ModContainerTypes;
import com.dipo33.moneymod.init.ModItems;
import com.dipo33.moneymod.init.ModPOITypes;
import com.dipo33.moneymod.init.ModTileEntityTypes;
import com.dipo33.moneymod.init.ModVillagerProfessions;
import com.dipo33.moneymod.network.ModPacketHandler;
import net.minecraft.village.PointOfInterestType;
import net.minecraftforge.common.capabilities.CapabilityManager;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.DeferredWorkQueue;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(MoneyMod.MOD_ID)
public class MoneyMod {

    public static final String MOD_ID = "dipomoneymod";

    public MoneyMod() {
        final IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();

        modEventBus.addListener(this::setup);

        ModLoadingContext.get().registerConfig(ModConfig.Type.COMMON, MoneyConfig.COMMON_SPEC);

        ModBlocks.BLOCKS.register(modEventBus);
        ModItems.ITEMS.register(modEventBus);
        ModContainerTypes.CONTAINER_TYPES.register(modEventBus);
        ModTileEntityTypes.TILE_ENTITY_TYPES.register(modEventBus);
        ModPOITypes.POI_TYPES.register(modEventBus);
        ModVillagerProfessions.PROFESSIONS.register(modEventBus);
    }

    @SuppressWarnings("deprecation")
    private void setup(final FMLCommonSetupEvent event) {
        DeferredWorkQueue.runLater(() -> PointOfInterestType.registerBlockStates(ModPOITypes.ATM.get()));

        CapabilityManager.INSTANCE.register(ICreditCardInfo.class, new CreditCardStorage(), CreditCardInfo::new);

        ModPacketHandler.registerMessages();
    }
}
