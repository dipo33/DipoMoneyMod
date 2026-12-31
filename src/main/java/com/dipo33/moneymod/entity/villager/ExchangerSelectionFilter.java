package com.dipo33.moneymod.entity.villager;

import net.minecraft.util.ResourceLocation;
import net.minecraft.util.registry.RegistryNamespaced;
import net.minecraftforge.fml.common.ObfuscationReflectionHelper;
import net.minecraftforge.fml.common.registry.VillagerRegistry;
import net.minecraftforge.fml.common.registry.VillagerRegistry.VillagerProfession;

import javax.annotation.Nullable;
import java.util.Iterator;
import java.util.Random;
import java.util.Set;

/**
 * Keeps the exchanger out of the professions that new villagers randomly get, while it stays registered.
 * <p>
 * Forge picks from all registered professions, so the registry view used by {@link VillagerRegistry} is wrapped.
 */
public class ExchangerSelectionFilter extends RegistryNamespaced<ResourceLocation, VillagerProfession> {

    private static final String REGISTRY_FIELD = "REGISTRY";

    private final RegistryNamespaced<ResourceLocation, VillagerProfession> registry;

    private ExchangerSelectionFilter(RegistryNamespaced<ResourceLocation, VillagerProfession> registry) {
        this.registry = registry;
    }

    public static void install() {
        final VillagerRegistry villagerRegistry = VillagerRegistry.instance();
        final RegistryNamespaced<ResourceLocation, VillagerProfession> registry =
            ObfuscationReflectionHelper.getPrivateValue(VillagerRegistry.class, villagerRegistry, REGISTRY_FIELD);
        ObfuscationReflectionHelper.setPrivateValue(VillagerRegistry.class, villagerRegistry, new ExchangerSelectionFilter(registry), REGISTRY_FIELD);
    }

    @Override
    @Nullable
    public VillagerProfession getRandomObject(Random random) {
        VillagerProfession profession;
        do {
            profession = registry.getRandomObject(random);
        } while (profession == ModVillagerTrades.EXCHANGER);
        return profession;
    }

    @Override
    public void register(int id, ResourceLocation key, VillagerProfession value) {
        registry.register(id, key, value);
    }

    @Override
    public void putObject(ResourceLocation key, VillagerProfession value) {
        registry.putObject(key, value);
    }

    @Override
    @Nullable
    public VillagerProfession getObject(@Nullable ResourceLocation name) {
        return registry.getObject(name);
    }

    @Override
    @Nullable
    public VillagerProfession getObjectById(int id) {
        return registry.getObjectById(id);
    }

    @Override
    public int getIDForObject(@Nullable VillagerProfession value) {
        return registry.getIDForObject(value);
    }

    @Override
    @Nullable
    public ResourceLocation getNameForObject(VillagerProfession value) {
        return registry.getNameForObject(value);
    }

    @Override
    public boolean containsKey(ResourceLocation key) {
        return registry.containsKey(key);
    }

    @Override
    public Set<ResourceLocation> getKeys() {
        return registry.getKeys();
    }

    @Override
    public Iterator<VillagerProfession> iterator() {
        return registry.iterator();
    }
}
