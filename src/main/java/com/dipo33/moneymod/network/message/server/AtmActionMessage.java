package com.dipo33.moneymod.network.message.server;

import com.dipo33.moneymod.atm.AtmSession;
import com.dipo33.moneymod.container.AtmContainer;
import com.dipo33.moneymod.network.ModPacketHandler;
import com.dipo33.moneymod.network.message.client.AtmDisplayMessage;
import net.minecraft.entity.player.ServerPlayerEntity;
import net.minecraft.network.PacketBuffer;
import net.minecraftforge.fml.network.NetworkEvent;
import net.minecraftforge.fml.network.PacketDistributor;

import java.util.Objects;
import java.util.function.Supplier;

/**
 * Something the player did at the ATM they have open. The server answers with what the screen should show.
 */
public class AtmActionMessage {

    private final int windowId;
    private final Action action;
    private final String pin;
    private final int amount;

    private AtmActionMessage(int windowId, Action action, String pin, int amount) {
        this.windowId = windowId;
        this.action = action;
        this.pin = pin;
        this.amount = amount;
    }

    public static AtmActionMessage refresh(int windowId) {
        return new AtmActionMessage(windowId, Action.REFRESH, "", 0);
    }

    public static AtmActionMessage submitPin(int windowId, String pin) {
        return new AtmActionMessage(windowId, Action.SUBMIT_PIN, pin, 0);
    }

    public static AtmActionMessage deposit(int windowId) {
        return new AtmActionMessage(windowId, Action.DEPOSIT, "", 0);
    }

    public static AtmActionMessage withdraw(int windowId, int amount) {
        return new AtmActionMessage(windowId, Action.WITHDRAW, "", amount);
    }

    public static AtmActionMessage decode(PacketBuffer buffer) {
        return new AtmActionMessage(buffer.readInt(), buffer.readEnumValue(Action.class),
            buffer.readString(AtmSession.PIN_LENGTH), buffer.readInt());
    }

    public void encode(PacketBuffer buffer) {
        buffer.writeInt(windowId);
        buffer.writeEnumValue(action);
        buffer.writeString(pin, AtmSession.PIN_LENGTH);
        buffer.writeInt(amount);
    }

    public void handle(Supplier<NetworkEvent.Context> ctx) {
        ctx.get().enqueueWork(() -> {
            final ServerPlayerEntity sender = Objects.requireNonNull(ctx.get().getSender());
            if (!(sender.openContainer instanceof AtmContainer))
                return;

            final AtmContainer container = (AtmContainer) sender.openContainer;
            final AtmSession session = container.getSession();
            // The card may have left its slot since the container was last checked
            if (session == null || container.windowId != windowId || !container.canInteractWith(sender))
                return;

            perform(session);
            ModPacketHandler.INSTANCE.send(
                PacketDistributor.PLAYER.with(() -> sender),
                new AtmDisplayMessage(windowId, session.getDisplay())
            );
        });
        ctx.get().setPacketHandled(true);
    }

    private void perform(AtmSession session) {
        switch (action) {
            case SUBMIT_PIN:
                session.submitPin(pin);
                break;
            case DEPOSIT:
                session.deposit();
                break;
            case WITHDRAW:
                session.withdraw(amount);
                break;
            case REFRESH:
                break;
        }
    }

    private enum Action {
        REFRESH,
        SUBMIT_PIN,
        DEPOSIT,
        WITHDRAW
    }
}
