package com.dipo33.moneymod.network.message.server;

import cpw.mods.fml.common.network.ByteBufUtils;
import cpw.mods.fml.common.network.simpleimpl.IMessage;
import cpw.mods.fml.common.network.simpleimpl.MessageContext;
import io.netty.buffer.ByteBuf;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTTagCompound;
import com.dipo33.moneymod.network.message.client.AtmMovingTextMessage;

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

            NBTTagCompound nbt = player.getHeldItem().getTagCompound();
            if (nbt == null)
                nbt = new NBTTagCompound();
            nbt.setString("PIN", message.PIN);
            player.getHeldItem().setTagCompound(nbt);

            return new AtmMovingTextMessage("msg.atm.signed_login", (short) 2);
        }
    }
}