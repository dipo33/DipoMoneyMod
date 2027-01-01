package com.dipo33.moneymod.init;

import com.dipo33.moneymod.item.MoneyItem;
import com.dipo33.moneymod.util.MoneyUtils;
import net.minecraftforge.oredict.OreDictionary;

public class ModOreDictionary {

    public static String denomination(int cents) {
        return "money" + cents + "Cents";
    }

    /**
     * Registers every money item under its denomination only. There is deliberately no name shared by all money,
     * because mods like Custom NPCs treat items with a common ore name as interchangeable.
     */
    public static void registerEntries() {
        for (int cents : MoneyUtils.DENOMINATIONS) {
            String oreName = denomination(cents);
            OreDictionary.getOreID(oreName);

            MoneyItem item = MoneyItem.getByValue().get(cents);
            if (item != null) {
                OreDictionary.registerOre(oreName, item);
            }
        }
    }
}
