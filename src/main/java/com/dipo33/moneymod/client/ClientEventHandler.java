package com.dipo33.moneymod.client;

import net.minecraft.client.gui.ScreenManager;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.DeferredWorkQueue;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import com.dipo33.moneymod.MoneyMod;
import com.dipo33.moneymod.client.gui.AtmScreen;
import com.dipo33.moneymod.client.gui.WalletScreen;
import com.dipo33.moneymod.init.ModContainerTypes;

@Mod.EventBusSubscriber(modid = MoneyMod.MODID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ClientEventHandler {

    private static final Logger LOGGER = LogManager.getLogger(MoneyMod.MODID);

    @SubscribeEvent
    public static void onFMLClientSetupEvent(final FMLClientSetupEvent event) {
        // ScreenManager.registerFactory is not safe to call during parallel mod loading so we queue it to run later
        DeferredWorkQueue.runLater(() -> {
            ScreenManager.registerFactory(ModContainerTypes.WALLET.get(), WalletScreen::new);
            ScreenManager.registerFactory(ModContainerTypes.ATM.get(), AtmScreen::new);
            LOGGER.debug("Registered ContainerType Screens");
        });
    }
}
