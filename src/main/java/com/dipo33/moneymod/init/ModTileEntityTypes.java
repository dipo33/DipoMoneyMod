package com.dipo33.moneymod.init;

import com.dipo33.moneymod.MoneyMod;
import com.dipo33.moneymod.tileentity.AtmTileEntity;
import net.minecraft.tileentity.TileEntityType;
import net.minecraftforge.registries.ObjectHolder;

import static com.dipo33.moneymod.util.ForgeInjection.injected;

@ObjectHolder(MoneyMod.MOD_ID)
public class ModTileEntityTypes {

    @ObjectHolder("atm")
    public static final TileEntityType<AtmTileEntity> ATM = injected();
}
