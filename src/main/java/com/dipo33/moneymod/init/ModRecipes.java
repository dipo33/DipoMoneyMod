package com.dipo33.moneymod.init;

import cpw.mods.fml.common.registry.GameRegistry;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

public class ModRecipes {

    public static void registerRecipes() {
        registerCombiningRecipes();
        registerSplittingRecipes();

        GameRegistry.addShapedRecipe(new ItemStack(ModItems.WALLET), " S ", "LLL", " S ", 'S', Items.string, 'L', Items.leather);
        GameRegistry.addShapelessRecipe(new ItemStack(ModItems.CREDIT_CARD), Items.gold_ingot, ModItems.EURO_5, Items.redstone);
        GameRegistry.addShapedRecipe(new ItemStack(ModBlocks.atm), "QQQ", "QDQ", "QHQ", 'Q', Blocks.quartz_block, 'D', Blocks.dropper, 'H', Blocks.hopper);
    }

    private static void registerCombiningRecipes() {
        registerMoneyRecipe(ModItems.CENT_2, 1, ModItems.CENT_1, ModItems.CENT_1);
        registerMoneyRecipe(ModItems.CENT_5, 1, ModItems.CENT_1, ModItems.CENT_1, ModItems.CENT_1, ModItems.CENT_1, ModItems.CENT_1);
        registerMoneyRecipe(ModItems.CENT_5, 1, ModItems.CENT_2, ModItems.CENT_2, ModItems.CENT_1);
        registerMoneyRecipe(ModItems.CENT_10, 1, ModItems.CENT_5, ModItems.CENT_5);
        registerMoneyRecipe(ModItems.CENT_10, 1, ModItems.CENT_5, ModItems.CENT_2, ModItems.CENT_2, ModItems.CENT_1);
        registerMoneyRecipe(ModItems.CENT_10, 1, ModItems.CENT_2, ModItems.CENT_2, ModItems.CENT_2, ModItems.CENT_2, ModItems.CENT_2);
        registerMoneyRecipe(ModItems.CENT_20, 1, ModItems.CENT_10, ModItems.CENT_10);
        registerMoneyRecipe(ModItems.CENT_20, 1, ModItems.CENT_10, ModItems.CENT_5, ModItems.CENT_5);
        registerMoneyRecipe(ModItems.CENT_20, 1, ModItems.CENT_5, ModItems.CENT_5, ModItems.CENT_5, ModItems.CENT_5);
        registerMoneyRecipe(ModItems.CENT_20, 1, ModItems.CENT_10, ModItems.CENT_5, ModItems.CENT_2, ModItems.CENT_2, ModItems.CENT_1);
        registerMoneyRecipe(ModItems.CENT_50, 1, ModItems.CENT_10, ModItems.CENT_10, ModItems.CENT_10, ModItems.CENT_10, ModItems.CENT_10);
        registerMoneyRecipe(ModItems.CENT_50, 1, ModItems.CENT_20, ModItems.CENT_20, ModItems.CENT_10);
        registerMoneyRecipe(ModItems.EURO_1, 1, ModItems.CENT_50, ModItems.CENT_50);
        registerMoneyRecipe(ModItems.EURO_1, 1, ModItems.CENT_50, ModItems.CENT_20, ModItems.CENT_20, ModItems.CENT_10);
        registerMoneyRecipe(ModItems.EURO_1, 1, ModItems.CENT_20, ModItems.CENT_20, ModItems.CENT_20, ModItems.CENT_20, ModItems.CENT_20);
        registerMoneyRecipe(ModItems.EURO_2, 1, ModItems.EURO_1, ModItems.EURO_1);
        registerMoneyRecipe(ModItems.EURO_2, 1, ModItems.EURO_1, ModItems.CENT_50, ModItems.CENT_50);
        registerMoneyRecipe(ModItems.EURO_2, 1, ModItems.CENT_50, ModItems.CENT_50, ModItems.CENT_50, ModItems.CENT_50);
        registerMoneyRecipe(ModItems.EURO_2, 1, ModItems.EURO_1, ModItems.CENT_50, ModItems.CENT_20, ModItems.CENT_20, ModItems.CENT_10);
        registerMoneyRecipe(ModItems.EURO_5, 1, ModItems.EURO_1, ModItems.EURO_1, ModItems.EURO_1, ModItems.EURO_1, ModItems.EURO_1);
        registerMoneyRecipe(ModItems.EURO_5, 1, ModItems.EURO_2, ModItems.EURO_2, ModItems.EURO_1);
        registerMoneyRecipe(ModItems.EURO_10, 1, ModItems.EURO_5, ModItems.EURO_5);
        registerMoneyRecipe(ModItems.EURO_10, 1, ModItems.EURO_5, ModItems.EURO_2, ModItems.EURO_2, ModItems.EURO_1);
        registerMoneyRecipe(ModItems.EURO_10, 1, ModItems.EURO_2, ModItems.EURO_2, ModItems.EURO_2, ModItems.EURO_2, ModItems.EURO_2);
        registerMoneyRecipe(ModItems.EURO_20, 1, ModItems.EURO_10, ModItems.EURO_10);
        registerMoneyRecipe(ModItems.EURO_20, 1, ModItems.EURO_10, ModItems.EURO_5, ModItems.EURO_5);
        registerMoneyRecipe(ModItems.EURO_20, 1, ModItems.EURO_5, ModItems.EURO_5, ModItems.EURO_5, ModItems.EURO_5);
        registerMoneyRecipe(ModItems.EURO_20, 1, ModItems.EURO_10, ModItems.EURO_5, ModItems.EURO_2, ModItems.EURO_2, ModItems.EURO_1);
        registerMoneyRecipe(ModItems.EURO_50, 1, ModItems.EURO_10, ModItems.EURO_10, ModItems.EURO_10, ModItems.EURO_10, ModItems.EURO_10);
        registerMoneyRecipe(ModItems.EURO_50, 1, ModItems.EURO_20, ModItems.EURO_20, ModItems.EURO_10);
        registerMoneyRecipe(ModItems.EURO_100, 1, ModItems.EURO_50, ModItems.EURO_50);
        registerMoneyRecipe(ModItems.EURO_100, 1, ModItems.EURO_50, ModItems.EURO_20, ModItems.EURO_20, ModItems.EURO_10);
        registerMoneyRecipe(ModItems.EURO_100, 1, ModItems.EURO_20, ModItems.EURO_20, ModItems.EURO_20, ModItems.EURO_20, ModItems.EURO_20);
        registerMoneyRecipe(ModItems.EURO_200, 1, ModItems.EURO_100, ModItems.EURO_100);
        registerMoneyRecipe(ModItems.EURO_200, 1, ModItems.EURO_100, ModItems.EURO_50, ModItems.EURO_50);
        registerMoneyRecipe(ModItems.EURO_200, 1, ModItems.EURO_50, ModItems.EURO_50, ModItems.EURO_50, ModItems.EURO_50);
        registerMoneyRecipe(ModItems.EURO_200, 1, ModItems.EURO_100, ModItems.EURO_50, ModItems.EURO_20, ModItems.EURO_20, ModItems.EURO_10);
        registerMoneyRecipe(ModItems.EURO_500, 1, ModItems.EURO_100, ModItems.EURO_100, ModItems.EURO_100, ModItems.EURO_100, ModItems.EURO_100);
        registerMoneyRecipe(ModItems.EURO_500, 1, ModItems.EURO_200, ModItems.EURO_200, ModItems.EURO_100);
    }

