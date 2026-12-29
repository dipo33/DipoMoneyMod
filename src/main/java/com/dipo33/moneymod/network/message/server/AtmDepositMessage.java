package com.dipo33.moneymod.network.message.server;

import com.dipo33.moneymod.item.CreditCardData;
import com.dipo33.moneymod.network.message.client.AtmMovingTextMessage;
import com.dipo33.moneymod.tileentity.AtmTileEntity;
import com.dipo33.moneymod.world.AccountWorldSavedData;
import cpw.mods.fml.common.network.simpleimpl.IMessage;
import cpw.mods.fml.common.network.simpleimpl.MessageContext;
import io.netty.buffer.ByteBuf;
import net.minecraft.entity.player.EntityPlayer;

public class AtmDepositMessage implements IMessage {

    private int x, y, z;

    public AtmDepositMessage(int x, int y, int z) {
        this.x = x;
        this.y = y;
        this.z = z;
    }

    public AtmDepositMessage() {
    }

    @Override
    public void fromBytes(ByteBuf buffer) {
        this.x = buffer.readInt();
        this.y = buffer.readInt();
        this.z = buffer.readInt();
    }

    @Override
    public void toBytes(ByteBuf buffer) {
        buffer.writeInt(this.x);
        buffer.writeInt(this.y);
        buffer.writeInt(this.z);
    }

    public static class Handler extends AbstractServerMessageHandler<AtmDepositMessage> {

        @Override
        public IMessage handleServerMessage(EntityPlayer player, AtmDepositMessage message, MessageContext ctx) {
            CreditCardData card = CreditCardData.get(player.getHeldItem());
            AccountWorldSavedData data = AccountWorldSavedData.get(player.worldObj);
            AtmTileEntity atm = (AtmTileEntity) player.worldObj.getTileEntity(message.x, message.y, message.z);

            data.deposit(card.getOwner(), atm.depositMoney(player));

            return new AtmMovingTextMessage("msg.atm.welcome", (short) 3, data.getBalance(card.getOwner()));
        }
    }
}
