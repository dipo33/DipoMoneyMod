package com.dipo33.moneymod.block;

import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import com.dipo33.moneymod.MoneyMod;
import com.dipo33.moneymod.utils.Reference;

public class MoneyBlock extends Block {

    protected MoneyBlock(Material material, String name) {
        super(material);
        setBlockName(name);
        setBlockTextureName(Reference.MODID + ":" + name);
        setCreativeTab(MoneyMod.moneyTab);
    }
}