    private static void registerSplittingRecipes() {
        registerMoneyRecipe(ModItems.CENT_1, 2, ModItems.CENT_2);
        registerMoneyRecipe(ModItems.CENT_1, 5, ModItems.CENT_5);
        registerMoneyRecipe(ModItems.CENT_5, 2, ModItems.CENT_10);
        registerMoneyRecipe(ModItems.CENT_10, 2, ModItems.CENT_20);
        registerMoneyRecipe(ModItems.CENT_10, 5, ModItems.CENT_50);
        registerMoneyRecipe(ModItems.CENT_50, 2, ModItems.EURO_1);
        registerMoneyRecipe(ModItems.EURO_1, 2, ModItems.EURO_2);
        registerMoneyRecipe(ModItems.EURO_1, 5, ModItems.EURO_5);
        registerMoneyRecipe(ModItems.EURO_5, 2, ModItems.EURO_10);
        registerMoneyRecipe(ModItems.EURO_10, 2, ModItems.EURO_20);
        registerMoneyRecipe(ModItems.EURO_10, 5, ModItems.EURO_50);
        registerMoneyRecipe(ModItems.EURO_50, 2, ModItems.EURO_100);
        registerMoneyRecipe(ModItems.EURO_100, 2, ModItems.EURO_200);
        registerMoneyRecipe(ModItems.EURO_100, 5, ModItems.EURO_500);
    }

    private static void registerMoneyRecipe(Item result, int count, Item... ingredients) {
        GameRegistry.addShapelessRecipe(new ItemStack(result, count), (Object[]) ingredients);
    }
}
