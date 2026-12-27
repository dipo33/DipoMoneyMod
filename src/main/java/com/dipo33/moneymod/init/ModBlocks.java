package com.dipo33.moneymod.init;

import net.minecraft.block.Block;
import cpw.mods.fml.common.registry.GameRegistry;
import com.dipo33.moneymod.block.AtmBlock;

public class ModBlocks {
    public static AtmBlock atm = new AtmBlock("atm");

    public static void register() {
        registerBlock(atm);
    }

    private static void registerBlock(Block block) {
        GameRegistry.registerBlock(block, block.getUnlocalizedName().substring(5));
    }
}
