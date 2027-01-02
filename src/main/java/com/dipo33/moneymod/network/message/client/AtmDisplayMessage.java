package com.dipo33.moneymod.network.message.client;

import com.dipo33.moneymod.atm.AtmDisplay;
import com.dipo33.moneymod.atm.AtmMessage;
import com.dipo33.moneymod.atm.AtmState;
import com.dipo33.moneymod.client.gui.AtmScreen;
import com.dipo33.moneymod.network.PacketUtils;
import io.netty.buffer.ByteBuf;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.network.PacketBuffer;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;

import javax.annotation.Nullable;

public class AtmDisplayMessage implements IMessage {

    private static final int MAX_ARGUMENT_LENGTH = 64;

    private int windowId;
    private AtmDisplay display;

    public AtmDisplayMessage() {
    }

    public AtmDisplayMessage(int windowId, AtmDisplay display) {
        this.windowId = windowId;
        this.display = display;
    }

    @Override
    public void fromBytes(ByteBuf buffer) {
        final PacketBuffer packet = new PacketBuffer(buffer);
        windowId = packet.readInt();
        display = new AtmDisplay(packet.readEnumValue(AtmState.class), packet.readEnumValue(AtmMessage.class),
            PacketUtils.readStrings(packet, MAX_ARGUMENT_LENGTH));
    }

    @Override
    public void toBytes(ByteBuf buffer) {
        final PacketBuffer packet = new PacketBuffer(buffer);
        packet.writeInt(windowId);
        packet.writeEnumValue(display.state);
        packet.writeEnumValue(display.message);
        PacketUtils.writeStrings(packet, display.arguments);
    }

    public static class Handler extends AbstractClientMessageHandler<AtmDisplayMessage> {

        @Override
        @Nullable
        protected IMessage handle(EntityPlayer player, AtmDisplayMessage message, MessageContext ctx) {
            AtmScreen.receive(message.windowId, message.display);
            return null;
        }
    }
}
