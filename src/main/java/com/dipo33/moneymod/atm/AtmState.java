package com.dipo33.moneymod.atm;

public enum AtmState {
    CHOOSE_PIN,
    REPEAT_PIN,
    ENTER_PIN,
    MENU,
    BLOCKED;

    public boolean isPinEntry() {
        return this == CHOOSE_PIN || this == REPEAT_PIN || this == ENTER_PIN;
    }
}
