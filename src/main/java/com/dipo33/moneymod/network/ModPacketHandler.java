package com.dipo33.moneymod.network;

import com.dipo33.moneymod.network.message.client.AbstractClientMessageHandler;
import com.dipo33.moneymod.network.message.client.AtmMovingTextMessage;
import com.dipo33.moneymod.network.message.client.AtmOpenCloseMessage;
import com.dipo33.moneymod.network.message.server.AtmCreatePinMessage;
import com.dipo33.moneymod.network.message.server.AtmDepositMessage;
import com.dipo33.moneymod.network.message.server.AtmInitMessage;
import com.dipo33.moneymod.network.message.server.AtmLoginMessage;
import com.dipo33.moneymod.network.message.server.AtmSignCardMessage;
import com.dipo33.moneymod.network.message.server.AtmWithdrawMessage;
import com.dipo33.moneymod.util.Reference;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.SimpleNetworkWrapper;
import net.minecraftforge.fml.relauncher.Side;

public class ModPacketHandler {
    private static byte packetId = 0;

    private static final SimpleNetworkWrapper dispatcher = NetworkRegistry.INSTANCE.newSimpleChannel(Reference.MODID);

    public static final void registerPackets() {
        ModPacketHandler.registerMessage(AtmOpenCloseMessage.Handler.class, AtmOpenCloseMessage.class);
        ModPacketHandler.registerMessage(AtmMovingTextMessage.Handler.class, AtmMovingTextMessage.class);
        ModPacketHandler.registerMessage(AtmSignCardMessage.Handler.class, AtmSignCardMessage.class);
        ModPacketHandler.registerMessage(AtmCreatePinMessage.Handler.class, AtmCreatePinMessage.class);
        ModPacketHandler.registerMessage(AtmLoginMessage.Handler.class, AtmLoginMessage.class);
        ModPacketHandler.registerMessage(AtmWithdrawMessage.Handler.class, AtmWithdrawMessage.class);
        ModPacketHandler.registerMessage(AtmDepositMessage.Handler.class, AtmDepositMessage.class);
        ModPacketHandler.registerMessage(AtmInitMessage.Handler.class, AtmInitMessage.class);
    }

    private static final <REQ extends IMessage, REPLY extends IMessage> void registerMessage(Class<? extends IMessageHandler<REQ, REPLY>> handlerClass,
                                                                                             Class<REQ> messageClass) {
        Side side = AbstractClientMessageHandler.class.isAssignableFrom(handlerClass) ? Side.CLIENT : Side.SERVER;
        ModPacketHandler.dispatcher.registerMessage(handlerClass, messageClass, packetId++, side);
    }

    public static final void sendTo(IMessage message, EntityPlayerMP player) {
        ModPacketHandler.dispatcher.sendTo(message, player);
    }

    public static final void sendToAllAround(IMessage message, NetworkRegistry.TargetPoint point) {
        ModPacketHandler.dispatcher.sendToAllAround(message, point);
    }

    public static final void sendToAllAround(IMessage message, int dimension, double x, double y, double z, double range) {
        ModPacketHandler.sendToAllAround(message, new NetworkRegistry.TargetPoint(dimension, x, y, z, range));
    }

    public static final void sendToAllAround(IMessage message, EntityPlayer player, double range) {
        ModPacketHandler.sendToAllAround(message, player.world.provider.getDimension(), player.posX, player.posY, player.posZ, range);
    }

    public static final void sendToDimension(IMessage message, int dimensionId) {
        ModPacketHandler.dispatcher.sendToDimension(message, dimensionId);
    }

    public static final void sendToServer(IMessage message) {
        ModPacketHandler.dispatcher.sendToServer(message);
    }
}
