package com.dipo33.moneymod.atm;

/**
 * What the ATM's screen shows: the state it is in, the message and the values filled into the message.
 */
public class AtmDisplay {

    public final AtmState state;
    public final AtmMessage message;
    public final String[] arguments;

    public AtmDisplay(AtmState state, AtmMessage message, String... arguments) {
        this.state = state;
        this.message = message;
        this.arguments = arguments;
    }
}
