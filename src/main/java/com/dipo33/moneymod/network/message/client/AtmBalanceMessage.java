package com.dipo33.moneymod.network.message.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.network.PacketBuffer;
import net.minecraftforge.fml.network.NetworkEvent;
import com.dipo33.moneymod.client.gui.AtmScreen;
import com.dipo33.moneymod.client.gui.widget.AtmBalanceTextComponent;
import com.dipo33.moneymod.client.gui.widget.AtmPinTextComponent;
import com.dipo33.moneymod.client.gui.widget.AtmTextComponent;
import com.dipo33.moneymod.container.ContainerHelper;

import java.util.function.Supplier;

public class AtmBalanceMessage {

    private final int balance;

    public AtmBalanceMessage(int balance) {
        this.balance = balance;
    }

    public void encode(PacketBuffer buffer) {
        buffer.writeInt(balance);
    }

    public static AtmBalanceMessage decode(PacketBuffer buffer) {
        return new AtmBalanceMessage(buffer.readInt());
    }

    public void handle(Supplier<NetworkEvent.Context> ctx) {
        ctx.get().enqueueWork(() -> {
            final Screen screen = Minecraft.getInstance().currentScreen;
            if (screen instanceof AtmScreen) {
                AtmScreen atmScreen = (AtmScreen) screen;
                atmScreen.keyPadMode = AtmScreen.KeyPadMode.Balance;
                atmScreen.displayPIN.clear();
                atmScreen.displayPIN.setDisplayMode(AtmPinTextComponent.DisplayMode.Balance);
                atmScreen.displayMain = new AtmTextComponent(
                        ContainerHelper.getUnlocalizedText("atm_balance"),
                        new AtmBalanceTextComponent(this.balance)
                );
            }
        });
        ctx.get().setPacketHandled(true);
    }
}
