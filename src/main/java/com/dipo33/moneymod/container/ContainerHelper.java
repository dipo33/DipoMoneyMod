package com.dipo33.moneymod.container;

import com.dipo33.moneymod.MoneyMod;

public class ContainerHelper {

    public static String getUnlocalizedText(String text) {
        return String.format("container.%s.%s", MoneyMod.MOD_ID, text);
    }
}
