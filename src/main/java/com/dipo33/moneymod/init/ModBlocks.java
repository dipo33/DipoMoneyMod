package com.dipo33.moneymod.init;

import com.dipo33.moneymod.MoneyMod;
import com.dipo33.moneymod.block.AtmBlock;
import com.dipo33.moneymod.util.VanillaConstants;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.block.material.MaterialColor;
import net.minecraftforge.common.ToolType;
import net.minecraftforge.fml.RegistryObject;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;

public class ModBlocks {

    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(ForgeRegistries.BLOCKS, MoneyMod.MOD_ID);

    public static final RegistryObject<Block> ATM_BLOCK = BLOCKS.register("atm", () -> new AtmBlock(Block.Properties.create(Material.ROCK, MaterialColor.QUARTZ)
        .hardnessAndResistance(2F, VanillaConstants.INDESTRUCTIBLE_RESISTANCE)
        .setRequiresTool()
        .harvestTool(ToolType.PICKAXE)
        .harvestLevel(VanillaConstants.WOOD_HARVEST_LEVEL)));
}
