package com.dipo33.moneymod.network.message.server;

import com.dipo33.moneymod.capability.ICreditCardInfo;
import com.dipo33.moneymod.capability.provider.CreditCardProvider;
import com.dipo33.moneymod.network.ModPacketHandler;
import com.dipo33.moneymod.network.message.client.AtmCardSignedMessage;
import com.dipo33.moneymod.world.AccountWorldSavedData;
import net.minecraft.entity.player.ServerPlayerEntity;
import net.minecraft.network.PacketBuffer;
import net.minecraft.util.Hand;
import net.minecraftforge.fml.network.NetworkEvent;
import net.minecraftforge.fml.network.PacketDistributor;

import java.util.Objects;
import java.util.function.Supplier;

public class AtmInitSessionMessage {

    private final Hand hand;

    public AtmInitSessionMessage(Hand hand) {
        this.hand = hand;
    }

    public static AtmInitSessionMessage decode(PacketBuffer buffer) {
        return new AtmInitSessionMessage(buffer.readEnumValue(Hand.class));
    }

    public void encode(PacketBuffer buffer) {
        buffer.writeEnumValue(hand);
    }

    public void handle(Supplier<NetworkEvent.Context> ctx) {
        ctx.get().enqueueWork(() -> {
            final ServerPlayerEntity sender = Objects.requireNonNull(ctx.get().getSender());
            final ICreditCardInfo cap = sender.getHeldItem(this.hand).getCapability(CreditCardProvider.CREDIT_CARD_CAPABILITY).orElseThrow(
                () -> new NullPointerException("Null CreditCard capability")
            );
            // The migration dropped this card's PIN, so treat the card as unsigned.
            if (cap.hasOwner() && AccountWorldSavedData.get(sender.getServerWorld()).getCardPIN(cap.getCardNumber()) == null) {
                cap.setHasOwner(false);
            }

            final String name = cap.hasOwner() ? AccountWorldSavedData.get(sender.getServerWorld()).getPlayerName(cap.getOwner()) : "";

            ModPacketHandler.INSTANCE.send(
                PacketDistributor.PLAYER.with(() -> sender),
                new AtmCardSignedMessage(cap.hasOwner(), name)
            );
        });
        ctx.get().setPacketHandled(true);
    }
}
