package com.dipo33.moneymod.client.gui.widget;

public class AtmNumericButton extends AtmButton {
    public int value;

    public AtmNumericButton(int x, int y, int value, IPressable onPress) {
        super(x, y, Integer.toString(value), Style.PLAIN, onPress);
        this.value = value;
    }
}
