package com.dipo33.moneymod.datagen;

import com.dipo33.moneymod.MoneyMod;
import com.dipo33.moneymod.init.ModItems;
import net.minecraft.data.DataGenerator;
import net.minecraftforge.client.model.generators.ExistingFileHelper;
import net.minecraftforge.client.model.generators.ItemModelProvider;
import net.minecraftforge.client.model.generators.ModelBuilder.Perspective;

import java.util.Objects;

public class ModItemModelProvider extends ItemModelProvider {

    public ModItemModelProvider(DataGenerator generator, ExistingFileHelper existingFileHelper) {
        super(generator, MoneyMod.MOD_ID, existingFileHelper);
    }

    @Override
    protected void registerModels() {
        ModItems.ITEMS.getEntries().forEach(item -> flatItem(Objects.requireNonNull(item.get().getRegistryName()).getPath()));
        atm();
    }

    private void flatItem(String name) {
        withExistingParent(name, mcLoc("item/generated")).texture("layer0", modLoc("item/" + name));
    }

    private void atm() {
        withExistingParent("atm", modLoc("block/atm")).transforms()
            .transform(Perspective.GUI).rotation(30, 225, 0).scale(0.625F).end()
            .transform(Perspective.GROUND).translation(0, 3, 0).scale(0.25F).end()
            .transform(Perspective.HEAD).rotation(0, 180, 0).scale(1).end()
            .transform(Perspective.FIXED).rotation(0, 180, 0).scale(0.5F).end()
            .transform(Perspective.THIRDPERSON_RIGHT).rotation(75, 45, 0).translation(0, 2.5F, 0).scale(0.375F).end()
            .transform(Perspective.FIRSTPERSON_RIGHT).rotation(0, 45, 0).scale(0.4F).end();
    }
}
