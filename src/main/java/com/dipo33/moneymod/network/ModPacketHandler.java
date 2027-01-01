package com.dipo33.moneymod.network;

import com.dipo33.moneymod.MoneyMod;
import com.dipo33.moneymod.network.message.client.AbstractClientMessageHandler;
import com.dipo33.moneymod.network.message.client.AtmDisplayMessage;
import com.dipo33.moneymod.network.message.server.AtmActionMessage;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.SimpleNetworkWrapper;
import net.minecraftforge.fml.relauncher.Side;

public class ModPacketHandler {

    private static final SimpleNetworkWrapper dispatcher = NetworkRegistry.INSTANCE.newSimpleChannel(MoneyMod.MOD_ID);
    private static byte packetId = 0;

    public static final void registerPackets() {
        ModPacketHandler.registerMessage(AtmActionMessage.Handler.class, AtmActionMessage.class);
        ModPacketHandler.registerMessage(AtmDisplayMessage.Handler.class, AtmDisplayMessage.class);
    }

    private static final <REQ extends IMessage, REPLY extends IMessage> void registerMessage(Class<? extends IMessageHandler<REQ, REPLY>> handlerClass,
                                                                                             Class<REQ> messageClass) {
        Side side = AbstractClientMessageHandler.class.isAssignableFrom(handlerClass) ? Side.CLIENT : Side.SERVER;
        ModPacketHandler.dispatcher.registerMessage(handlerClass, messageClass, packetId++, side);
    }

    public static final void sendTo(IMessage message, EntityPlayerMP player) {
        ModPacketHandler.dispatcher.sendTo(message, player);
    }

    public static final void sendToServer(IMessage message) {
        ModPacketHandler.dispatcher.sendToServer(message);
    }
}
