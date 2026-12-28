package com.dipo33.moneymod.network.message.client;

import com.dipo33.moneymod.MoneyMod;
import com.dipo33.moneymod.network.ModPacketHandler;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;

import javax.annotation.Nullable;

public abstract class AbstractClientMessageHandler<T extends IMessage> implements IMessageHandler<T, IMessage> {

    /**
     * Runs on the client's main thread.
     *
     * @return the reply to the server, or null for none
     */
    @Nullable
    protected abstract IMessage handle(EntityPlayer player, T message, MessageContext ctx);

    @Override
    @Nullable
    public final IMessage onMessage(T message, MessageContext ctx) {
        // Messages arrive on the network thread, but the game may only be changed on the main thread.
        FMLCommonHandler.instance().getWorldThread(ctx.netHandler).addScheduledTask(() -> {
            final IMessage reply = handle(MoneyMod.proxy.getPlayerEntity(ctx), message, ctx);
            if (reply != null)
                ModPacketHandler.sendToServer(reply);
        });
        return null;
    }
}
