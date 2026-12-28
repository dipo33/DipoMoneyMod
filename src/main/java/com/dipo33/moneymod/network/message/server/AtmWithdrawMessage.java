package com.dipo33.moneymod.network.message.server;

import com.dipo33.moneymod.item.CreditCardData;
import com.dipo33.moneymod.network.message.client.AtmMovingTextMessage;
import com.dipo33.moneymod.tileentity.AtmTileEntity;
import com.dipo33.moneymod.util.MoneyUtils;
import com.dipo33.moneymod.world.AccountWorldSavedData;
import cpw.mods.fml.common.network.simpleimpl.IMessage;
import cpw.mods.fml.common.network.simpleimpl.MessageContext;
import io.netty.buffer.ByteBuf;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;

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
        public IMessage handleServerMessage(EntityPlayer player, AtmWithdrawMessage message, MessageContext ctx) {
            CreditCardData card = CreditCardData.get(player.getHeldItem());
            AccountWorldSavedData data = AccountWorldSavedData.get(player.worldObj);

            if (data.getBalance(card.getOwner()) >= message.value) {
                AtmTileEntity atm = (AtmTileEntity) player.worldObj.getTileEntity(message.x, message.y, message.z);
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
