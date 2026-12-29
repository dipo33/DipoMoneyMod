package com.dipo33.moneymod.init;

import com.dipo33.moneymod.MoneyMod;
import com.dipo33.moneymod.item.CreditCardItem;
import com.dipo33.moneymod.item.MoneyItem;
import com.dipo33.moneymod.item.WalletItem;
import net.minecraft.item.Item;
import net.minecraftforge.fml.RegistryObject;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;

public class ModItems {

    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, MoneyMod.MOD_ID);

    public static final RegistryObject<Item> CENT_1 = ITEMS.register("cent1", () -> new MoneyItem(properties(), 1));
    public static final RegistryObject<Item> CENT_2 = ITEMS.register("cent2", () -> new MoneyItem(properties(), 2));
    public static final RegistryObject<Item> CENT_5 = ITEMS.register("cent5", () -> new MoneyItem(properties(), 5));
    public static final RegistryObject<Item> CENT_10 = ITEMS.register("cent10", () -> new MoneyItem(properties(), 10));
    public static final RegistryObject<Item> CENT_20 = ITEMS.register("cent20", () -> new MoneyItem(properties(), 20));
    public static final RegistryObject<Item> CENT_50 = ITEMS.register("cent50", () -> new MoneyItem(properties(), 50));
    public static final RegistryObject<Item> EURO_1 = ITEMS.register("euro1", () -> new MoneyItem(properties(), 100));
    public static final RegistryObject<Item> EURO_2 = ITEMS.register("euro2", () -> new MoneyItem(properties(), 200));
    public static final RegistryObject<Item> EURO_5 = ITEMS.register("euro5", () -> new MoneyItem(properties(), 500));
    public static final RegistryObject<Item> EURO_10 = ITEMS.register("euro10", () -> new MoneyItem(properties(), 1000));
    public static final RegistryObject<Item> EURO_20 = ITEMS.register("euro20", () -> new MoneyItem(properties(), 2000));
    public static final RegistryObject<Item> EURO_50 = ITEMS.register("euro50", () -> new MoneyItem(properties(), 5000));
    public static final RegistryObject<Item> EURO_100 = ITEMS.register("euro100", () -> new MoneyItem(properties(), 10000));
    public static final RegistryObject<Item> EURO_200 = ITEMS.register("euro200", () -> new MoneyItem(properties(), 20000));
    public static final RegistryObject<Item> EURO_500 = ITEMS.register("euro500", () -> new MoneyItem(properties(), 50000));

    public static final RegistryObject<Item> WALLET = ITEMS.register("wallet", () -> new WalletItem(properties()));
    public static final RegistryObject<Item> CREDIT_CARD = ITEMS.register("credit_card", () -> new CreditCardItem(properties()));

    private static Item.Properties properties() {
        return new Item.Properties().group(ModItemGroups.MOD_ITEM_GROUP);
    }
}
