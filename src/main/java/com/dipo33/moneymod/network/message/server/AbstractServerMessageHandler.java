package com.dipo33.moneymod.network.message.server;

import com.dipo33.moneymod.MoneyMod;
import com.dipo33.moneymod.network.MainThreadTasks;
import com.dipo33.moneymod.network.ModPacketHandler;
import cpw.mods.fml.common.network.simpleimpl.IMessage;
import cpw.mods.fml.common.network.simpleimpl.IMessageHandler;
import cpw.mods.fml.common.network.simpleimpl.MessageContext;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;

public abstract class AbstractServerMessageHandler<T extends IMessage> implements IMessageHandler<T, IMessage> {

    /**
     * Runs on the server's main thread.
     *
     * @return the reply to the other side, or null for none
     */
    protected abstract IMessage handle(EntityPlayer player, T message, MessageContext ctx);

    @Override
    public final IMessage onMessage(T message, MessageContext ctx) {
        MainThreadTasks.add(ctx.side, () -> {
            final EntityPlayer player = MoneyMod.proxy.getPlayerEntity(ctx);
            final IMessage reply = handle(player, message, ctx);
            if (reply != null)
                ModPacketHandler.sendTo(reply, (EntityPlayerMP) player);
        });
        return null;
    }
}
