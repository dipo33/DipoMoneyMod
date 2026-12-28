package com.dipo33.moneymod.datagen;

import com.dipo33.moneymod.init.ModBlocks;
import net.minecraft.data.DataGenerator;

public class ModLootTableProvider extends BaseLootTableProvider {

    public ModLootTableProvider(DataGenerator dataGeneratorIn) {
        super(dataGeneratorIn);
    }

    @Override
    protected void addTables() {
        lootTables.put(ModBlocks.ATM_BLOCK.get(), createStandardBlockTable("ATM", ModBlocks.ATM_BLOCK.get()));
    }
}
