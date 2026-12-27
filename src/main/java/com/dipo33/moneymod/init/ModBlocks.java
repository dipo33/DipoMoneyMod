package com.dipo33.moneymod.init;

import java.util.ArrayList;

import net.minecraft.block.Block;
import com.dipo33.moneymod.block.AtmBlock;

public class ModBlocks {

    public static final ArrayList<Block> BLOCKS = new ArrayList<Block>();

    public static final Block atm;

    static {
        atm = new AtmBlock("atm");
    }
}
