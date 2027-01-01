package com.dipo33.moneymod.init;

import com.dipo33.moneymod.MoneyMod;
import net.minecraft.block.Block;
import net.minecraftforge.registries.ObjectHolder;

import static com.dipo33.moneymod.util.ForgeInjection.injected;

@ObjectHolder(MoneyMod.MOD_ID)
public class ModBlocks {

    @ObjectHolder("atm")
    public static final Block ATM = injected();
}
