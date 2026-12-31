package com.dipo33.moneymod.util;

import com.dipo33.moneymod.init.ModOreDictionary;
import com.dipo33.moneymod.item.MoneyItem;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.item.ItemStack;
import net.minecraftforge.event.entity.living.LivingDropsEvent;
import net.minecraftforge.oredict.OreDictionary;
import org.apache.commons.lang3.ArrayUtils;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Random;

public class MoneyUtils {

    public static final String CURRENCY_SYMBOL = "€";

    /**
     * Values in cents that have a tag, including ones only other mods provide items for.
     */
    public static final List<Integer> DENOMINATIONS = Collections.unmodifiableList(Arrays.asList(
        1, 2, 5, 10, 20, 25, 50, 100, 200, 250, 500, 1000, 2000, 2500, 5000, 10000, 20000, 50000, 100000
    ));

    public static List<ItemStack> getStacksForValue(int cents) {
        List<ItemStack> stacks = new ArrayList<>();
        for (Map.Entry<Integer, MoneyItem> entry : MoneyItem.getByValue().descendingMap().entrySet()) {
            int count = cents / entry.getKey();
            cents %= entry.getKey();

            int maxStackSize = new ItemStack(entry.getValue()).getMaxStackSize();
            while (count > 0) {
                int stackSize = Math.min(count, maxStackSize);
                stacks.add(new ItemStack(entry.getValue(), stackSize));
                count -= stackSize;
            }
        }
        return stacks;
    }

    /**
     * Returns the single stack of one denomination that comes closest to the value without exceeding it.
     */
    public static ItemStack getStackForValue(int cents) {
        ItemStack best = null;
        int bestValue = 0;
        for (Map.Entry<Integer, MoneyItem> entry : MoneyItem.getByValue().descendingMap().entrySet()) {
            int count = Math.min(cents / entry.getKey(), new ItemStack(entry.getValue()).getMaxStackSize());
            if (count * entry.getKey() > bestValue) {
                best = new ItemStack(entry.getValue(), count);
                bestValue = count * entry.getKey();
            }
        }
        return best;
    }

    public static boolean isMoney(ItemStack stack) {
        if (stack == null)
            return false;
        return ArrayUtils.contains(OreDictionary.getOreIDs(stack), OreDictionary.getOreID(ModOreDictionary.MONEY));
    }

    public static boolean hasMonetaryValue(ItemStack stack) {
        return getValueInCents(stack) > 0;
    }

    public static int getValueInCents(ItemStack stack) {
        if (stack == null)
            return 0;
        return getUnitValueInCents(stack) * stack.stackSize;
    }

    public static void addRandomMoneyDrop(LivingDropsEvent event, int low, int high) {
        // The config allows a minimum above the maximum, the minimum wins then
        int value = new Random().nextInt(Math.max(high - low, 0) + 1) + low;
        Entity entity = event.entity;
        for (ItemStack stack : getStacksForValue(value)) {
            event.drops.add(new EntityItem(entity.worldObj, entity.posX, entity.posY, entity.posZ, stack));
        }
    }

    private static int getUnitValueInCents(ItemStack stack) {
        if (stack.getItem() instanceof MoneyItem)
            return ((MoneyItem) stack.getItem()).getValue();

        int[] oreIds = OreDictionary.getOreIDs(stack);
        for (int cents : DENOMINATIONS) {
            if (ArrayUtils.contains(oreIds, OreDictionary.getOreID(ModOreDictionary.denomination(cents))))
                return cents;
        }
        return 0;
    }
}
