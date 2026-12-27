package com.dipo33.moneymod.network.message.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.network.PacketBuffer;
import net.minecraftforge.fml.network.NetworkEvent;
import com.dipo33.moneymod.client.gui.AtmScreen;
import com.dipo33.moneymod.client.gui.widget.AtmTextComponent;
import com.dipo33.moneymod.container.ContainerHelper;

import java.util.function.Supplier;

public class AtmCardBlockedMessage {

    public void encode(PacketBuffer buffer) {
    }

    public static AtmCardBlockedMessage decode(PacketBuffer buffer) {
        return new AtmCardBlockedMessage();
    }

    public void handle(Supplier<NetworkEvent.Context> ctx) {
        ctx.get().enqueueWork(() -> {
            final Screen screen = Minecraft.getInstance().currentScreen;
            if (screen instanceof AtmScreen) {
                AtmScreen atmScreen = (AtmScreen) screen;
                atmScreen.keyPadMode = AtmScreen.KeyPadMode.KeyPadOff;
                atmScreen.displayPIN.clear();
                atmScreen.displayMain = new AtmTextComponent(
                        ContainerHelper.getUnlocalizedText("atm_card_blocked")
                );
            }
        });
        ctx.get().setPacketHandled(true);
    }
}
