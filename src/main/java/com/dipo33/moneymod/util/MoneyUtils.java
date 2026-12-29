package com.dipo33.moneymod.util;

import com.dipo33.moneymod.item.MoneyItem;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraftforge.event.entity.living.LivingDropsEvent;
import net.minecraftforge.oredict.OreDictionary;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Random;

public class MoneyUtils {

    public static boolean isItemMoney(ItemStack stack) {
        NonNullList<ItemStack> moneys = OreDictionary.getOres("moneyDipo");
        for (ItemStack money : moneys)
            if (OreDictionary.itemMatches(money, stack, false)) {
                return true;
            }

        return false;
    }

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

    public static void addRandomMoneyDrop(LivingDropsEvent event, int low, int high) {
        int value = new Random().nextInt(high - low + 1) + low;
        Entity entity = event.getEntity();
        for (ItemStack stack : getStacksForValue(value)) {
            event.getDrops().add(new EntityItem(entity.getEntityWorld(), entity.posX, entity.posY, entity.posZ, stack));
        }
    }
}
