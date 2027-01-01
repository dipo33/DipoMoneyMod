package com.dipo33.moneymod.datagen;

import com.dipo33.moneymod.MoneyMod;
import com.dipo33.moneymod.init.ModBlocks;
import net.minecraft.data.DataGenerator;
import net.minecraftforge.client.model.generators.BlockStateProvider;
import net.minecraftforge.client.model.generators.ExistingFileHelper;

public class ModBlockStateProvider extends BlockStateProvider {

    public ModBlockStateProvider(DataGenerator generator, ExistingFileHelper existingFileHelper) {
        super(generator, MoneyMod.MOD_ID, existingFileHelper);
    }

    @Override
    protected void registerStatesAndModels() {
        horizontalBlock(ModBlocks.ATM_BLOCK.get(), models().getExistingFile(modLoc("block/atm")));
    }
}
