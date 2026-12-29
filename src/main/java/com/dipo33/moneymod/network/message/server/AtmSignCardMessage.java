package com.dipo33.moneymod.network.message.server;

import com.dipo33.moneymod.capability.ICreditCardInfo;
import com.dipo33.moneymod.capability.provider.CreditCardProvider;
import com.dipo33.moneymod.network.message.client.AtmMovingTextMessage;
import com.dipo33.moneymod.tileentity.AtmTileEntity;
import io.netty.buffer.ByteBuf;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;

import javax.annotation.Nullable;

public class AtmSignCardMessage implements IMessage {

    private int x, y, z;

    public AtmSignCardMessage(int x, int y, int z) {
        this.x = x;
        this.y = y;
        this.z = z;
    }

    public AtmSignCardMessage() {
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

    public static class Handler extends AbstractServerMessageHandler<AtmSignCardMessage> {

        @Override
        @Nullable
        protected IMessage handle(EntityPlayer player, AtmSignCardMessage message, MessageContext ctx) {
            AtmTileEntity atm = (AtmTileEntity) player.world.getTileEntity(new BlockPos(message.x, message.y, message.z));
            ICreditCardInfo card = CreditCardProvider.get(player.getHeldItem(atm.getHand()));
            if (card.hasOwner())
                return null;

            card.init(player.getUniqueID(), player.world);

            return new AtmMovingTextMessage("msg.atm.create_pin", (short) 1);
        }
    }
}
