package com.dipo33.moneymod.network;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.SimpleNetworkWrapper;
import net.minecraftforge.fml.relauncher.Side;
import com.dipo33.moneymod.network.packet.client.AbstractClientMessageHandler;
import com.dipo33.moneymod.network.packet.client.AtmMovingTextMessage;
import com.dipo33.moneymod.network.packet.client.OpenCloseAtmMessage;
import com.dipo33.moneymod.network.packet.server.CreatePinCodeMessage;
import com.dipo33.moneymod.network.packet.server.DepositMessage;
import com.dipo33.moneymod.network.packet.server.InitATMMessage;
import com.dipo33.moneymod.network.packet.server.LoginMessage;
import com.dipo33.moneymod.network.packet.server.SignCreditCardMessage;
import com.dipo33.moneymod.network.packet.server.WithdrawMessage;
import com.dipo33.moneymod.utils.Reference;;

public class PacketDispatcher {
    private static byte packetId = 0;

    private static final SimpleNetworkWrapper dispatcher = NetworkRegistry.INSTANCE.newSimpleChannel(Reference.MODID);

    public static final void registerPackets() {
        PacketDispatcher.registerMessage(OpenCloseAtmMessage.Handler.class, OpenCloseAtmMessage.class);
        PacketDispatcher.registerMessage(AtmMovingTextMessage.Handler.class, AtmMovingTextMessage.class);
        PacketDispatcher.registerMessage(SignCreditCardMessage.Handler.class, SignCreditCardMessage.class);
        PacketDispatcher.registerMessage(CreatePinCodeMessage.Handler.class, CreatePinCodeMessage.class);
        PacketDispatcher.registerMessage(LoginMessage.Handler.class, LoginMessage.class);
        PacketDispatcher.registerMessage(WithdrawMessage.Handler.class, WithdrawMessage.class);
        PacketDispatcher.registerMessage(DepositMessage.Handler.class, DepositMessage.class);
        PacketDispatcher.registerMessage(InitATMMessage.Handler.class, InitATMMessage.class);
    }

    private static final <REQ extends IMessage, REPLY extends IMessage> void registerMessage(Class<? extends IMessageHandler<REQ, REPLY>> handlerClass,
            Class<REQ> messageClass) {
        Side side = AbstractClientMessageHandler.class.isAssignableFrom(handlerClass) ? Side.CLIENT : Side.SERVER;
        PacketDispatcher.dispatcher.registerMessage(handlerClass, messageClass, packetId++, side);
    }

    public static final void sendTo(IMessage message, EntityPlayerMP player) {
        PacketDispatcher.dispatcher.sendTo(message, player);
    }

    public static final void sendToAllAround(IMessage message, NetworkRegistry.TargetPoint point) {
        PacketDispatcher.dispatcher.sendToAllAround(message, point);
    }

    public static final void sendToAllAround(IMessage message, int dimension, double x, double y, double z, double range) {
        PacketDispatcher.sendToAllAround(message, new NetworkRegistry.TargetPoint(dimension, x, y, z, range));
    }

    public static final void sendToAllAround(IMessage message, EntityPlayer player, double range) {
        PacketDispatcher.sendToAllAround(message, player.world.provider.getDimension(), player.posX, player.posY, player.posZ, range);
    }

    public static final void sendToDimension(IMessage message, int dimensionId) {
        PacketDispatcher.dispatcher.sendToDimension(message, dimensionId);
    }

    public static final void sendToServer(IMessage message) {
        PacketDispatcher.dispatcher.sendToServer(message);
    }
}