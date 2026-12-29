package com.dipo33.moneymod.init;

import cpw.mods.fml.common.registry.GameRegistry;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;

public class ModRecipes {

    public static void registerRecipes() {

        // Un-Crafting
        GameRegistry.addShapelessRecipe(new ItemStack(ModItems.CENT_1, 2), ModItems.CENT_2);
        GameRegistry.addShapelessRecipe(new ItemStack(ModItems.CENT_1, 5), ModItems.CENT_5);
        GameRegistry.addShapelessRecipe(new ItemStack(ModItems.CENT_5, 2), ModItems.CENT_10);
        GameRegistry.addShapelessRecipe(new ItemStack(ModItems.CENT_10, 2), ModItems.CENT_20);
        GameRegistry.addShapelessRecipe(new ItemStack(ModItems.CENT_10, 5), ModItems.CENT_50);
        GameRegistry.addShapelessRecipe(new ItemStack(ModItems.CENT_50, 2), ModItems.EURO_1);
        GameRegistry.addShapelessRecipe(new ItemStack(ModItems.EURO_1, 2), ModItems.EURO_2);
        GameRegistry.addShapelessRecipe(new ItemStack(ModItems.EURO_1, 5), ModItems.EURO_5);
        GameRegistry.addShapelessRecipe(new ItemStack(ModItems.EURO_5, 2), ModItems.EURO_10);
        GameRegistry.addShapelessRecipe(new ItemStack(ModItems.EURO_10, 2), ModItems.EURO_20);
        GameRegistry.addShapelessRecipe(new ItemStack(ModItems.EURO_10, 5), ModItems.EURO_50);
        GameRegistry.addShapelessRecipe(new ItemStack(ModItems.EURO_50, 2), ModItems.EURO_100);
        GameRegistry.addShapelessRecipe(new ItemStack(ModItems.EURO_100, 2), ModItems.EURO_200);
        GameRegistry.addShapelessRecipe(new ItemStack(ModItems.EURO_100, 5), ModItems.EURO_500);

        // Crafting

        //Cent 2
        GameRegistry.addShapelessRecipe(new ItemStack(ModItems.CENT_2, 1), ModItems.CENT_1, ModItems.CENT_1);

        // Cent 5
        GameRegistry.addShapelessRecipe(new ItemStack(ModItems.CENT_5, 1), ModItems.CENT_1, ModItems.CENT_1, ModItems.CENT_1, ModItems.CENT_1, ModItems.CENT_1);
        GameRegistry.addShapelessRecipe(new ItemStack(ModItems.CENT_5, 1), ModItems.CENT_1, ModItems.CENT_2, ModItems.CENT_2);

        // Cent 10
        GameRegistry.addShapelessRecipe(new ItemStack(ModItems.CENT_10, 1), ModItems.CENT_5, ModItems.CENT_5);
        GameRegistry.addShapelessRecipe(new ItemStack(ModItems.CENT_10, 1), ModItems.CENT_5, ModItems.CENT_2, ModItems.CENT_2, ModItems.CENT_1);
        GameRegistry.addShapelessRecipe(new ItemStack(ModItems.CENT_10, 1), ModItems.CENT_2, ModItems.CENT_2, ModItems.CENT_2, ModItems.CENT_2, ModItems.CENT_2);

        // Cent 20
        GameRegistry.addShapelessRecipe(new ItemStack(ModItems.CENT_20, 1), ModItems.CENT_10, ModItems.CENT_10);
        GameRegistry.addShapelessRecipe(new ItemStack(ModItems.CENT_20, 1), ModItems.CENT_10, ModItems.CENT_5, ModItems.CENT_5);
        GameRegistry.addShapelessRecipe(new ItemStack(ModItems.CENT_20, 1), ModItems.CENT_5, ModItems.CENT_5, ModItems.CENT_5, ModItems.CENT_5);

        // Cent 50
        GameRegistry.addShapelessRecipe(new ItemStack(ModItems.CENT_50, 1), ModItems.CENT_10, ModItems.CENT_10, ModItems.CENT_10, ModItems.CENT_10, ModItems.CENT_10);
        GameRegistry.addShapelessRecipe(new ItemStack(ModItems.CENT_50, 1), ModItems.CENT_20, ModItems.CENT_20, ModItems.CENT_10);

        // Euro 1
        GameRegistry.addShapelessRecipe(new ItemStack(ModItems.EURO_1, 1), ModItems.CENT_50, ModItems.CENT_50);
        GameRegistry.addShapelessRecipe(new ItemStack(ModItems.EURO_1, 1), ModItems.CENT_50, ModItems.CENT_20, ModItems.CENT_20, ModItems.CENT_10);
        GameRegistry.addShapelessRecipe(new ItemStack(ModItems.EURO_1, 1), ModItems.CENT_20, ModItems.CENT_20, ModItems.CENT_20, ModItems.CENT_20, ModItems.CENT_20);

        // Euro 2
        GameRegistry.addShapelessRecipe(new ItemStack(ModItems.EURO_2, 1), ModItems.EURO_1, ModItems.EURO_1);
        GameRegistry.addShapelessRecipe(new ItemStack(ModItems.EURO_2, 1), ModItems.EURO_1, ModItems.CENT_50, ModItems.CENT_50);
        GameRegistry.addShapelessRecipe(new ItemStack(ModItems.EURO_2, 1), ModItems.CENT_50, ModItems.CENT_50, ModItems.CENT_50, ModItems.CENT_50);

        // Euro 5
        GameRegistry.addShapelessRecipe(new ItemStack(ModItems.EURO_5, 1), ModItems.EURO_1, ModItems.EURO_1, ModItems.EURO_1, ModItems.EURO_1, ModItems.EURO_1);
        GameRegistry.addShapelessRecipe(new ItemStack(ModItems.EURO_5, 1), ModItems.EURO_2, ModItems.EURO_2, ModItems.EURO_1);

        // Euro 10
        GameRegistry.addShapelessRecipe(new ItemStack(ModItems.EURO_10, 1), ModItems.EURO_5, ModItems.EURO_5);
        GameRegistry.addShapelessRecipe(new ItemStack(ModItems.EURO_10, 1), ModItems.EURO_5, ModItems.EURO_2, ModItems.EURO_2, ModItems.EURO_1);
        GameRegistry.addShapelessRecipe(new ItemStack(ModItems.EURO_10, 1), ModItems.EURO_2, ModItems.EURO_2, ModItems.EURO_2, ModItems.EURO_2, ModItems.EURO_2);

        // Euro 20
        GameRegistry.addShapelessRecipe(new ItemStack(ModItems.EURO_20, 1), ModItems.EURO_10, ModItems.EURO_10);
        GameRegistry.addShapelessRecipe(new ItemStack(ModItems.EURO_20, 1), ModItems.EURO_10, ModItems.EURO_5, ModItems.EURO_5);
        GameRegistry.addShapelessRecipe(new ItemStack(ModItems.EURO_20, 1), ModItems.EURO_5, ModItems.EURO_5, ModItems.EURO_5, ModItems.EURO_5);

        // Euro 50
        GameRegistry.addShapelessRecipe(new ItemStack(ModItems.EURO_50, 1), ModItems.EURO_10, ModItems.EURO_10, ModItems.EURO_10, ModItems.EURO_10, ModItems.EURO_10);
        GameRegistry.addShapelessRecipe(new ItemStack(ModItems.EURO_50, 1), ModItems.EURO_20, ModItems.EURO_20, ModItems.EURO_10);

        // Euro 100
        GameRegistry.addShapelessRecipe(new ItemStack(ModItems.EURO_100, 1), ModItems.EURO_50, ModItems.EURO_50);
        GameRegistry.addShapelessRecipe(new ItemStack(ModItems.EURO_100, 1), ModItems.EURO_50, ModItems.EURO_20, ModItems.EURO_20, ModItems.EURO_10);
        GameRegistry.addShapelessRecipe(new ItemStack(ModItems.EURO_100, 1), ModItems.EURO_20, ModItems.EURO_20, ModItems.EURO_20, ModItems.EURO_20, ModItems.EURO_20);

        // Euro 200
        GameRegistry.addShapelessRecipe(new ItemStack(ModItems.EURO_200, 1), ModItems.EURO_100, ModItems.EURO_100);
        GameRegistry.addShapelessRecipe(new ItemStack(ModItems.EURO_200, 1), ModItems.EURO_100, ModItems.EURO_50, ModItems.EURO_50);
        GameRegistry.addShapelessRecipe(new ItemStack(ModItems.EURO_200, 1), ModItems.EURO_50, ModItems.EURO_50, ModItems.EURO_50, ModItems.EURO_50);

        // Euro 500
        GameRegistry.addShapelessRecipe(new ItemStack(ModItems.EURO_500, 1), ModItems.EURO_100, ModItems.EURO_100, ModItems.EURO_100, ModItems.EURO_100, ModItems.EURO_100);
        GameRegistry.addShapelessRecipe(new ItemStack(ModItems.EURO_500, 1), ModItems.EURO_200, ModItems.EURO_200, ModItems.EURO_100);

        // Wallet
        GameRegistry.addShapedRecipe(new ItemStack(ModItems.WALLET), " S ", "LLL", " S ", 'S', Items.string, 'L', Items.leather);
        GameRegistry.addShapedRecipe(new ItemStack(ModBlocks.atm), "QQQ", "QDQ", "QHQ", 'Q', Blocks.quartz_block, 'D', Blocks.dropper, 'H', Blocks.hopper);
        GameRegistry.addShapelessRecipe(new ItemStack(ModItems.CREDIT_CARD), Items.gold_ingot, ModItems.EURO_5, Items.redstone);
    }
}