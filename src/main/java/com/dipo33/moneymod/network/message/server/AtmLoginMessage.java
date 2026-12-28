package com.dipo33.moneymod.network.message.server;

import com.dipo33.moneymod.capability.ICreditCardInfo;
import com.dipo33.moneymod.capability.provider.CreditCardProvider;
import com.dipo33.moneymod.network.ModPacketHandler;
import com.dipo33.moneymod.network.message.client.AtmBalanceMessage;
import com.dipo33.moneymod.network.message.client.AtmCardBlockedMessage;
import com.dipo33.moneymod.network.message.client.AtmErrorMessage;
import com.dipo33.moneymod.network.message.client.AtmWrongPasswordMessage;
import com.dipo33.moneymod.world.AccountWorldSavedData;
import net.minecraft.entity.player.ServerPlayerEntity;
import net.minecraft.network.PacketBuffer;
import net.minecraft.util.Hand;
import net.minecraftforge.fml.network.NetworkEvent;
import net.minecraftforge.fml.network.PacketDistributor;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.Objects;
import java.util.function.Supplier;

public class AtmLoginMessage {

    private static final Logger LOGGER = LogManager.getLogger();

    private final Hand hand;
    private final String pinCode;

    public AtmLoginMessage(Hand hand, String pinCode) {
        this.hand = hand;
        this.pinCode = pinCode;
    }

    public void encode(PacketBuffer buffer) {
        buffer.writeEnumValue(hand);
        buffer.writeString(pinCode, 4);
    }

    public static AtmLoginMessage decode(PacketBuffer buffer) {
        return new AtmLoginMessage(buffer.readEnumValue(Hand.class), buffer.readString(4));
    }

    public void handle(Supplier<NetworkEvent.Context> ctx) {
        ctx.get().enqueueWork(() -> {
            final ServerPlayerEntity sender = Objects.requireNonNull(ctx.get().getSender());
            final ICreditCardInfo cap = sender.getHeldItem(this.hand).getCapability(CreditCardProvider.CREDIT_CARD_CAPABILITY).orElseThrow(
                () -> new NullPointerException("Null CreditCard capability")
            );

            if (!cap.hasOwner()) {
                ModPacketHandler.INSTANCE.send(
                    PacketDistributor.PLAYER.with(() -> sender), new AtmErrorMessage()
                );
                return;
            }

            AccountWorldSavedData accountData = AccountWorldSavedData.get(sender.getServerWorld());
            String realPin = accountData.getCardPIN(cap.getCardNumber());
            if (pinCode.equals(realPin)) {
                cap.resetAttempts();
                ModPacketHandler.INSTANCE.send(
                    PacketDistributor.PLAYER.with(() -> sender),
                    new AtmBalanceMessage(accountData.getBalance(cap.getOwner()))
                );
            } else {
                cap.decreaseAttempts();
                if (cap.hasAnyAttemptsLeft()) {
                    ModPacketHandler.INSTANCE.send(
                        PacketDistributor.PLAYER.with(() -> sender),
                        new AtmWrongPasswordMessage(cap.getAttemptsLeft())
                    );
                } else {
                    LOGGER.info("{} lost card {} to an ATM after too many wrong PINs", sender.getGameProfile().getName(), cap.getCardNumber());
                    sender.getHeldItem(hand).shrink(1);
                    ModPacketHandler.INSTANCE.send(
                        PacketDistributor.PLAYER.with(() -> sender),
                        new AtmCardBlockedMessage()
                    );
                }
            }
        });
        ctx.get().setPacketHandled(true);
    }
}
