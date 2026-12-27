package com.dipo33.moneymod.network.message.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.network.PacketBuffer;
import net.minecraftforge.fml.network.NetworkEvent;
import com.dipo33.moneymod.client.gui.AtmScreen;
import com.dipo33.moneymod.client.gui.widget.AtmTextComponent;
import com.dipo33.moneymod.container.ContainerHelper;

import java.util.function.Supplier;

public class AtmWrongPasswordMessage {

    private final int attemptsLeft;

    public AtmWrongPasswordMessage(int attemptsLeft) {
        this.attemptsLeft = attemptsLeft;
    }

    public void encode(PacketBuffer buffer) {
        buffer.writeInt(attemptsLeft);
    }

    public static AtmWrongPasswordMessage decode(PacketBuffer buffer) {
        return new AtmWrongPasswordMessage(buffer.readInt());
    }

    public void handle(Supplier<NetworkEvent.Context> ctx) {
        ctx.get().enqueueWork(() -> {
            final Screen screen = Minecraft.getInstance().currentScreen;
            if (screen instanceof AtmScreen) {
                AtmScreen atmScreen = (AtmScreen) screen;
                atmScreen.keyPadMode = AtmScreen.KeyPadMode.Login;
                atmScreen.displayPIN.clear();
                atmScreen.displayMain = new AtmTextComponent(
                        ContainerHelper.getUnlocalizedText("atm_wrong_password"),
                        this.attemptsLeft
                );
            }
        });
        ctx.get().setPacketHandled(true);
    }
}
