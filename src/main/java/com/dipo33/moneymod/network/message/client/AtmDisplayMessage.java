package com.dipo33.moneymod.network.message.client;

import com.dipo33.moneymod.atm.AtmDisplay;
import com.dipo33.moneymod.atm.AtmMessage;
import com.dipo33.moneymod.atm.AtmState;
import com.dipo33.moneymod.client.gui.AtmScreen;
import com.dipo33.moneymod.network.PacketUtils;
import io.netty.buffer.ByteBuf;
import net.minecraft.entity.player.EntityPlayer;
import cpw.mods.fml.common.network.ByteBufUtils;
import cpw.mods.fml.common.network.simpleimpl.IMessage;
import cpw.mods.fml.common.network.simpleimpl.MessageContext;

public class AtmDisplayMessage implements IMessage {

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
        windowId = buffer.readInt();
        display = new AtmDisplay(AtmState.values()[buffer.readByte()], AtmMessage.values()[buffer.readByte()],
            PacketUtils.readStrings(buffer));
    }

    @Override
    public void toBytes(ByteBuf buffer) {
        buffer.writeInt(windowId);
        buffer.writeByte(display.state.ordinal());
        buffer.writeByte(display.message.ordinal());
        PacketUtils.writeStrings(buffer, display.arguments);
    }

    public static class Handler extends AbstractClientMessageHandler<AtmDisplayMessage> {

        @Override
        protected IMessage handle(EntityPlayer player, AtmDisplayMessage message, MessageContext ctx) {
            AtmScreen.receive(message.windowId, message.display);
            return null;
        }
    }
}
