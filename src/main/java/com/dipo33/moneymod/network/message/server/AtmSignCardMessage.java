package com.dipo33.moneymod.network.message.server;

import com.dipo33.moneymod.item.CreditCardData;
import com.dipo33.moneymod.network.message.client.AtmMovingTextMessage;
import cpw.mods.fml.common.network.simpleimpl.IMessage;
import cpw.mods.fml.common.network.simpleimpl.MessageContext;
import io.netty.buffer.ByteBuf;
import net.minecraft.entity.player.EntityPlayer;

public class AtmSignCardMessage implements IMessage {

    public AtmSignCardMessage() {
    }

    @Override
    public void fromBytes(ByteBuf buffer) {
    }

    @Override
    public void toBytes(ByteBuf buffer) {
    }

    public static class Handler extends AbstractServerMessageHandler<AtmSignCardMessage> {

        @Override
        public IMessage handleServerMessage(EntityPlayer player, AtmSignCardMessage message, MessageContext ctx) {
            CreditCardData card = CreditCardData.get(player.getHeldItem());
            if (card.hasOwner())
                return null;

            card.init(player.getUniqueID(), player.worldObj);

            return new AtmMovingTextMessage("msg.atm.create_pin", (short) 1);
        }
    }
}
