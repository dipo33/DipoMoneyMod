package com.dipo33.moneymod.init;

import com.dipo33.moneymod.item.CreditCardItem;
import com.dipo33.moneymod.item.MoneyItem;
import com.dipo33.moneymod.item.WalletItem;
import net.minecraft.item.Item;

import java.util.ArrayList;

public class ModItems {

    public static final ArrayList<Item> ITEMS = new ArrayList<Item>();

    public static final Item CENT_1;
    public static final Item CENT_2;
    public static final Item CENT_5;
    public static final Item CENT_10;
    public static final Item CENT_20;
    public static final Item CENT_50;
    public static final Item EURO_1;
    public static final Item EURO_2;
    public static final Item EURO_5;
    public static final Item EURO_10;
    public static final Item EURO_20;
    public static final Item EURO_50;
    public static final Item EURO_100;
    public static final Item EURO_200;
    public static final Item EURO_500;

    public static final Item WALLET;
    public static final Item CREDIT_CARD;

    static {
        CENT_1 = new MoneyItem("cent1");
        CENT_2 = new MoneyItem("cent2");
        CENT_5 = new MoneyItem("cent5");
        CENT_10 = new MoneyItem("cent10");
        CENT_20 = new MoneyItem("cent20");
        CENT_50 = new MoneyItem("cent50");
        EURO_1 = new MoneyItem("euro1");
        EURO_2 = new MoneyItem("euro2");
        EURO_5 = new MoneyItem("euro5");
        EURO_10 = new MoneyItem("euro10");
        EURO_20 = new MoneyItem("euro20");
        EURO_50 = new MoneyItem("euro50");
        EURO_100 = new MoneyItem("euro100");
        EURO_200 = new MoneyItem("euro200");
        EURO_500 = new MoneyItem("euro500");

        WALLET = new WalletItem("wallet");
        CREDIT_CARD = new CreditCardItem("credit_card");
    }
}
