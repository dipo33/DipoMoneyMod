package com.dipo33.moneymod.config;

import com.dipo33.moneymod.MoneyMod;
import net.minecraft.entity.EntityType;
import net.minecraft.util.Tuple;
import net.minecraftforge.common.ForgeConfigSpec;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import org.apache.commons.lang3.tuple.Pair;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

@Mod.EventBusSubscriber(modid = MoneyMod.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class MoneyConfig {

    private static final Logger LOGGER = LogManager.getLogger();

    public static final CommonConfig COMMON;
    public static final ForgeConfigSpec COMMON_SPEC;
    public static boolean doMobsDropMoney;
    public static boolean allowExchanger;
    public static int emeraldValue;
    public static int goldValue;
    public static Map<EntityType<?>, Tuple<Integer, Integer>> ENTITIES;
    public static Map<EntityType<?>, Map<Integer, Tuple<Integer, Integer>>> SLIMES;
    public static Tuple<Integer, Integer> dogDrop;

    static {
        ENTITIES = new HashMap<>();
        SLIMES = new HashMap<>();
        ENTITIES.put(EntityType.BAT, new Tuple<>(0, 0));
        ENTITIES.put(EntityType.BEE, new Tuple<>(0, 0));
        ENTITIES.put(EntityType.BLAZE, new Tuple<>(20, 50));
        ENTITIES.put(EntityType.CAT, new Tuple<>(0, 0));
        ENTITIES.put(EntityType.CAVE_SPIDER, new Tuple<>(5, 10));
        ENTITIES.put(EntityType.CHICKEN, new Tuple<>(0, 0));
        ENTITIES.put(EntityType.COD, new Tuple<>(0, 0));
        ENTITIES.put(EntityType.COW, new Tuple<>(0, 0));
        ENTITIES.put(EntityType.CREEPER, new Tuple<>(10, 20));
        ENTITIES.put(EntityType.DONKEY, new Tuple<>(0, 0));
        ENTITIES.put(EntityType.DOLPHIN, new Tuple<>(0, 0));
        ENTITIES.put(EntityType.DROWNED, new Tuple<>(1, 10));
        ENTITIES.put(EntityType.ELDER_GUARDIAN, new Tuple<>(1000, 3000));
        ENTITIES.put(EntityType.ENDER_DRAGON, new Tuple<>(10000, 20000));
        ENTITIES.put(EntityType.ENDERMAN, new Tuple<>(15, 40));
        ENTITIES.put(EntityType.ENDERMITE, new Tuple<>(10, 50));
        ENTITIES.put(EntityType.EVOKER, new Tuple<>(300, 1000));
        ENTITIES.put(EntityType.FOX, new Tuple<>(0, 0));
        ENTITIES.put(EntityType.GHAST, new Tuple<>(50, 100));
        ENTITIES.put(EntityType.GIANT, new Tuple<>(0, 0));
        ENTITIES.put(EntityType.GUARDIAN, new Tuple<>(15, 30));
        ENTITIES.put(EntityType.HORSE, new Tuple<>(0, 0));
        ENTITIES.put(EntityType.HUSK, new Tuple<>(1, 10));
        ENTITIES.put(EntityType.ILLUSIONER, new Tuple<>(0, 0));
        ENTITIES.put(EntityType.LLAMA, new Tuple<>(0, 0));
        ENTITIES.put(EntityType.MULE, new Tuple<>(0, 0));
        ENTITIES.put(EntityType.MOOSHROOM, new Tuple<>(0, 0));
        ENTITIES.put(EntityType.OCELOT, new Tuple<>(0, 0));
        ENTITIES.put(EntityType.PANDA, new Tuple<>(0, 0));
        ENTITIES.put(EntityType.PARROT, new Tuple<>(0, 0));
        ENTITIES.put(EntityType.PIG, new Tuple<>(0, 0));
        ENTITIES.put(EntityType.PUFFERFISH, new Tuple<>(0, 0));
        ENTITIES.put(EntityType.POLAR_BEAR, new Tuple<>(0, 0));
        ENTITIES.put(EntityType.RABBIT, new Tuple<>(0, 0));
        ENTITIES.put(EntityType.SALMON, new Tuple<>(0, 0));
        ENTITIES.put(EntityType.SHEEP, new Tuple<>(0, 0));
        ENTITIES.put(EntityType.SHULKER, new Tuple<>(10, 50));
        ENTITIES.put(EntityType.SILVERFISH, new Tuple<>(1, 10));
        ENTITIES.put(EntityType.SKELETON, new Tuple<>(5, 15));
        ENTITIES.put(EntityType.SKELETON_HORSE, new Tuple<>(30, 60));
        ENTITIES.put(EntityType.SNOW_GOLEM, new Tuple<>(0, 0));
        ENTITIES.put(EntityType.SPIDER, new Tuple<>(5, 15));
        ENTITIES.put(EntityType.SQUID, new Tuple<>(0, 0));
        ENTITIES.put(EntityType.STRAY, new Tuple<>(10, 20));
        ENTITIES.put(EntityType.TRADER_LLAMA, new Tuple<>(0, 0));
        ENTITIES.put(EntityType.TROPICAL_FISH, new Tuple<>(0, 0));
        ENTITIES.put(EntityType.TURTLE, new Tuple<>(0, 0));
        ENTITIES.put(EntityType.VEX, new Tuple<>(5, 20));
        ENTITIES.put(EntityType.VILLAGER, new Tuple<>(0, 0));
        ENTITIES.put(EntityType.IRON_GOLEM, new Tuple<>(0, 0));
        ENTITIES.put(EntityType.VINDICATOR, new Tuple<>(50, 100));
        ENTITIES.put(EntityType.PILLAGER, new Tuple<>(50, 100));
        ENTITIES.put(EntityType.WANDERING_TRADER, new Tuple<>(0, 0));
        ENTITIES.put(EntityType.WITCH, new Tuple<>(50, 100));
        ENTITIES.put(EntityType.WITHER, new Tuple<>(5000, 7500));
        ENTITIES.put(EntityType.WITHER_SKELETON, new Tuple<>(10, 40));
        ENTITIES.put(EntityType.WOLF, new Tuple<>(0, 0));
        ENTITIES.put(EntityType.ZOMBIE, new Tuple<>(1, 10));
        ENTITIES.put(EntityType.ZOMBIE_HORSE, new Tuple<>(30, 100));
        ENTITIES.put(EntityType.ZOMBIE_VILLAGER, new Tuple<>(1, 10));
        ENTITIES.put(EntityType.PHANTOM, new Tuple<>(20, 50));
        ENTITIES.put(EntityType.RAVAGER, new Tuple<>(1000, 1500));
        ENTITIES.put(EntityType.ZOMBIFIED_PIGLIN, new Tuple<>(10, 20));
        ENTITIES.put(EntityType.PIGLIN, new Tuple<>(10, 30));
        ENTITIES.put(EntityType.HOGLIN, new Tuple<>(30, 50));
        ENTITIES.put(EntityType.ZOGLIN, new Tuple<>(200, 300));
        ENTITIES.put(EntityType.field_242287_aj, new Tuple<>(200, 300));
        ENTITIES.put(EntityType.STRIDER, new Tuple<>(0, 0));

        Map<Integer, Tuple<Integer, Integer>> regularSlimes = new HashMap<>();
        regularSlimes.put(1, new Tuple<>(1, 2));
        regularSlimes.put(2, new Tuple<>(2, 3));
        regularSlimes.put(4, new Tuple<>(4, 5));
        SLIMES.put(EntityType.SLIME, regularSlimes);

        Map<Integer, Tuple<Integer, Integer>> magmaSlimes = new HashMap<>();
        magmaSlimes.put(1, new Tuple<>(1, 10));
        magmaSlimes.put(2, new Tuple<>(10, 20));
        magmaSlimes.put(4, new Tuple<>(20, 40));
        SLIMES.put(EntityType.MAGMA_CUBE, magmaSlimes);

        final Pair<CommonConfig, ForgeConfigSpec> specPair = new ForgeConfigSpec.Builder().configure(CommonConfig::new);
        COMMON_SPEC = specPair.getRight();
        COMMON = specPair.getLeft();
    }

    public static void bakeConfig() {
        doMobsDropMoney = COMMON.doMobsDropMoney.get();
        allowExchanger = COMMON.allowExchanger.get();

        emeraldValue = COMMON.emeraldValue.get();
        goldValue = COMMON.goldValue.get();

        COMMON.ENTITIES.forEach((k, v) ->
            ENTITIES.put(k, bakeDrop(String.valueOf(k.getRegistryName()), v))
        );

        dogDrop = bakeDrop("dog", COMMON.dogDrop);

        COMMON.SLIMES.forEach((k, v) -> {
            final Map<Integer, Tuple<Integer, Integer>> slimes = SLIMES.get(k);
            v.forEach((kk, vv) ->
                slimes.put(kk, bakeDrop(k.getRegistryName() + " (" + getSizeName(kk) + ")", vv))
            );
        });
    }

    private static String getSizeName(int slimeSize) {
        return slimeSize == 1 ? "small" : slimeSize == 2 ? "medium" : "large";
    }

    private static Tuple<Integer, Integer> bakeDrop(String mob, Tuple<ForgeConfigSpec.IntValue, ForgeConfigSpec.IntValue> drop) {
        final int min = drop.getA().get();
        final int max = drop.getB().get();
        if (min > max)
            LOGGER.warn("{}: minimum drop ({}) is higher than maximum drop ({}), every drop will be {} cents", mob, min, max, min);

        return new Tuple<>(min, max);
    }

    @SubscribeEvent
    public static void onModConfigEvent(final ModConfig.ModConfigEvent configEvent) {
        if (configEvent.getConfig().getSpec() == MoneyConfig.COMMON_SPEC) {
            bakeConfig();
        }
    }

    public static class CommonConfig {

        public final ForgeConfigSpec.BooleanValue doMobsDropMoney;
        public final ForgeConfigSpec.BooleanValue allowExchanger;
        public final ForgeConfigSpec.IntValue emeraldValue;
        public final ForgeConfigSpec.IntValue goldValue;
        public final Map<EntityType<?>, Tuple<ForgeConfigSpec.IntValue, ForgeConfigSpec.IntValue>> ENTITIES = new HashMap<>();
        public final Map<EntityType<?>, Map<Integer, Tuple<ForgeConfigSpec.IntValue, ForgeConfigSpec.IntValue>>> SLIMES = new HashMap<>();
        public final Tuple<ForgeConfigSpec.IntValue, ForgeConfigSpec.IntValue> dogDrop;

        public CommonConfig(ForgeConfigSpec.Builder builder) {
            builder.push("Villager Exchanger");
            allowExchanger = builder
                .comment("Allow new villagers to become exchangers")
                .translation(MoneyMod.MOD_ID + ".config." + "allowExchanger")
                .define("allowExchanger", true);
            emeraldValue = builder
                .comment("Value of one emerald in cents when trading with the exchanger")
                .translation(MoneyMod.MOD_ID + ".config." + "emeraldValue")
                .defineInRange("emeraldValue", 500, 1, 3200000);
            goldValue = builder
                .comment("Value of one gold ingot in cents when trading with the exchanger")
                .translation(MoneyMod.MOD_ID + ".config." + "goldValue")
                .defineInRange("goldValue", 100, 1, 3200000);
            builder.pop();

            builder.push("Mob Drops");
            doMobsDropMoney = builder
                .comment("Allow mobs to drop money when killed")
                .translation(MoneyMod.MOD_ID + ".config." + "doMobsDropMoney")
                .define("doMobsDropMoney", true);
            MoneyConfig.ENTITIES.forEach((entityType, drop) -> {
                builder.push(Objects.requireNonNull(entityType.getRegistryName()).getPath());
                this.ENTITIES.put(entityType, defineDrop(builder, drop));
                builder.pop();
            });
            // Dogs are tamed wolves, so they have no entity type of their own
            builder.push("dog");
            dogDrop = defineDrop(builder, new Tuple<>(0, 0));
            builder.pop();
            MoneyConfig.SLIMES.forEach((entityType, map) -> {
                Map<Integer, Tuple<ForgeConfigSpec.IntValue, ForgeConfigSpec.IntValue>> slimes = new HashMap<>();
                builder.push(Objects.requireNonNull(entityType.getRegistryName()).getPath());
                map.forEach((slimeSize, drop) -> {
                    builder.push(getSizeName(slimeSize));
                    slimes.put(slimeSize, defineDrop(builder, drop));
                    builder.pop();
                });
                this.SLIMES.put(entityType, slimes);
                builder.pop();
            });
            builder.pop();
        }

        private static Tuple<ForgeConfigSpec.IntValue, ForgeConfigSpec.IntValue> defineDrop(ForgeConfigSpec.Builder builder,
                                                                                           Tuple<Integer, Integer> defaults) {
            final ForgeConfigSpec.IntValue min = builder
                .comment("Minimum money dropped, in cents")
                .translation(MoneyMod.MOD_ID + ".config." + "min")
                .defineInRange("min", defaults.getA(), 0, 3200000);
            final ForgeConfigSpec.IntValue max = builder
                .comment("Maximum money dropped, in cents")
                .translation(MoneyMod.MOD_ID + ".config." + "max")
                .defineInRange("max", defaults.getB(), 0, 3200000);
            return new Tuple<>(min, max);

        }
    }
}
