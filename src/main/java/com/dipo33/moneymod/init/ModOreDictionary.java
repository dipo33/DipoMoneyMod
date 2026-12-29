package com.dipo33.moneymod.init;

import com.dipo33.moneymod.item.MoneyItem;
import com.dipo33.moneymod.util.MoneyUtils;
import net.minecraftforge.oredict.OreDictionary;

public class ModOreDictionary {

    public static final String MONEY = "money";

    public static String denomination(int cents) {
        return MONEY + cents + "Cents";
    }

    public static void registerEntries() {
        for (int cents : MoneyUtils.DENOMINATIONS) {
            String oreName = denomination(cents);
            OreDictionary.getOreID(oreName);

            MoneyItem item = MoneyItem.getByValue().get(cents);
            if (item != null) {
                OreDictionary.registerOre(MONEY, item);
                OreDictionary.registerOre(oreName, item);
            }
        }
    }
}
