package com.dipo33.moneymod.network.message.server;

import net.minecraft.entity.player.ServerPlayerEntity;
import net.minecraft.network.PacketBuffer;
import net.minecraft.util.Hand;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.fml.network.NetworkEvent;
import net.minecraftforge.fml.network.PacketDistributor;
import com.dipo33.moneymod.capability.ICreditCardInfo;
import com.dipo33.moneymod.capability.provider.CreditCardProvider;
import com.dipo33.moneymod.network.ModPacketHandler;
import com.dipo33.moneymod.network.message.client.AtmBalanceMessage;
import com.dipo33.moneymod.network.message.client.AtmErrorMessage;
import com.dipo33.moneymod.tileentity.AtmTileEntity;
import com.dipo33.moneymod.world.AccountWorldSavedData;

import java.util.Objects;
import java.util.function.Supplier;

public class AtmWithdrawMessage {

    private final Hand hand;
    private final BlockPos blockPos;
    private final int value;

    public AtmWithdrawMessage(Hand hand, BlockPos blockPos, int value) {
        this.hand = hand;
        this.blockPos = blockPos;
        this.value = value;
    }

    public void encode(PacketBuffer buffer) {
        buffer.writeEnumValue(hand);
        buffer.writeBlockPos(blockPos);
        buffer.writeInt(value);
    }

    public static AtmWithdrawMessage decode(PacketBuffer buffer) {
        return new AtmWithdrawMessage(buffer.readEnumValue(Hand.class), buffer.readBlockPos(), buffer.readInt());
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

            final AccountWorldSavedData accountData = AccountWorldSavedData.get(sender.getServerWorld());
            final AtmTileEntity atmTileEntity = (AtmTileEntity) sender.getServerWorld().getTileEntity(this.blockPos);
            if (atmTileEntity != null) {
                accountData.deposit(cap.getOwner(), atmTileEntity.withdraw(accountData.withdraw(cap.getOwner(), this.value)));
                ModPacketHandler.INSTANCE.send(
                        PacketDistributor.PLAYER.with(() -> sender),
                        new AtmBalanceMessage(accountData.getBalance(cap.getOwner()))
                );
            }
        });
        ctx.get().setPacketHandled(true);
    }
}
