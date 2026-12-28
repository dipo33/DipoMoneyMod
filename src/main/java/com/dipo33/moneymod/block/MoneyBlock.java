package com.dipo33.moneymod.block;

import com.dipo33.moneymod.init.ModItemGroups;
import com.dipo33.moneymod.util.Reference;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;

public class MoneyBlock extends Block {

    protected MoneyBlock(Material material, String name) {
        super(material);
        setBlockName(name);
        setBlockTextureName(Reference.MODID + ":" + name);
        setCreativeTab(ModItemGroups.MOD_ITEM_GROUP);
    }
}
