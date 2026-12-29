package com.dipo33.moneymod.network.message.client;

import com.dipo33.moneymod.network.message.ByteBufferUtils;
import com.dipo33.moneymod.tileentity.AtmTileEntity;
import com.dipo33.moneymod.util.Location;
import cpw.mods.fml.common.network.simpleimpl.IMessage;
import cpw.mods.fml.common.network.simpleimpl.MessageContext;
import io.netty.buffer.ByteBuf;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.player.EntityPlayer;

public class AtmOpenCloseMessage implements IMessage {

    private boolean isAtmOpenable;
    private Location loc;

    public AtmOpenCloseMessage() {
    }

    public AtmOpenCloseMessage(boolean isAtmOpened, int x, int y, int z) {
        this.isAtmOpenable = isAtmOpened;
        this.loc = new Location(null, x, y, z);
    }

    @Override
    public void fromBytes(ByteBuf buffer) {
        isAtmOpenable = ByteBufferUtils.readBooleanFromBuffer(buffer);
        loc = ByteBufferUtils.readLocationFromBuffer(buffer);
    }

    @Override
    public void toBytes(ByteBuf buffer) {
        ByteBufferUtils.writeBooleanToBuffer(buffer, isAtmOpenable);
        ByteBufferUtils.writeLocationToBuffer(buffer, loc);
    }

    public static class Handler extends AbstractClientMessageHandler<AtmOpenCloseMessage> {

        @Override
        public IMessage handleClientMessage(EntityPlayer player, AtmOpenCloseMessage message, MessageContext ctx) {
            AtmTileEntity atm = (AtmTileEntity) Minecraft.getMinecraft().theWorld.getTileEntity(message.loc.getX(),
                message.loc.getY(), message.loc.getZ());
            atm.openable = message.isAtmOpenable;

            return null;
        }
    }
}
