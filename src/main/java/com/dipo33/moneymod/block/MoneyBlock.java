package com.dipo33.moneymod.block;

import com.dipo33.moneymod.init.ModBlocks;
import com.dipo33.moneymod.init.ModItemGroups;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;

public class MoneyBlock extends Block {

    public MoneyBlock(Material material, String name) {
        super(material);
        setTranslationKey(name);
        setRegistryName(name);
        setCreativeTab(ModItemGroups.MOD_ITEM_GROUP);

        ModBlocks.BLOCKS.add(this);
    }
}
