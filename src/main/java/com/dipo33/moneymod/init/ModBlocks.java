package com.dipo33.moneymod.init;

import com.dipo33.moneymod.block.AtmBlock;
import net.minecraft.block.Block;

import java.util.ArrayList;

public class ModBlocks {

    public static final ArrayList<Block> BLOCKS = new ArrayList<Block>();

    public static final Block atm;

    static {
        atm = new AtmBlock("atm");
    }
}
