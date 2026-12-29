package com.dipo33.moneymod.init;

import cpw.mods.fml.common.registry.GameRegistry;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;

public class ModRecipes {

    public static void registerRecipes() {

        // Un-Crafting
        GameRegistry.addShapelessRecipe(new ItemStack(ModItems.cent1, 2), ModItems.cent2);
        GameRegistry.addShapelessRecipe(new ItemStack(ModItems.cent1, 5), ModItems.cent5);
        GameRegistry.addShapelessRecipe(new ItemStack(ModItems.cent5, 2), ModItems.cent10);
        GameRegistry.addShapelessRecipe(new ItemStack(ModItems.cent10, 2), ModItems.cent20);
        GameRegistry.addShapelessRecipe(new ItemStack(ModItems.cent10, 5), ModItems.cent50);
        GameRegistry.addShapelessRecipe(new ItemStack(ModItems.cent50, 2), ModItems.euro1);
        GameRegistry.addShapelessRecipe(new ItemStack(ModItems.euro1, 2), ModItems.euro2);
        GameRegistry.addShapelessRecipe(new ItemStack(ModItems.euro1, 5), ModItems.euro5);
        GameRegistry.addShapelessRecipe(new ItemStack(ModItems.euro5, 2), ModItems.euro10);
        GameRegistry.addShapelessRecipe(new ItemStack(ModItems.euro10, 2), ModItems.euro20);
        GameRegistry.addShapelessRecipe(new ItemStack(ModItems.euro10, 5), ModItems.euro50);
        GameRegistry.addShapelessRecipe(new ItemStack(ModItems.euro50, 2), ModItems.euro100);
        GameRegistry.addShapelessRecipe(new ItemStack(ModItems.euro100, 2), ModItems.euro200);
        GameRegistry.addShapelessRecipe(new ItemStack(ModItems.euro100, 5), ModItems.euro500);

        // Crafting

        //Cent 2
        GameRegistry.addShapelessRecipe(new ItemStack(ModItems.cent2, 1), ModItems.cent1, ModItems.cent1);

        // Cent 5
        GameRegistry.addShapelessRecipe(new ItemStack(ModItems.cent5, 1), ModItems.cent1, ModItems.cent1, ModItems.cent1, ModItems.cent1, ModItems.cent1);
        GameRegistry.addShapelessRecipe(new ItemStack(ModItems.cent5, 1), ModItems.cent1, ModItems.cent2, ModItems.cent2);

        // Cent 10
        GameRegistry.addShapelessRecipe(new ItemStack(ModItems.cent10, 1), ModItems.cent5, ModItems.cent5);
        GameRegistry.addShapelessRecipe(new ItemStack(ModItems.cent10, 1), ModItems.cent5, ModItems.cent2, ModItems.cent2, ModItems.cent1);
        GameRegistry.addShapelessRecipe(new ItemStack(ModItems.cent10, 1), ModItems.cent2, ModItems.cent2, ModItems.cent2, ModItems.cent2, ModItems.cent2);

        // Cent 20
        GameRegistry.addShapelessRecipe(new ItemStack(ModItems.cent20, 1), ModItems.cent10, ModItems.cent10);
        GameRegistry.addShapelessRecipe(new ItemStack(ModItems.cent20, 1), ModItems.cent10, ModItems.cent5, ModItems.cent5);
        GameRegistry.addShapelessRecipe(new ItemStack(ModItems.cent20, 1), ModItems.cent5, ModItems.cent5, ModItems.cent5, ModItems.cent5);

        // Cent 50
        GameRegistry.addShapelessRecipe(new ItemStack(ModItems.cent50, 1), ModItems.cent10, ModItems.cent10, ModItems.cent10, ModItems.cent10, ModItems.cent10);
        GameRegistry.addShapelessRecipe(new ItemStack(ModItems.cent50, 1), ModItems.cent20, ModItems.cent20, ModItems.cent10);

        // Euro 1
        GameRegistry.addShapelessRecipe(new ItemStack(ModItems.euro1, 1), ModItems.cent50, ModItems.cent50);
        GameRegistry.addShapelessRecipe(new ItemStack(ModItems.euro1, 1), ModItems.cent50, ModItems.cent20, ModItems.cent20, ModItems.cent10);
        GameRegistry.addShapelessRecipe(new ItemStack(ModItems.euro1, 1), ModItems.cent20, ModItems.cent20, ModItems.cent20, ModItems.cent20, ModItems.cent20);

        // Euro 2
        GameRegistry.addShapelessRecipe(new ItemStack(ModItems.euro2, 1), ModItems.euro1, ModItems.euro1);
        GameRegistry.addShapelessRecipe(new ItemStack(ModItems.euro2, 1), ModItems.euro1, ModItems.cent50, ModItems.cent50);
        GameRegistry.addShapelessRecipe(new ItemStack(ModItems.euro2, 1), ModItems.cent50, ModItems.cent50, ModItems.cent50, ModItems.cent50);

        // Euro 5
        GameRegistry.addShapelessRecipe(new ItemStack(ModItems.euro5, 1), ModItems.euro1, ModItems.euro1, ModItems.euro1, ModItems.euro1, ModItems.euro1);
        GameRegistry.addShapelessRecipe(new ItemStack(ModItems.euro5, 1), ModItems.euro2, ModItems.euro2, ModItems.euro1);

        // Euro 10
        GameRegistry.addShapelessRecipe(new ItemStack(ModItems.euro10, 1), ModItems.euro5, ModItems.euro5);
        GameRegistry.addShapelessRecipe(new ItemStack(ModItems.euro10, 1), ModItems.euro5, ModItems.euro2, ModItems.euro2, ModItems.euro1);
        GameRegistry.addShapelessRecipe(new ItemStack(ModItems.euro10, 1), ModItems.euro2, ModItems.euro2, ModItems.euro2, ModItems.euro2, ModItems.euro2);

        // Euro 20
        GameRegistry.addShapelessRecipe(new ItemStack(ModItems.euro20, 1), ModItems.euro10, ModItems.euro10);
        GameRegistry.addShapelessRecipe(new ItemStack(ModItems.euro20, 1), ModItems.euro10, ModItems.euro5, ModItems.euro5);
        GameRegistry.addShapelessRecipe(new ItemStack(ModItems.euro20, 1), ModItems.euro5, ModItems.euro5, ModItems.euro5, ModItems.euro5);

        // Euro 50
        GameRegistry.addShapelessRecipe(new ItemStack(ModItems.euro50, 1), ModItems.euro10, ModItems.euro10, ModItems.euro10, ModItems.euro10, ModItems.euro10);
        GameRegistry.addShapelessRecipe(new ItemStack(ModItems.euro50, 1), ModItems.euro20, ModItems.euro20, ModItems.euro10);

        // Euro 100
        GameRegistry.addShapelessRecipe(new ItemStack(ModItems.euro100, 1), ModItems.euro50, ModItems.euro50);
        GameRegistry.addShapelessRecipe(new ItemStack(ModItems.euro100, 1), ModItems.euro50, ModItems.euro20, ModItems.euro20, ModItems.euro10);
        GameRegistry.addShapelessRecipe(new ItemStack(ModItems.euro100, 1), ModItems.euro20, ModItems.euro20, ModItems.euro20, ModItems.euro20, ModItems.euro20);

        // Euro 200
        GameRegistry.addShapelessRecipe(new ItemStack(ModItems.euro200, 1), ModItems.euro100, ModItems.euro100);
        GameRegistry.addShapelessRecipe(new ItemStack(ModItems.euro200, 1), ModItems.euro100, ModItems.euro50, ModItems.euro50);
        GameRegistry.addShapelessRecipe(new ItemStack(ModItems.euro200, 1), ModItems.euro50, ModItems.euro50, ModItems.euro50, ModItems.euro50);

        // Euro 500
        GameRegistry.addShapelessRecipe(new ItemStack(ModItems.euro500, 1), ModItems.euro100, ModItems.euro100, ModItems.euro100, ModItems.euro100, ModItems.euro100);
        GameRegistry.addShapelessRecipe(new ItemStack(ModItems.euro500, 1), ModItems.euro200, ModItems.euro200, ModItems.euro100);

        // Wallet
        GameRegistry.addShapedRecipe(new ItemStack(ModItems.wallet), " S ", "LLL", " S ", 'S', Items.string, 'L', Items.leather);
        GameRegistry.addShapedRecipe(new ItemStack(ModBlocks.atm), "QQQ", "QDQ", "QHQ", 'Q', Blocks.quartz_block, 'D', Blocks.dropper, 'H', Blocks.hopper);
        GameRegistry.addShapelessRecipe(new ItemStack(ModItems.creditCard), Items.gold_ingot, ModItems.euro5, Items.redstone);
    }
}