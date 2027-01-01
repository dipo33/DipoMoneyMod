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
import java.util.Map;
import java.util.Random;

public class ModVillagerTrades {

    public static Map<Integer, List<VillagerTrades.ITrade>> getExchangerTrades() {
        final ItemStack goldMoney = MoneyUtils.getStackForValue(MoneyConfig.goldValue);
        final ItemStack emeraldMoney = MoneyUtils.getStackForValue(MoneyConfig.emeraldValue);

        final Map<Integer, List<VillagerTrades.ITrade>> trades = new HashMap<>();
        trades.put(1, Arrays.asList(
            new ExchangeTrade(new ItemStack(Items.GOLD_INGOT), goldMoney, 16, 2),
            new ExchangeTrade(goldMoney, new ItemStack(Items.GOLD_INGOT), 16, 2)
        ));
        trades.put(2, Arrays.asList(
            new ExchangeTrade(new ItemStack(Items.EMERALD), emeraldMoney, 16, 2),
            new ExchangeTrade(emeraldMoney, new ItemStack(Items.EMERALD), 16, 2)
        ));
        return trades;
    }

    static class ExchangeTrade implements VillagerTrades.ITrade {

        // Keeps trading reputation and demand from changing prices, which allows selling for more than was paid
        private static final float PRICE_MULTIPLIER = 0.0F;

        private final ItemStack price;
        private final ItemStack result;
        private final int maxUses;
        private final int xpValue;

        public ExchangeTrade(ItemStack price, ItemStack result, int maxUses, int xpValue) {
            this.price = price;
            this.result = result;
            this.maxUses = maxUses;
            this.xpValue = xpValue;
        }

        @Override
        public MerchantOffer getOffer(Entity trader, Random rand) {
            return new MerchantOffer(price, result, maxUses, xpValue, PRICE_MULTIPLIER);
        }
    }
}
