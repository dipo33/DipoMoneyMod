package com.dipo33.moneymod.init;

import com.dipo33.moneymod.MoneyMod;
import net.minecraft.item.Item;
import net.minecraftforge.fml.common.registry.GameRegistry.ObjectHolder;

import static com.dipo33.moneymod.util.ForgeInjection.injected;

@ObjectHolder(MoneyMod.MOD_ID)
public class ModItems {

    @ObjectHolder("cent1")
    public static final Item CENT_1 = injected();
    @ObjectHolder("cent2")
    public static final Item CENT_2 = injected();
    @ObjectHolder("cent5")
    public static final Item CENT_5 = injected();
    @ObjectHolder("cent10")
    public static final Item CENT_10 = injected();
    @ObjectHolder("cent20")
    public static final Item CENT_20 = injected();
    @ObjectHolder("cent50")
    public static final Item CENT_50 = injected();
    @ObjectHolder("euro1")
    public static final Item EURO_1 = injected();
    @ObjectHolder("euro2")
    public static final Item EURO_2 = injected();
    @ObjectHolder("euro5")
    public static final Item EURO_5 = injected();
    @ObjectHolder("euro10")
    public static final Item EURO_10 = injected();
    @ObjectHolder("euro20")
    public static final Item EURO_20 = injected();
    @ObjectHolder("euro50")
    public static final Item EURO_50 = injected();
    @ObjectHolder("euro100")
    public static final Item EURO_100 = injected();
    @ObjectHolder("euro200")
    public static final Item EURO_200 = injected();
    @ObjectHolder("euro500")
    public static final Item EURO_500 = injected();

    @ObjectHolder("wallet")
    public static final Item WALLET = injected();
    @ObjectHolder("credit_card")
    public static final Item CREDIT_CARD = injected();
}
