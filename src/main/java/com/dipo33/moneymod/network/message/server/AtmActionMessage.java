package com.dipo33.moneymod.network.message.server;

import com.dipo33.moneymod.atm.AtmSession;
import com.dipo33.moneymod.container.AtmContainer;
import com.dipo33.moneymod.network.message.client.AtmDisplayMessage;
import io.netty.buffer.ByteBuf;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.network.PacketBuffer;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;

import javax.annotation.Nullable;

/**
 * Something the player did at the ATM they have open. The server answers with what the screen should show.
 */
public class AtmActionMessage implements IMessage {

    private int windowId;
    private Action action;
    private String pin;
    private int amount;

    public AtmActionMessage() {
    }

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

    @Override
    public void fromBytes(ByteBuf buffer) {
        final PacketBuffer packet = new PacketBuffer(buffer);
        windowId = packet.readInt();
        action = packet.readEnumValue(Action.class);
        pin = packet.readString(AtmSession.PIN_LENGTH);
        amount = packet.readInt();
    }

    @Override
    public void toBytes(ByteBuf buffer) {
        final PacketBuffer packet = new PacketBuffer(buffer);
        packet.writeInt(windowId);
        packet.writeEnumValue(action);
        packet.writeString(pin);
        packet.writeInt(amount);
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

    public static class Handler extends AbstractServerMessageHandler<AtmActionMessage> {

        @Override
        @Nullable
        protected IMessage handle(EntityPlayer player, AtmActionMessage message, MessageContext ctx) {
            if (!(player.openContainer instanceof AtmContainer))
                return null;

            final AtmContainer container = (AtmContainer) player.openContainer;
            final AtmSession session = container.getSession();
            // The card may have left its slot since the container was last checked
            if (session == null || container.windowId != message.windowId || !container.canInteractWith(player))
                return null;

            message.perform(session);
            return new AtmDisplayMessage(message.windowId, session.getDisplay());
        }
    }

    private enum Action {
        REFRESH,
        SUBMIT_PIN,
        DEPOSIT,
        WITHDRAW
    }
}
