package com.dipo33.moneymod.init;

import com.dipo33.moneymod.item.CreditCardItem;
import com.dipo33.moneymod.item.MoneyItem;
import com.dipo33.moneymod.item.WalletItem;
import net.minecraft.item.Item;

import java.util.ArrayList;

public class ModItems {

    public static final ArrayList<Item> ITEMS = new ArrayList<Item>();

    public static final Item cent1;
    public static final Item cent2;
    public static final Item cent5;
    public static final Item cent10;
    public static final Item cent20;
    public static final Item cent50;
    public static final Item euro1;
    public static final Item euro2;
    public static final Item euro5;
    public static final Item euro10;
    public static final Item euro20;
    public static final Item euro50;
    public static final Item euro100;
    public static final Item euro200;
    public static final Item euro500;

    public static final Item wallet;
    public static final Item creditCard;

    static {
        cent1 = new MoneyItem("cent1");
        cent2 = new MoneyItem("cent2");
        cent5 = new MoneyItem("cent5");
        cent10 = new MoneyItem("cent10");
        cent20 = new MoneyItem("cent20");
        cent50 = new MoneyItem("cent50");
        euro1 = new MoneyItem("euro1");
        euro2 = new MoneyItem("euro2");
        euro5 = new MoneyItem("euro5");
        euro10 = new MoneyItem("euro10");
        euro20 = new MoneyItem("euro20");
        euro50 = new MoneyItem("euro50");
        euro100 = new MoneyItem("euro100");
        euro200 = new MoneyItem("euro200");
        euro500 = new MoneyItem("euro500");

        wallet = new WalletItem("wallet");
        creditCard = new CreditCardItem("credit_card");
    }
}
