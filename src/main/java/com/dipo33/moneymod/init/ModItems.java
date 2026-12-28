package com.dipo33.moneymod.init;

import com.dipo33.moneymod.item.CreditCardItem;
import com.dipo33.moneymod.item.MoneyItem;
import com.dipo33.moneymod.item.WalletItem;
import cpw.mods.fml.common.registry.GameRegistry;
import net.minecraft.item.Item;

public class ModItems {

    public static final Item cent1 = new MoneyItem("cent1");
    public static final Item cent2 = new MoneyItem("cent2");
    public static final Item cent5 = new MoneyItem("cent5");
    public static final Item cent10 = new MoneyItem("cent10");
    public static final Item cent20 = new MoneyItem("cent20");
    public static final Item cent50 = new MoneyItem("cent50");
    public static final Item euro1 = new MoneyItem("euro1");
    public static final Item euro2 = new MoneyItem("euro2");
    public static final Item euro5 = new MoneyItem("euro5");
    public static final Item euro10 = new MoneyItem("euro10");
    public static final Item euro20 = new MoneyItem("euro20");
    public static final Item euro50 = new MoneyItem("euro50");
    public static final Item euro100 = new MoneyItem("euro100");
    public static final Item euro200 = new MoneyItem("euro200");
    public static final Item euro500 = new MoneyItem("euro500");

    public static final Item wallet = new WalletItem("wallet");
    public static final Item creditCard = new CreditCardItem("credit_card");

    public static void register() {
        registerItem(cent1);
        registerItem(cent2);
        registerItem(cent5);
        registerItem(cent10);
        registerItem(cent20);
        registerItem(cent50);
        registerItem(euro1);
        registerItem(euro2);
        registerItem(euro5);
        registerItem(euro10);
        registerItem(euro20);
        registerItem(euro50);
        registerItem(euro100);
        registerItem(euro200);
        registerItem(euro500);
        registerItem(wallet);
        registerItem(creditCard);
    }

    private static void registerItem(Item item) {
        GameRegistry.registerItem(item, item.getUnlocalizedName().substring(5));
    }
}
