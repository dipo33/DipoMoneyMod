package com.dipo33.moneymod.block;

import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import com.dipo33.moneymod.MoneyMod;
import com.dipo33.moneymod.item.IHasModel;
import com.dipo33.moneymod.item.MoneyItems;

public class MoneyBlock extends Block implements IHasModel {

    public MoneyBlock(Material material, String name) {
        super(material);
        setTranslationKey(name);
        setRegistryName(name);
        setCreativeTab(MoneyMod.moneyTab);

        MoneyBlocks.BLOCKS.add(this);
        MoneyItems.ITEMS.add(new ItemBlock(this).setRegistryName(this.getRegistryName()));
    }

    @Override
    public void registerModels() {
        MoneyMod.proxy.registerItemRenderer(Item.getItemFromBlock(this), 0, "inventory");
    }
}
