package com.dipo33.moneymod.util;

import com.dipo33.moneymod.datagen.tag.ModItemTags;
import com.dipo33.moneymod.item.MoneyItem;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.ItemEntity;
import net.minecraft.item.ItemStack;
import net.minecraftforge.event.entity.living.LivingDropsEvent;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Random;

public class MoneyUtils {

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
        ItemStack best = ItemStack.EMPTY;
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
        return ModItemTags.MONEY.contains(stack.getItem());
    }

    public static boolean hasMonetaryValue(ItemStack stack) {
        return getValueInCents(stack) > 0;
    }

    public static int getValueInCents(ItemStack stack) {
        return getUnitValueInCents(stack) * stack.getCount();
    }

    public static void addRandomMoneyDrop(LivingDropsEvent event, int low, int high) {
        // The config allows a minimum above the maximum, the minimum wins then
        int value = new Random().nextInt(Math.max(high - low, 0) + 1) + low;
        Entity entity = event.getEntity();
        for (ItemStack stack : getStacksForValue(value)) {
            event.getDrops().add(new ItemEntity(entity.getEntityWorld(), entity.getPosX(), entity.getPosY(), entity.getPosZ(), stack));
        }
    }

    private static int getUnitValueInCents(ItemStack stack) {
        if (stack.getItem() instanceof MoneyItem)
            return ((MoneyItem) stack.getItem()).getValue();

        for (int cents : DENOMINATIONS) {
            if (ModItemTags.denomination(cents).contains(stack.getItem()))
                return cents;
        }
        return 0;
    }
}
