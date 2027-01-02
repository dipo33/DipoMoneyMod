package com.dipo33.moneymod.atm;

import java.util.Locale;

/**
 * The texts the ATM's screen can show.
 */
public enum AtmMessage {
    CHOOSE_PIN,
    REPEAT_PIN,
    PIN_MISMATCH,
    LOGIN,
    LOGIN_ATTEMPTS_LEFT,
    WRONG_PIN,
    CARD_BLOCKED,
    BALANCE,
    NOT_ENOUGH_MONEY,
    BALANCE_FULL;

    public String getTranslationName() {
        return "atm_" + name().toLowerCase(Locale.ROOT);
    }

    public boolean showsAmount() {
        return this == BALANCE || this == NOT_ENOUGH_MONEY || this == BALANCE_FULL;
    }
}
