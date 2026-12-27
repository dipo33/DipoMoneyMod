package com.dipo33.moneymod.network.message.server;

import io.netty.buffer.ByteBuf;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import com.dipo33.moneymod.network.message.client.AtmMovingTextMessage;
import com.dipo33.moneymod.tileentity.AtmTileEntity;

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
        public IMessage handleServerMessage(EntityPlayer player, AtmCreatePinMessage message, MessageContext ctx) {
            AtmTileEntity atm = (AtmTileEntity) player.world.getTileEntity(new BlockPos(message.x, message.y, message.z));
            NBTTagCompound nbt = player.getHeldItem(atm.getHand()).getTagCompound();

            if (nbt == null)
                nbt = new NBTTagCompound();
            nbt.setString("PIN", message.PIN);
            player.getHeldItem(atm.getHand()).setTagCompound(nbt);

            return new AtmMovingTextMessage("msg.atm.signed_login", (short) 2);
        }
    }
}