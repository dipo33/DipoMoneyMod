package com.dipo33.moneymod.network.message.server;

import com.dipo33.moneymod.network.ModPacketHandler;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;

import javax.annotation.Nullable;

public abstract class AbstractServerMessageHandler<T extends IMessage> implements IMessageHandler<T, IMessage> {

    /**
     * Runs on the server thread.
     *
     * @return the reply to the player, or null for none
     */
    @Nullable
    protected abstract IMessage handle(EntityPlayer player, T message, MessageContext ctx);

    @Override
    @Nullable
    public final IMessage onMessage(T message, MessageContext ctx) {
        // Messages arrive on the network thread, but the world may only be changed on the server thread.
        FMLCommonHandler.instance().getWorldThread(ctx.netHandler).addScheduledTask(() -> {
            final EntityPlayerMP player = ctx.getServerHandler().player;
            final IMessage reply = handle(player, message, ctx);
            if (reply != null)
                ModPacketHandler.sendTo(reply, player);
        });
        return null;
    }
}
