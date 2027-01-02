package com.dipo33.moneymod.network.message.client;

import com.dipo33.moneymod.atm.AtmDisplay;
import com.dipo33.moneymod.atm.AtmMessage;
import com.dipo33.moneymod.atm.AtmState;
import com.dipo33.moneymod.client.gui.AtmScreen;
import com.dipo33.moneymod.network.PacketUtils;
import net.minecraft.network.PacketBuffer;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.fml.LogicalSide;
import net.minecraftforge.fml.network.NetworkEvent;

import java.util.function.Supplier;

public class AtmDisplayMessage {

    private static final int MAX_ARGUMENT_LENGTH = 64;

    private final int windowId;
    private final AtmDisplay display;

    public AtmDisplayMessage(int windowId, AtmDisplay display) {
        this.windowId = windowId;
        this.display = display;
    }

    public static AtmDisplayMessage decode(PacketBuffer buffer) {
        return new AtmDisplayMessage(buffer.readInt(),
            new AtmDisplay(buffer.readEnumValue(AtmState.class), buffer.readEnumValue(AtmMessage.class),
                PacketUtils.readStrings(buffer, MAX_ARGUMENT_LENGTH)));
    }

    public void encode(PacketBuffer buffer) {
        buffer.writeInt(windowId);
        buffer.writeEnumValue(display.state);
        buffer.writeEnumValue(display.message);
        PacketUtils.writeStrings(buffer, display.arguments, MAX_ARGUMENT_LENGTH);
    }

    public void handle(Supplier<NetworkEvent.Context> ctx) {
        // Direction isn't restricted at registration in this version, a client could send this too
        if (ctx.get().getDirection().getReceptionSide() == LogicalSide.CLIENT)
            ctx.get().enqueueWork(() -> DistExecutor.runWhenOn(Dist.CLIENT, () -> () -> AtmScreen.receive(windowId, display)));
        ctx.get().setPacketHandled(true);
    }
}
