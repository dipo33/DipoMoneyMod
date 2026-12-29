package com.dipo33.moneymod.util;

import com.dipo33.moneymod.init.ModItems;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraftforge.event.entity.living.LivingDropsEvent;
import net.minecraftforge.oredict.OreDictionary;

import java.util.ArrayList;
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

    public static Item getCoinByValue(int value) {
        switch (value) {
            case 1:
                return ModItems.CENT_1;
            case 2:
                return ModItems.CENT_2;
            case 5:
                return ModItems.CENT_5;
            case 10:
                return ModItems.CENT_10;
            case 20:
                return ModItems.CENT_20;
            case 50:
                return ModItems.CENT_50;
            case 100:
                return ModItems.EURO_1;
            case 200:
                return ModItems.EURO_2;
            case 500:
                return ModItems.EURO_5;
            case 1000:
                return ModItems.EURO_10;
            case 2000:
                return ModItems.EURO_20;
            case 5000:
                return ModItems.EURO_50;
            case 10000:
                return ModItems.EURO_100;
            case 20000:
                return ModItems.EURO_200;
            case 50000:
                return ModItems.EURO_500;
        }

        return Items.AIR;
    }

    public static ArrayList<EntityItem> randomCoinValue(LivingDropsEvent event, int low, int high) {
        ArrayList<EntityItem> itemsToDrop = new ArrayList<EntityItem>();
        int value = new Random().nextInt(high - low + 1);
        value += low;
        int coins[] = {50000, 20000, 10000, 5000, 2000, 1000, 500, 200, 100, 50, 20, 10, 5, 2, 1};
        while (value > 0) {
            for (int coin : coins) {
                if (coin <= value) {
                    value -= coin;
                    ItemStack drop = new ItemStack(getCoinByValue(coin), 1);
                    itemsToDrop.add(
                        new EntityItem(event.getEntity().getEntityWorld(), event.getEntity().posX, event.getEntity().posY, event.getEntity().posZ, drop));
                    break;
                }
            }
        }

        return itemsToDrop;
    }

    public static ArrayList<ItemStack> getItemStacksByValue(int value) {
        ArrayList<ItemStack> items = new ArrayList<ItemStack>();
        int coins[] = {50000, 20000, 10000, 5000, 2000, 1000, 500, 200, 100, 50, 20, 10, 5, 2, 1};

        for (int coin : coins) {
            int temp = 0;
            while (true) {
                if (coin <= value) {
                    value -= coin;
                    temp++;
                } else {
                    if (temp != 0) {
                        ItemStack stack = new ItemStack(getCoinByValue(coin), temp);
                        items.add(stack);
                    }
                    break;
                }
            }
        }

        return items;
    }

    public static int getValueByMoney(ItemStack item) {
        if (item == null)
            return 0;
        else if (item.getItem() == ModItems.CENT_1)
            return item.getCount() * 1;
        else if (item.getItem() == ModItems.CENT_2)
            return item.getCount() * 2;
        else if (item.getItem() == ModItems.CENT_5)
            return item.getCount() * 5;
        else if (item.getItem() == ModItems.CENT_10)
            return item.getCount() * 10;
        else if (item.getItem() == ModItems.CENT_20)
            return item.getCount() * 20;
        else if (item.getItem() == ModItems.CENT_50)
            return item.getCount() * 50;
        else if (item.getItem() == ModItems.EURO_1)
            return item.getCount() * 100;
        else if (item.getItem() == ModItems.EURO_2)
            return item.getCount() * 200;
        else if (item.getItem() == ModItems.EURO_5)
            return item.getCount() * 500;
        else if (item.getItem() == ModItems.EURO_10)
            return item.getCount() * 1000;
        else if (item.getItem() == ModItems.EURO_20)
            return item.getCount() * 2000;
        else if (item.getItem() == ModItems.EURO_50)
            return item.getCount() * 5000;
        else if (item.getItem() == ModItems.EURO_100)
            return item.getCount() * 10000;
        else if (item.getItem() == ModItems.EURO_200)
            return item.getCount() * 20000;
        else if (item.getItem() == ModItems.EURO_500)
            return item.getCount() * 50000;

        return 0;
    }
}
