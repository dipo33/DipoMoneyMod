package com.dipo33.moneymod.network.message.server;

import io.netty.buffer.ByteBuf;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import com.dipo33.moneymod.tileentity.AtmTileEntity;

public class AtmInitMessage implements IMessage {

    private int x, y, z;

    public AtmInitMessage(int x, int y, int z) {
        this.x = x;
        this.y = y;
        this.z = z;
    }

    public AtmInitMessage() {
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

    public static class Handler extends AbstractServerMessageHandler<AtmInitMessage> {
        @Override
        public IMessage handleServerMessage(EntityPlayer player, AtmInitMessage message, MessageContext ctx) {
            AtmTileEntity atm = (AtmTileEntity) player.world.getTileEntity(new BlockPos(message.x, message.y, message.z));

            return atm.init();
        }
    }
}