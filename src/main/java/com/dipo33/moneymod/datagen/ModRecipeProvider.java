package com.dipo33.moneymod.datagen;

import com.dipo33.moneymod.MoneyMod;
import com.dipo33.moneymod.init.ModBlocks;
import com.dipo33.moneymod.init.ModItems;
import com.dipo33.moneymod.item.MoneyItem;
import net.minecraft.block.Blocks;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.IFinishedRecipe;
import net.minecraft.data.RecipeProvider;
import net.minecraft.data.ShapedRecipeBuilder;
import net.minecraft.data.ShapelessRecipeBuilder;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.util.ResourceLocation;

import javax.annotation.ParametersAreNonnullByDefault;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.StringJoiner;
import java.util.function.Consumer;

public class ModRecipeProvider extends RecipeProvider {

    public ModRecipeProvider(DataGenerator generator) {
        super(generator);
    }

    @Override
    @ParametersAreNonnullByDefault
    protected void registerRecipes(Consumer<IFinishedRecipe> consumer) {
        registerCombiningRecipes(consumer);
        registerSplittingRecipes(consumer);

        ShapedRecipeBuilder.shapedRecipe(ModItems.WALLET.get())
            .patternLine(" S ")
            .patternLine("LLL")
            .patternLine(" S ")
            .key('S', Items.STRING)
            .key('L', Items.LEATHER)
            .addCriterion("leather", hasItem(Items.LEATHER))
            .addCriterion("string", hasItem(Items.STRING))
            .build(consumer);

        ShapelessRecipeBuilder.shapelessRecipe(ModItems.CREDIT_CARD.get())
            .addIngredient(Items.GOLD_INGOT)
            .addIngredient(ModItems.EURO_5.get())
            .addIngredient(Items.REDSTONE)
            .addCriterion("gold_ingot", hasItem(Items.GOLD_INGOT))
            .addCriterion("euro5", hasItem(ModItems.EURO_5.get()))
            .addCriterion("redstone", hasItem(Items.REDSTONE))
            .build(consumer);

        ShapedRecipeBuilder.shapedRecipe(ModBlocks.ATM_BLOCK.get())
            .patternLine("QQQ")
            .patternLine("QDQ")
            .patternLine("QHQ")
            .key('Q', Blocks.QUARTZ_BLOCK)
            .key('D', Blocks.DROPPER)
            .key('H', Blocks.HOPPER)
            .addCriterion("quartz", hasItem(Items.QUARTZ))
            .addCriterion("dropper", hasItem(Items.DROPPER))
            .addCriterion("hopper", hasItem(Items.HOPPER))
            .build(consumer);
    }

