package com.dipo33.moneymod.network.message.server;

import com.dipo33.moneymod.capability.ICreditCardInfo;
import com.dipo33.moneymod.capability.provider.CreditCardProvider;
import com.dipo33.moneymod.network.message.client.AtmMovingTextMessage;
import com.dipo33.moneymod.tileentity.AtmTileEntity;
import com.dipo33.moneymod.world.AccountWorldSavedData;
import io.netty.buffer.ByteBuf;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;

import javax.annotation.Nullable;

public class AtmCreatePinMessage implements IMessage {

    private int x, y, z;
    private String PIN;

    public AtmCreatePinMessage(int x, int y, int z, String PIN) {
        this.x = x;
        this.y = y;
        this.z = z;
        this.PIN = PIN;
    }

    public AtmCreatePinMessage() {
    }

    @Override
    public void fromBytes(ByteBuf buffer) {
        this.x = buffer.readInt();
        this.y = buffer.readInt();
        this.z = buffer.readInt();
        this.PIN = ByteBufUtils.readUTF8String(buffer);
    }

    @Override
    public void toBytes(ByteBuf buffer) {
        buffer.writeInt(this.x);
        buffer.writeInt(this.y);
        buffer.writeInt(this.z);
        ByteBufUtils.writeUTF8String(buffer, this.PIN);
    }

    public static class Handler extends AbstractServerMessageHandler<AtmCreatePinMessage> {

        @Override
        @Nullable
        protected IMessage handle(EntityPlayer player, AtmCreatePinMessage message, MessageContext ctx) {
            AtmTileEntity atm = (AtmTileEntity) player.world.getTileEntity(new BlockPos(message.x, message.y, message.z));
            ICreditCardInfo card = CreditCardProvider.get(player.getHeldItem(atm.getHand()));
            AccountWorldSavedData data = AccountWorldSavedData.get(player.world);
            if (!card.hasOwner() || data.getCardPIN(card.getCardNumber()) != null)
                return null;

            data.setCardPIN(card.getCardNumber(), message.PIN);

            return new AtmMovingTextMessage("msg.atm.signed_login", (short) 2);
        }
    }
}
