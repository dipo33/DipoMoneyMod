package com.dipo33.moneymod.network.message.server;

import cpw.mods.fml.common.network.simpleimpl.IMessage;
import cpw.mods.fml.common.network.simpleimpl.MessageContext;
import io.netty.buffer.ByteBuf;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTTagCompound;
import com.dipo33.moneymod.network.message.client.AtmMovingTextMessage;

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

            NBTTagCompound nbt = player.getHeldItem().getTagCompound();
            if (nbt == null)
                nbt = new NBTTagCompound();
            nbt.setString("OwnerUUID", player.getUniqueID().toString());
            nbt.setString("OwnerName", player.getDisplayName());
            player.getHeldItem().setTagCompound(nbt);

            return new AtmMovingTextMessage("msg.atm.create_pin", (short) 1);
        }
    }
}