package com.dipo33.moneymod.init;

import com.dipo33.moneymod.block.AtmBlock;
import cpw.mods.fml.common.registry.GameRegistry;
import net.minecraft.block.Block;

public class ModBlocks {

    public static AtmBlock atm = new AtmBlock("atm");

    public static void register() {
        registerBlock(atm);
    }

    private static void registerBlock(Block block) {
        GameRegistry.registerBlock(block, block.getUnlocalizedName().substring("tile.".length()));
    }
}
