package com.dipo33.moneymod.block;

import com.dipo33.moneymod.MoneyMod;
import com.dipo33.moneymod.init.ModBlocks;
import com.dipo33.moneymod.init.ModItemGroups;
import com.dipo33.moneymod.init.ModItems;
import com.dipo33.moneymod.util.IHasModel;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;

public class MoneyBlock extends Block implements IHasModel {

    public MoneyBlock(Material material, String name) {
        super(material);
        setTranslationKey(name);
        setRegistryName(name);
        setCreativeTab(ModItemGroups.MOD_ITEM_GROUP);

        ModBlocks.BLOCKS.add(this);
        ModItems.ITEMS.add(new ItemBlock(this).setRegistryName(this.getRegistryName()));
    }

    @Override
    public void registerModels() {
        MoneyMod.proxy.registerItemRenderer(Item.getItemFromBlock(this), 0, "inventory");
    }
}
