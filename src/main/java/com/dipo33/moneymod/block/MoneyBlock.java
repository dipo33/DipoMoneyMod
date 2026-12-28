package com.dipo33.moneymod.block;

import com.dipo33.moneymod.MoneyMod;
import com.dipo33.moneymod.init.ModItemGroups;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;

public class MoneyBlock extends Block {

    protected MoneyBlock(Material material, String name) {
        super(material);
        setBlockName(name);
        setBlockTextureName(MoneyMod.MOD_ID + ":" + name);
        setCreativeTab(ModItemGroups.MOD_ITEM_GROUP);
    }
}
