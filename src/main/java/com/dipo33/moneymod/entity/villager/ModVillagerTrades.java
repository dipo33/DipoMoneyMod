package com.dipo33.moneymod.entity.villager;

import com.dipo33.moneymod.MoneyMod;
import com.dipo33.moneymod.config.MoneyConfig;
import com.dipo33.moneymod.util.MoneyUtils;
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

import static com.dipo33.moneymod.util.ForgeInjection.injected;

@ObjectHolder(MoneyMod.MOD_ID)
public class ModVillagerTrades {

    public static final VillagerProfession EXCHANGER = injected();

    public static void associateCareersAndTrades() {
        final ItemStack goldMoney = MoneyUtils.getStackForValue(MoneyConfig.goldValue);
        final ItemStack emeraldMoney = MoneyUtils.getStackForValue(MoneyConfig.emeraldValue);

        new VillagerCareer(EXCHANGER, "exchanger")
            .addTrade(1,
                new ExchangeTrade(new ItemStack(Items.GOLD_INGOT), goldMoney),
                new ExchangeTrade(goldMoney, new ItemStack(Items.GOLD_INGOT)))
            .addTrade(2,
                new ExchangeTrade(new ItemStack(Items.EMERALD), emeraldMoney),
                new ExchangeTrade(emeraldMoney, new ItemStack(Items.EMERALD)));
    }

    public static class ExchangeTrade implements ITradeList {

        private final ItemStack price;
        private final ItemStack result;

        public ExchangeTrade(ItemStack price, ItemStack result) {
            this.price = price;
            this.result = result;
        }

        @Override
        public void addMerchantRecipe(IMerchant merchant, MerchantRecipeList recipeList, Random random) {
            recipeList.add(new MerchantRecipe(price, result));
        }
    }
}
