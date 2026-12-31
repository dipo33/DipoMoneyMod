package com.dipo33.moneymod.entity.villager;

import com.dipo33.moneymod.config.MoneyConfig;
import com.dipo33.moneymod.util.MoneyUtils;
import net.minecraft.entity.Entity;
import net.minecraft.entity.merchant.villager.VillagerTrades;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.item.MerchantOffer;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Random;

public class ModVillagerTrades {

    public static final HashMap<Integer, List<VillagerTrades.ITrade>> EXCHANGER_TRADES = new HashMap<>();

    static {
        final ItemStack goldMoney = MoneyUtils.getStackForValue(MoneyConfig.goldValue);
        final ItemStack emeraldMoney = MoneyUtils.getStackForValue(MoneyConfig.emeraldValue);

        EXCHANGER_TRADES.put(1, Arrays.asList(
            new VillagerTrades.ITrade[]{
                new ExchangeTrade(new ItemStack(Items.GOLD_INGOT), goldMoney, 16, 2),
                new ExchangeTrade(goldMoney, new ItemStack(Items.GOLD_INGOT), 16, 2)
            })
        );
        EXCHANGER_TRADES.put(2, Arrays.asList(
            new VillagerTrades.ITrade[]{
                new ExchangeTrade(new ItemStack(Items.EMERALD), emeraldMoney, 16, 2),
                new ExchangeTrade(emeraldMoney, new ItemStack(Items.EMERALD), 16, 2)
            })
        );
    }

    static class ExchangeTrade implements VillagerTrades.ITrade {

        private final ItemStack price;
        private final ItemStack result;
        private final int maxUses;
        private final int xpValue;
        private final float priceMultiplier;

        public ExchangeTrade(ItemStack price, ItemStack result, int maxUses, int xpValue) {
            this.price = price;
            this.result = result;
            this.maxUses = maxUses;
            this.xpValue = xpValue;
            this.priceMultiplier = 0.05F;
        }

        @Override
        public MerchantOffer getOffer(Entity trader, Random rand) {
            return new MerchantOffer(price, result, maxUses, xpValue, priceMultiplier);
        }
    }
}
