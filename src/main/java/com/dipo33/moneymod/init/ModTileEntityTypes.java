package com.dipo33.moneymod.init;

import net.minecraft.tileentity.TileEntityType;
import net.minecraftforge.fml.RegistryObject;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import com.dipo33.moneymod.MoneyMod;
import com.dipo33.moneymod.tileentity.AtmTileEntity;

public class ModTileEntityTypes {

    public static final DeferredRegister<TileEntityType<?>> TILE_ENTITY_TYPES = DeferredRegister.create(ForgeRegistries.TILE_ENTITIES, MoneyMod.MODID);

    public static final RegistryObject<TileEntityType<AtmTileEntity>> ATM = TILE_ENTITY_TYPES.register("atm", () ->
            TileEntityType.Builder.create(AtmTileEntity::new, ModBlocks.ATM_BLOCK.get())
                    .build(null)
    );
}
