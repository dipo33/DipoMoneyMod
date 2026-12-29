package com.dipo33.moneymod.network.message.server;

import com.dipo33.moneymod.item.CreditCardData;
import com.dipo33.moneymod.network.message.client.AtmMovingTextMessage;
import com.dipo33.moneymod.tileentity.AtmTileEntity;
import com.dipo33.moneymod.world.AccountWorldSavedData;
import cpw.mods.fml.common.network.ByteBufUtils;
import cpw.mods.fml.common.network.simpleimpl.IMessage;
import cpw.mods.fml.common.network.simpleimpl.MessageContext;
import io.netty.buffer.ByteBuf;
import net.minecraft.entity.player.EntityPlayer;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class AtmLoginMessage implements IMessage {

    private static final Logger LOGGER = LogManager.getLogger();

    private String PIN;
    private int x, y, z;

    public AtmLoginMessage(String PIN, int x, int y, int z) {
        this.PIN = PIN;
        this.x = x;
        this.y = y;
        this.z = z;
    }

    public AtmLoginMessage() {
    }

    @Override
    public void fromBytes(ByteBuf buffer) {
        this.PIN = ByteBufUtils.readUTF8String(buffer);
        this.x = buffer.readInt();
        this.y = buffer.readInt();
        this.z = buffer.readInt();
    }

    @Override
    public void toBytes(ByteBuf buffer) {
        ByteBufUtils.writeUTF8String(buffer, this.PIN);
        buffer.writeInt(this.x);
        buffer.writeInt(this.y);
        buffer.writeInt(this.z);
    }

    public static class Handler extends AbstractServerMessageHandler<AtmLoginMessage> {

        @Override
        public IMessage handleServerMessage(EntityPlayer player, AtmLoginMessage message, MessageContext ctx) {
            CreditCardData card = CreditCardData.get(player.getHeldItem());
            AccountWorldSavedData data = AccountWorldSavedData.get(player.worldObj);

            if (message.PIN.equals(data.getCardPIN(card.getCardNumber())))
                return new AtmMovingTextMessage("msg.atm.welcome", (short) 3, data.getBalance(card.getOwner()));
            else {
                AtmTileEntity atm = (AtmTileEntity) player.worldObj.getTileEntity(message.x, message.y, message.z);
                atm.attempts--;

                if (atm.attempts < 1) {
                    LOGGER.info("{} lost card {} to an ATM after too many wrong PINs", player.getGameProfile().getName(), card.getCardNumber());
                    player.inventory.setInventorySlotContents(player.inventory.currentItem, null);
                    return new AtmMovingTextMessage("msg.atm.card_eaten", (short) 4);
                } else
                    return new AtmMovingTextMessage("msg.atm.bad_login", (short) 2, atm.attempts);
            }
        }
    }
}
