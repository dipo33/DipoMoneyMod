package com.dipo33.moneymod.network.message.server;

import com.dipo33.moneymod.item.CreditCardData;
import com.dipo33.moneymod.network.message.client.AtmMovingTextMessage;
import com.dipo33.moneymod.world.AccountWorldSavedData;
import cpw.mods.fml.common.network.ByteBufUtils;
import cpw.mods.fml.common.network.simpleimpl.IMessage;
import cpw.mods.fml.common.network.simpleimpl.MessageContext;
import io.netty.buffer.ByteBuf;
import net.minecraft.entity.player.EntityPlayer;

public class AtmCreatePinMessage implements IMessage {

    private String PIN;

    public AtmCreatePinMessage(String PIN) {
        this.PIN = PIN;
    }

    public AtmCreatePinMessage() {
    }

    @Override
    public void fromBytes(ByteBuf buffer) {
        this.PIN = ByteBufUtils.readUTF8String(buffer);
    }

    @Override
    public void toBytes(ByteBuf buffer) {
        ByteBufUtils.writeUTF8String(buffer, this.PIN);
    }

    public static class Handler extends AbstractServerMessageHandler<AtmCreatePinMessage> {

        @Override
        public IMessage handleServerMessage(EntityPlayer player, AtmCreatePinMessage message, MessageContext ctx) {
            CreditCardData card = CreditCardData.get(player.getHeldItem());
            AccountWorldSavedData data = AccountWorldSavedData.get(player.worldObj);
            if (!card.hasOwner() || data.getCardPIN(card.getCardNumber()) != null)
                return null;

            data.setCardPIN(card.getCardNumber(), message.PIN);

            return new AtmMovingTextMessage("msg.atm.signed_login", (short) 2);
        }
    }
}