    private void registerCombiningRecipes(Consumer<IFinishedRecipe> consumer) {
        registerMoneyRecipe(consumer, ModItems.CENT_2.get(), 1, ModItems.CENT_1.get(), ModItems.CENT_1.get());
        registerMoneyRecipe(consumer, ModItems.CENT_5.get(), 1,
            ModItems.CENT_1.get(), ModItems.CENT_1.get(), ModItems.CENT_1.get(), ModItems.CENT_1.get(), ModItems.CENT_1.get());
        registerMoneyRecipe(consumer, ModItems.CENT_5.get(), 1,
            ModItems.CENT_2.get(), ModItems.CENT_2.get(), ModItems.CENT_1.get());
        registerMoneyRecipe(consumer, ModItems.CENT_10.get(), 1, ModItems.CENT_5.get(), ModItems.CENT_5.get());
        registerMoneyRecipe(consumer, ModItems.CENT_10.get(), 1,
            ModItems.CENT_5.get(), ModItems.CENT_2.get(), ModItems.CENT_2.get(), ModItems.CENT_1.get());
        registerMoneyRecipe(consumer, ModItems.CENT_10.get(), 1,
            ModItems.CENT_2.get(), ModItems.CENT_2.get(), ModItems.CENT_2.get(), ModItems.CENT_2.get(), ModItems.CENT_2.get());
        registerMoneyRecipe(consumer, ModItems.CENT_20.get(), 1, ModItems.CENT_10.get(), ModItems.CENT_10.get());
        registerMoneyRecipe(consumer, ModItems.CENT_20.get(), 1,
            ModItems.CENT_10.get(), ModItems.CENT_5.get(), ModItems.CENT_5.get());
        registerMoneyRecipe(consumer, ModItems.CENT_20.get(), 1,
            ModItems.CENT_5.get(), ModItems.CENT_5.get(), ModItems.CENT_5.get(), ModItems.CENT_5.get());
        registerMoneyRecipe(consumer, ModItems.CENT_20.get(), 1,
            ModItems.CENT_10.get(), ModItems.CENT_5.get(), ModItems.CENT_2.get(), ModItems.CENT_2.get(), ModItems.CENT_1.get());
        registerMoneyRecipe(consumer, ModItems.CENT_50.get(), 1,
            ModItems.CENT_10.get(), ModItems.CENT_10.get(), ModItems.CENT_10.get(), ModItems.CENT_10.get(), ModItems.CENT_10.get());
        registerMoneyRecipe(consumer, ModItems.CENT_50.get(), 1,
            ModItems.CENT_20.get(), ModItems.CENT_20.get(), ModItems.CENT_10.get());
        registerMoneyRecipe(consumer, ModItems.EURO_1.get(), 1, ModItems.CENT_50.get(), ModItems.CENT_50.get());
        registerMoneyRecipe(consumer, ModItems.EURO_1.get(), 1,
            ModItems.CENT_50.get(), ModItems.CENT_20.get(), ModItems.CENT_20.get(), ModItems.CENT_10.get());
        registerMoneyRecipe(consumer, ModItems.EURO_1.get(), 1,
            ModItems.CENT_20.get(), ModItems.CENT_20.get(), ModItems.CENT_20.get(), ModItems.CENT_20.get(), ModItems.CENT_20.get());
        registerMoneyRecipe(consumer, ModItems.EURO_2.get(), 1, ModItems.EURO_1.get(), ModItems.EURO_1.get());
        registerMoneyRecipe(consumer, ModItems.EURO_2.get(), 1,
            ModItems.EURO_1.get(), ModItems.CENT_50.get(), ModItems.CENT_50.get());
        registerMoneyRecipe(consumer, ModItems.EURO_2.get(), 1,
            ModItems.CENT_50.get(), ModItems.CENT_50.get(), ModItems.CENT_50.get(), ModItems.CENT_50.get());
        registerMoneyRecipe(consumer, ModItems.EURO_2.get(), 1,
            ModItems.EURO_1.get(), ModItems.CENT_50.get(), ModItems.CENT_20.get(), ModItems.CENT_20.get(), ModItems.CENT_10.get());
        registerMoneyRecipe(consumer, ModItems.EURO_5.get(), 1,
            ModItems.EURO_1.get(), ModItems.EURO_1.get(), ModItems.EURO_1.get(), ModItems.EURO_1.get(), ModItems.EURO_1.get());
        registerMoneyRecipe(consumer, ModItems.EURO_5.get(), 1,
            ModItems.EURO_2.get(), ModItems.EURO_2.get(), ModItems.EURO_1.get());
        registerMoneyRecipe(consumer, ModItems.EURO_10.get(), 1, ModItems.EURO_5.get(), ModItems.EURO_5.get());
        registerMoneyRecipe(consumer, ModItems.EURO_10.get(), 1,
            ModItems.EURO_5.get(), ModItems.EURO_2.get(), ModItems.EURO_2.get(), ModItems.EURO_1.get());
        registerMoneyRecipe(consumer, ModItems.EURO_10.get(), 1,
            ModItems.EURO_2.get(), ModItems.EURO_2.get(), ModItems.EURO_2.get(), ModItems.EURO_2.get(), ModItems.EURO_2.get());
        registerMoneyRecipe(consumer, ModItems.EURO_20.get(), 1, ModItems.EURO_10.get(), ModItems.EURO_10.get());
        registerMoneyRecipe(consumer, ModItems.EURO_20.get(), 1,
            ModItems.EURO_10.get(), ModItems.EURO_5.get(), ModItems.EURO_5.get());
        registerMoneyRecipe(consumer, ModItems.EURO_20.get(), 1,
            ModItems.EURO_5.get(), ModItems.EURO_5.get(), ModItems.EURO_5.get(), ModItems.EURO_5.get());
        registerMoneyRecipe(consumer, ModItems.EURO_20.get(), 1,
            ModItems.EURO_10.get(), ModItems.EURO_5.get(), ModItems.EURO_2.get(), ModItems.EURO_2.get(), ModItems.EURO_1.get());
        registerMoneyRecipe(consumer, ModItems.EURO_50.get(), 1,
            ModItems.EURO_10.get(), ModItems.EURO_10.get(), ModItems.EURO_10.get(), ModItems.EURO_10.get(), ModItems.EURO_10.get());
        registerMoneyRecipe(consumer, ModItems.EURO_50.get(), 1,
            ModItems.EURO_20.get(), ModItems.EURO_20.get(), ModItems.EURO_10.get());
        registerMoneyRecipe(consumer, ModItems.EURO_100.get(), 1, ModItems.EURO_50.get(), ModItems.EURO_50.get());
        registerMoneyRecipe(consumer, ModItems.EURO_100.get(), 1,
            ModItems.EURO_50.get(), ModItems.EURO_20.get(), ModItems.EURO_20.get(), ModItems.EURO_10.get());
        registerMoneyRecipe(consumer, ModItems.EURO_100.get(), 1,
            ModItems.EURO_20.get(), ModItems.EURO_20.get(), ModItems.EURO_20.get(), ModItems.EURO_20.get(), ModItems.EURO_20.get());
        registerMoneyRecipe(consumer, ModItems.EURO_200.get(), 1, ModItems.EURO_100.get(), ModItems.EURO_100.get());
        registerMoneyRecipe(consumer, ModItems.EURO_200.get(), 1,
            ModItems.EURO_100.get(), ModItems.EURO_50.get(), ModItems.EURO_50.get());
        registerMoneyRecipe(consumer, ModItems.EURO_200.get(), 1,
            ModItems.EURO_50.get(), ModItems.EURO_50.get(), ModItems.EURO_50.get(), ModItems.EURO_50.get());
        registerMoneyRecipe(consumer, ModItems.EURO_200.get(), 1,
            ModItems.EURO_100.get(), ModItems.EURO_50.get(), ModItems.EURO_20.get(), ModItems.EURO_20.get(), ModItems.EURO_10.get());
        registerMoneyRecipe(consumer, ModItems.EURO_500.get(), 1,
            ModItems.EURO_100.get(), ModItems.EURO_100.get(), ModItems.EURO_100.get(), ModItems.EURO_100.get(), ModItems.EURO_100.get());
        registerMoneyRecipe(consumer, ModItems.EURO_500.get(), 1,
            ModItems.EURO_200.get(), ModItems.EURO_200.get(), ModItems.EURO_100.get());
    }

