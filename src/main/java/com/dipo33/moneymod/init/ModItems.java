package com.dipo33.moneymod.init;

import com.dipo33.moneymod.item.CreditCardItem;
import com.dipo33.moneymod.item.MoneyItem;
import com.dipo33.moneymod.item.WalletItem;
import cpw.mods.fml.common.registry.GameRegistry;
import net.minecraft.item.Item;

public class ModItems {

    public static final Item CENT_1 = new MoneyItem("cent1");
    public static final Item CENT_2 = new MoneyItem("cent2");
    public static final Item CENT_5 = new MoneyItem("cent5");
    public static final Item CENT_10 = new MoneyItem("cent10");
    public static final Item CENT_20 = new MoneyItem("cent20");
    public static final Item CENT_50 = new MoneyItem("cent50");
    public static final Item EURO_1 = new MoneyItem("euro1");
    public static final Item EURO_2 = new MoneyItem("euro2");
    public static final Item EURO_5 = new MoneyItem("euro5");
    public static final Item EURO_10 = new MoneyItem("euro10");
    public static final Item EURO_20 = new MoneyItem("euro20");
    public static final Item EURO_50 = new MoneyItem("euro50");
    public static final Item EURO_100 = new MoneyItem("euro100");
    public static final Item EURO_200 = new MoneyItem("euro200");
    public static final Item EURO_500 = new MoneyItem("euro500");

    public static final Item WALLET = new WalletItem("wallet");
    public static final Item CREDIT_CARD = new CreditCardItem("credit_card");

    public static void register() {
        registerItem(CENT_1);
        registerItem(CENT_2);
        registerItem(CENT_5);
        registerItem(CENT_10);
        registerItem(CENT_20);
        registerItem(CENT_50);
        registerItem(EURO_1);
        registerItem(EURO_2);
        registerItem(EURO_5);
        registerItem(EURO_10);
        registerItem(EURO_20);
        registerItem(EURO_50);
        registerItem(EURO_100);
        registerItem(EURO_200);
        registerItem(EURO_500);
        registerItem(WALLET);
        registerItem(CREDIT_CARD);
    }

    private static void registerItem(Item item) {
        GameRegistry.registerItem(item, item.getUnlocalizedName().substring(5));
    }
}
