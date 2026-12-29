package com.dipo33.moneymod.network.message.server;

import com.dipo33.moneymod.capability.ICreditCardInfo;
import com.dipo33.moneymod.capability.provider.CreditCardProvider;
import com.dipo33.moneymod.network.message.client.AtmMovingTextMessage;
import com.dipo33.moneymod.tileentity.AtmTileEntity;
import com.dipo33.moneymod.world.AccountWorldSavedData;
import io.netty.buffer.ByteBuf;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;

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
        protected IMessage handle(EntityPlayer player, AtmDepositMessage message, MessageContext ctx) {
            AtmTileEntity atm = (AtmTileEntity) player.world.getTileEntity(new BlockPos(message.x, message.y, message.z));
            ICreditCardInfo card = CreditCardProvider.get(player.getHeldItem(atm.getHand()));
            AccountWorldSavedData data = AccountWorldSavedData.get(player.world);

            data.deposit(card.getOwner(), atm.depositMoney(player));

            return new AtmMovingTextMessage("msg.atm.welcome", (short) 3, data.getBalance(card.getOwner()));
        }
    }
}
