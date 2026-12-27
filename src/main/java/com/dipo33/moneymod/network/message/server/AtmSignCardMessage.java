package com.dipo33.moneymod.network.message.server;

import net.minecraft.entity.player.ServerPlayerEntity;
import net.minecraft.network.PacketBuffer;
import net.minecraft.util.Hand;
import net.minecraftforge.fml.network.NetworkEvent;
import net.minecraftforge.fml.network.PacketDistributor;
import com.dipo33.moneymod.capability.ICreditCardInfo;
import com.dipo33.moneymod.capability.provider.CreditCardProvider;
import com.dipo33.moneymod.network.ModPacketHandler;
import com.dipo33.moneymod.network.message.client.AtmCardSignedMessage;
import com.dipo33.moneymod.network.message.client.AtmErrorMessage;
import com.dipo33.moneymod.world.AccountWorldSavedData;

import java.util.Objects;
import java.util.function.Supplier;

public class AtmSignCardMessage {

    private final Hand hand;
    private final String pinCode;

    public AtmSignCardMessage(Hand hand, String pinCode) {
        this.hand = hand;
        this.pinCode = pinCode;
    }

    public void encode(PacketBuffer buffer) {
        buffer.writeEnumValue(hand);
        buffer.writeString(pinCode, 4);
    }

    public static AtmSignCardMessage decode(PacketBuffer buffer) {
        return new AtmSignCardMessage(buffer.readEnumValue(Hand.class), buffer.readString(4));
    }

    public void handle(Supplier<NetworkEvent.Context> ctx) {
        ctx.get().enqueueWork(() -> {
            final ServerPlayerEntity sender = Objects.requireNonNull(ctx.get().getSender());
            final ICreditCardInfo cap = sender.getHeldItem(this.hand).getCapability(CreditCardProvider.CREDIT_CARD_CAPABILITY).orElseThrow(
                    () -> new NullPointerException("Null CreditCard capability")
            );

            if (cap.hasOwner()) {
                ModPacketHandler.INSTANCE.send(
                        PacketDistributor.PLAYER.with(() -> sender), new AtmErrorMessage()
                );
                return;
            }

            cap.init(sender.getGameProfile().getId(), Objects.requireNonNull(ctx.get().getSender()).getServerWorld());
            AccountWorldSavedData.get(sender.getServerWorld()).setCardPIN(cap.getCardNumber(), this.pinCode);
            ModPacketHandler.INSTANCE.send(
                    PacketDistributor.PLAYER.with(() -> ctx.get().getSender()),
                    new AtmCardSignedMessage(true, Objects.requireNonNull(ctx.get().getSender()).getGameProfile().getName())
            );
        });
        ctx.get().setPacketHandled(true);
    }
}
