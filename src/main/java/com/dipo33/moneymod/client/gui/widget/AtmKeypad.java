package com.dipo33.moneymod.client.gui.widget;

import com.dipo33.moneymod.atm.AtmSession;

import java.math.BigDecimal;
import java.util.Collections;

/**
 * What the player has typed on the ATM's keys, either a PIN or an amount.
 */
public class AtmKeypad {

    private static final String EURO = "€";
    private static final String MASKED_DIGIT = "*";
    private static final String MASKED_DIGIT_GAP = "  ";
    private static final int MAX_AMOUNT_LENGTH = 7;
    private static final int DECIMALS = 2;

    private final StringBuilder input = new StringBuilder();

    public void pressPinDigit(int digit) {
        if (input.length() < AtmSession.PIN_LENGTH)
            input.append(digit);
    }

    public void pressAmountDigit(int digit) {
        if (input.length() >= MAX_AMOUNT_LENGTH || (input.length() == 0 && digit == 0))
            return;

        final int dot = input.indexOf(".");
        if (dot >= 0 && input.length() - dot > DECIMALS)
            return;

        input.append(digit);
    }

    public void pressDot() {
        if (input.indexOf(".") >= 0)
            return;

        if (input.length() == 0)
            input.append('0');
        input.append('.');
    }

    public void clear() {
        input.setLength(0);
    }

    public boolean isPinComplete() {
        return input.length() == AtmSession.PIN_LENGTH;
    }

    public String getPin() {
        return input.toString();
    }

    public int getAmountInCents() {
        if (input.length() == 0)
            return 0;
        return new BigDecimal(input.toString()).movePointRight(DECIMALS).intValue();
    }

    public String getMaskedPin() {
        return mask(input.length());
    }

    public static String getFullPinMask() {
        return mask(AtmSession.PIN_LENGTH);
    }

    public String getAmountText() {
        return (input.length() == 0 ? "0" : input.toString()) + EURO;
    }

    private static String mask(int length) {
        return String.join(MASKED_DIGIT_GAP, Collections.nCopies(length, MASKED_DIGIT));
    }
}
