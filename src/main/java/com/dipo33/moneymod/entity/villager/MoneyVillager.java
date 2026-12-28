package com.dipo33.moneymod.entity.villager;

import com.dipo33.moneymod.config.MoneyConfig;
import com.dipo33.moneymod.util.MoneyUtils;
import com.dipo33.moneymod.util.Reference;
import net.minecraft.entity.IMerchant;
import net.minecraft.entity.passive.EntityVillager.ITradeList;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.village.MerchantRecipe;
import net.minecraft.village.MerchantRecipeList;
import net.minecraftforge.fml.common.registry.GameRegistry.ObjectHolder;
import net.minecraftforge.fml.common.registry.VillagerRegistry.VillagerCareer;
import net.minecraftforge.fml.common.registry.VillagerRegistry.VillagerProfession;

import java.util.Random;

@ObjectHolder(Reference.MODID)
public class MoneyVillager {
    public final static VillagerProfession exchanger = null;

    public static VillagerCareer exchangerCareer;

    public static void associateCareersAndTrades() {
        exchangerCareer = (new VillagerCareer(exchanger, "exchanger")).addTrade(1, new TradeEmeraldsForMoney());
    }

    public static class TradeEmeraldsForMoney implements ITradeList {

        public ItemStack stack;

        public TradeEmeraldsForMoney() {
            stack = new ItemStack(MoneyUtils.getCoinByValue(MoneyConfig.emeraldValue));
        }

        @Override
        public void addMerchantRecipe(IMerchant merchant, MerchantRecipeList recipeList, Random random) {
            int actualPrice = 1;

            ItemStack stackToPay = new ItemStack(Items.EMERALD, actualPrice, 0);
            recipeList.add(new MerchantRecipe(stackToPay, stack));
        }
    }
}
