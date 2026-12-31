package com.dipo33.moneymod.entity.villager;

import com.dipo33.moneymod.config.MoneyConfig;
import com.dipo33.moneymod.util.MoneyUtils;
import cpw.mods.fml.common.registry.VillagerRegistry;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.village.MerchantRecipe;
import net.minecraft.village.MerchantRecipeList;

import java.util.Random;

public class ModVillagerTrades implements VillagerRegistry.IVillageTradeHandler {

    public static final int VILLAGER_EXCHANGER_ID = 10;

    private final ItemStack goldMoney = MoneyUtils.getStackForValue(MoneyConfig.goldValue);
    private final ItemStack emeraldMoney = MoneyUtils.getStackForValue(MoneyConfig.emeraldValue);

    @Override
    public void manipulateTradesForVillager(EntityVillager villager, MerchantRecipeList recipeList, Random random) {
        if (villager.getProfession() == VILLAGER_EXCHANGER_ID) {
            recipeList.addToListWithCheck(new MerchantRecipe(new ItemStack(Items.gold_ingot), goldMoney));
            recipeList.addToListWithCheck(new MerchantRecipe(goldMoney, new ItemStack(Items.gold_ingot)));
            recipeList.addToListWithCheck(new MerchantRecipe(new ItemStack(Items.emerald), emeraldMoney));
            recipeList.addToListWithCheck(new MerchantRecipe(emeraldMoney, new ItemStack(Items.emerald)));
        }
    }
}
