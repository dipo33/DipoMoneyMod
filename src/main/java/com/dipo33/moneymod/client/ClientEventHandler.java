package com.dipo33.moneymod.client;

import com.dipo33.moneymod.MoneyMod;
import com.dipo33.moneymod.client.gui.WalletScreen;
import com.dipo33.moneymod.container.WalletContainerProvider;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.util.EnumHand;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.ExtensionPoint;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.network.FMLPlayMessages;

import javax.annotation.Nullable;

@Mod.EventBusSubscriber(modid = MoneyMod.MOD_ID, value = Dist.CLIENT, bus = Mod.EventBusSubscriber.Bus.MOD)
public class ClientEventHandler {

    @SubscribeEvent
    public static void onFMLClientSetupEvent(final FMLClientSetupEvent event) {
        // This version has one factory per mod for all the screens the server opens
        ModLoadingContext.get().registerExtensionPoint(ExtensionPoint.GUIFACTORY, () -> ClientEventHandler::createScreen);
    }

    @Nullable
    private static GuiScreen createScreen(FMLPlayMessages.OpenContainer message) {
        if (!message.getId().equals(WalletContainerProvider.GUI_ID))
            return null;

        EnumHand hand = message.getAdditionalData().readEnumValue(EnumHand.class);
        return new WalletScreen(Minecraft.getInstance().player.inventory, hand);
    }
}
