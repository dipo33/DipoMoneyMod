package com.dipo33.moneymod.network.message.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.network.PacketBuffer;
import net.minecraftforge.fml.network.NetworkEvent;
import com.dipo33.moneymod.client.gui.AtmScreen;
import com.dipo33.moneymod.client.gui.widget.AtmTextComponent;
import com.dipo33.moneymod.container.ContainerHelper;

import java.util.function.Supplier;

public class AtmCardSignedMessage {

    private final boolean cardSigned;
    private final String owner;

    public AtmCardSignedMessage(boolean cardSigned, String owner) {
        this.cardSigned = cardSigned;
        this.owner = owner;
    }

    public void encode(PacketBuffer buffer) {
        buffer.writeBoolean(cardSigned);
        buffer.writeString(owner);
    }

    public static AtmCardSignedMessage decode(PacketBuffer buffer) {
        return new AtmCardSignedMessage(buffer.readBoolean(), buffer.readString());
    }

    public void handle(Supplier<NetworkEvent.Context> ctx) {
        ctx.get().enqueueWork(() -> {
            final Screen screen = Minecraft.getInstance().currentScreen;
            if (screen instanceof AtmScreen) {
                AtmScreen atmScreen = (AtmScreen) screen;
                atmScreen.keyPadMode = cardSigned ? AtmScreen.KeyPadMode.Login : AtmScreen.KeyPadMode.SetPin;
                atmScreen.displayPIN.clear();
                if (cardSigned)
                    atmScreen.displayMain = new AtmTextComponent(
                            ContainerHelper.getUnlocalizedText("atm_login"),
                            this.owner
                    );
                else
                    atmScreen.displayMain = new AtmTextComponent(
                            ContainerHelper.getUnlocalizedText("card_not_signed")
                    );
            }
        });
        ctx.get().setPacketHandled(true);
    }
}
