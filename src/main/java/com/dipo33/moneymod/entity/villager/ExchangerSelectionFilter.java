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
public class ExchangerSelectionFilter extends RegistryNamespaced<VillagerProfession> {

    private static final String REGISTRY_FIELD = "REGISTRY";

    private final RegistryNamespaced<VillagerProfession> registry;

    private ExchangerSelectionFilter(RegistryNamespaced<VillagerProfession> registry) {
        this.registry = registry;
    }

    public static void install() {
        final VillagerRegistry villagerRegistry = VillagerRegistry.instance();
        final RegistryNamespaced<VillagerProfession> registry =
            ObfuscationReflectionHelper.getPrivateValue(VillagerRegistry.class, villagerRegistry, REGISTRY_FIELD);
        ObfuscationReflectionHelper.setPrivateValue(VillagerRegistry.class, villagerRegistry, new ExchangerSelectionFilter(registry), REGISTRY_FIELD);
    }

    @Override
    @Nullable
    public VillagerProfession getRandom(Random random) {
        VillagerProfession profession;
        do {
            profession = registry.getRandom(random);
        } while (profession == ModVillagerTrades.EXCHANGER);
        return profession;
    }

    @Override
    public void register(int id, ResourceLocation key, VillagerProfession value) {
        registry.register(id, key, value);
    }

    @Override
    public void put(ResourceLocation key, VillagerProfession value) {
        registry.put(key, value);
    }

    @Override
    @Nullable
    public VillagerProfession get(@Nullable ResourceLocation key) {
        return registry.get(key);
    }

    @Override
    @Nullable
    public VillagerProfession get(int id) {
        return registry.get(id);
    }

    @Override
    @Nullable
    public VillagerProfession func_212608_b(@Nullable ResourceLocation key) {
        return registry.func_212608_b(key);
    }

    @Override
    public int getId(@Nullable VillagerProfession value) {
        return registry.getId(value);
    }

    @Override
    @Nullable
    public ResourceLocation getKey(VillagerProfession value) {
        return registry.getKey(value);
    }

    @Override
    @Nullable
    public ResourceLocation func_212609_b() {
        return registry.func_212609_b();
    }

    @Override
    public boolean func_212607_c(ResourceLocation key) {
        return registry.func_212607_c(key);
    }

    @Override
    public boolean isEmpty() {
        return registry.isEmpty();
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