    private void registerSplittingRecipes(Consumer<IFinishedRecipe> consumer) {
        registerMoneyRecipe(consumer, ModItems.CENT_1.get(), 2, ModItems.CENT_2.get());
        registerMoneyRecipe(consumer, ModItems.CENT_1.get(), 5, ModItems.CENT_5.get());
        registerMoneyRecipe(consumer, ModItems.CENT_5.get(), 2, ModItems.CENT_10.get());
        registerMoneyRecipe(consumer, ModItems.CENT_10.get(), 2, ModItems.CENT_20.get());
        registerMoneyRecipe(consumer, ModItems.CENT_10.get(), 5, ModItems.CENT_50.get());
        registerMoneyRecipe(consumer, ModItems.CENT_50.get(), 2, ModItems.EURO_1.get());
        registerMoneyRecipe(consumer, ModItems.EURO_1.get(), 2, ModItems.EURO_2.get());
        registerMoneyRecipe(consumer, ModItems.EURO_1.get(), 5, ModItems.EURO_5.get());
        registerMoneyRecipe(consumer, ModItems.EURO_5.get(), 2, ModItems.EURO_10.get());
        registerMoneyRecipe(consumer, ModItems.EURO_10.get(), 2, ModItems.EURO_20.get());
        registerMoneyRecipe(consumer, ModItems.EURO_10.get(), 5, ModItems.EURO_50.get());
        registerMoneyRecipe(consumer, ModItems.EURO_50.get(), 2, ModItems.EURO_100.get());
        registerMoneyRecipe(consumer, ModItems.EURO_100.get(), 2, ModItems.EURO_200.get());
        registerMoneyRecipe(consumer, ModItems.EURO_100.get(), 5, ModItems.EURO_500.get());
    }

    private void registerMoneyRecipe(Consumer<IFinishedRecipe> consumer, Item result, int count, Item... ingredients) {
        Map<Item, Integer> amounts = new LinkedHashMap<>();
        for (Item ingredient : ingredients) {
            amounts.merge(ingredient, 1, Integer::sum);
        }

        String resultName = Objects.requireNonNull(result.getRegistryName()).getPath();
        ShapelessRecipeBuilder builder = ShapelessRecipeBuilder.shapelessRecipe(result, count)
            .setGroup(MoneyMod.MOD_ID + ":" + resultName);
        StringJoiner name = new StringJoiner("_", resultName + "_", "");
        amounts.forEach((ingredient, amount) -> {
            int cents = ((MoneyItem) ingredient).getValue();
            String value = cents < 100 ? Integer.toString(cents) : Integer.toString(cents / 100);
            builder.addIngredient(ingredient, amount)
                .addCriterion(Objects.requireNonNull(ingredient.getRegistryName()).getPath(), hasItem(ingredient));
            name.add(amount > 1 ? amount + "x" + value : value);
        });
        builder.build(consumer, new ResourceLocation(MoneyMod.MOD_ID, name.toString()));
    }
}
