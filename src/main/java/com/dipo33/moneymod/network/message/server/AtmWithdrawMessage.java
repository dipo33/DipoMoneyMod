package com.dipo33.moneymod.network.message.server;

import com.dipo33.moneymod.capability.ICreditCardInfo;
import com.dipo33.moneymod.capability.provider.CreditCardProvider;
import com.dipo33.moneymod.network.message.client.AtmMovingTextMessage;
import com.dipo33.moneymod.tileentity.AtmTileEntity;
import com.dipo33.moneymod.util.MoneyUtils;
import com.dipo33.moneymod.world.AccountWorldSavedData;
import io.netty.buffer.ByteBuf;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;

import java.util.ArrayList;

public class AtmWithdrawMessage implements IMessage {

    private int value;
    private int x, y, z;

    public AtmWithdrawMessage(int value, int x, int y, int z) {
        this.value = value;
        this.x = x;
        this.y = y;
        this.z = z;
    }

    public AtmWithdrawMessage() {
    }

    @Override
    public void fromBytes(ByteBuf buffer) {
        this.value = buffer.readInt();
        this.x = buffer.readInt();
        this.y = buffer.readInt();
        this.z = buffer.readInt();
    }

    @Override
    public void toBytes(ByteBuf buffer) {
        buffer.writeInt(this.value);
        buffer.writeInt(this.x);
        buffer.writeInt(this.y);
        buffer.writeInt(this.z);
    }

    public static class Handler extends AbstractServerMessageHandler<AtmWithdrawMessage> {
        @Override
        protected IMessage handle(EntityPlayer player, AtmWithdrawMessage message, MessageContext ctx) {
            AtmTileEntity atm = (AtmTileEntity) player.world.getTileEntity(new BlockPos(message.x, message.y, message.z));
            ICreditCardInfo card = CreditCardProvider.get(player.getHeldItem(atm.getHand()));
            AccountWorldSavedData data = AccountWorldSavedData.get(player.world);

            if (data.getBalance(card.getOwner()) >= message.value) {
                ArrayList<ItemStack> items = MoneyUtils.getItemStacksByValue(message.value);

                for (ItemStack stack : items) {
                    atm.withdrawMoney(stack, player, message.x, message.y, message.z);
                }

                data.withdraw(card.getOwner(), message.value);
                return new AtmMovingTextMessage("msg.atm.welcome", (short) 3, data.getBalance(card.getOwner()));
            } else {
                System.out.println("NOT ENOUGH MONEY");
            }
            return null;
        }
    }
}
