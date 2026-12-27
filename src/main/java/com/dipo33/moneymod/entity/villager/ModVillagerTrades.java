package com.dipo33.moneymod.entity.villager;

import java.util.Random;

import cpw.mods.fml.common.registry.VillagerRegistry;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.village.MerchantRecipe;
import net.minecraft.village.MerchantRecipeList;
import com.dipo33.moneymod.config.MoneyConfig;
import com.dipo33.moneymod.util.MoneyUtils;

public class ModVillagerTrades implements VillagerRegistry.IVillageTradeHandler {

    public static final int VILLAGER_EXCHANGER_ID = 10;

    @Override
    public void manipulateTradesForVillager(EntityVillager villager, MerchantRecipeList recipeList, Random random) {
        if (MoneyConfig.allowVillager)
            if (villager.getProfession() == VILLAGER_EXCHANGER_ID) {
                recipeList.addToListWithCheck(new MerchantRecipe(new ItemStack(Items.emerald), new ItemStack(MoneyUtils.getCoinByValue(MoneyConfig.emeraldValue))));
            }
    }
}