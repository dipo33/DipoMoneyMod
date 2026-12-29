package com.dipo33.moneymod.init;

import com.dipo33.moneymod.item.CreditCardItem;
import com.dipo33.moneymod.item.MoneyItem;
import com.dipo33.moneymod.item.WalletItem;
import cpw.mods.fml.common.registry.GameRegistry;
import net.minecraft.item.Item;

import java.util.ArrayList;
import java.util.List;

public class ModItems {

    private static final List<Item> ITEMS = new ArrayList<>();

    public static final Item CENT_1 = add(new MoneyItem("cent1", 1));
    public static final Item CENT_2 = add(new MoneyItem("cent2", 2));
    public static final Item CENT_5 = add(new MoneyItem("cent5", 5));
    public static final Item CENT_10 = add(new MoneyItem("cent10", 10));
    public static final Item CENT_20 = add(new MoneyItem("cent20", 20));
    public static final Item CENT_50 = add(new MoneyItem("cent50", 50));
    public static final Item EURO_1 = add(new MoneyItem("euro1", 100));
    public static final Item EURO_2 = add(new MoneyItem("euro2", 200));
    public static final Item EURO_5 = add(new MoneyItem("euro5", 500));
    public static final Item EURO_10 = add(new MoneyItem("euro10", 1000));
    public static final Item EURO_20 = add(new MoneyItem("euro20", 2000));
    public static final Item EURO_50 = add(new MoneyItem("euro50", 5000));
    public static final Item EURO_100 = add(new MoneyItem("euro100", 10000));
    public static final Item EURO_200 = add(new MoneyItem("euro200", 20000));
    public static final Item EURO_500 = add(new MoneyItem("euro500", 50000));

    public static final Item WALLET = add(new WalletItem("wallet"));
    public static final Item CREDIT_CARD = add(new CreditCardItem("credit_card"));

    public static void register() {
        for (Item item : ITEMS) {
            GameRegistry.registerItem(item, item.getUnlocalizedName().substring("item.".length()));
        }
    }

    private static Item add(Item item) {
        ITEMS.add(item);
        return item;
    }
}
