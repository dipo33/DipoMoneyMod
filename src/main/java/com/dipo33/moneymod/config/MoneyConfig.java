package com.dipo33.moneymod.config;

import com.dipo33.moneymod.MoneyMod;
import net.minecraft.entity.EntityType;
import net.minecraftforge.common.ForgeConfigSpec;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import org.apache.commons.lang3.tuple.Pair;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.Collections;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

@Mod.EventBusSubscriber(modid = MoneyMod.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class MoneyConfig {

    private static final Logger LOGGER = LogManager.getLogger();
    private static final int MAX_VALUE = 3200000;

    public static final CommonConfig COMMON;
    public static final ForgeConfigSpec COMMON_SPEC;
    public static boolean doMobsDropMoney;
    public static boolean allowExchanger;
    public static int emeraldValue;
    public static int goldValue;
    public static final Map<EntityType<?>, DropRange> ENTITIES = new HashMap<>();
    public static final Map<EntityType<?>, Map<SlimeSize, DropRange>> SLIMES = new HashMap<>();
    public static final Map<String, DropRange> CUSTOM_DROPS = new HashMap<>();
    public static DropRange dogDrop;

    static {
        ENTITIES.put(EntityType.BAT, new DropRange(0, 0));
        ENTITIES.put(EntityType.BEE, new DropRange(0, 0));
        ENTITIES.put(EntityType.BLAZE, new DropRange(20, 50));
        ENTITIES.put(EntityType.CAT, new DropRange(0, 0));
        ENTITIES.put(EntityType.CAVE_SPIDER, new DropRange(5, 10));
        ENTITIES.put(EntityType.CHICKEN, new DropRange(0, 0));
        ENTITIES.put(EntityType.COD, new DropRange(0, 0));
        ENTITIES.put(EntityType.COW, new DropRange(0, 0));
        ENTITIES.put(EntityType.CREEPER, new DropRange(10, 20));
        ENTITIES.put(EntityType.DONKEY, new DropRange(0, 0));
        ENTITIES.put(EntityType.DOLPHIN, new DropRange(0, 0));
        ENTITIES.put(EntityType.DROWNED, new DropRange(1, 10));
        ENTITIES.put(EntityType.ELDER_GUARDIAN, new DropRange(1000, 3000));
        ENTITIES.put(EntityType.ENDER_DRAGON, new DropRange(10000, 20000));
        ENTITIES.put(EntityType.ENDERMAN, new DropRange(15, 40));
        ENTITIES.put(EntityType.ENDERMITE, new DropRange(10, 50));
        ENTITIES.put(EntityType.EVOKER, new DropRange(300, 1000));
        ENTITIES.put(EntityType.FOX, new DropRange(0, 0));
        ENTITIES.put(EntityType.GHAST, new DropRange(50, 100));
        ENTITIES.put(EntityType.GIANT, new DropRange(0, 0));
        ENTITIES.put(EntityType.GUARDIAN, new DropRange(15, 30));
        ENTITIES.put(EntityType.HORSE, new DropRange(0, 0));
        ENTITIES.put(EntityType.HUSK, new DropRange(1, 10));
        ENTITIES.put(EntityType.ILLUSIONER, new DropRange(0, 0));
        ENTITIES.put(EntityType.LLAMA, new DropRange(0, 0));
        ENTITIES.put(EntityType.MULE, new DropRange(0, 0));
        ENTITIES.put(EntityType.MOOSHROOM, new DropRange(0, 0));
        ENTITIES.put(EntityType.OCELOT, new DropRange(0, 0));
        ENTITIES.put(EntityType.PANDA, new DropRange(0, 0));
        ENTITIES.put(EntityType.PARROT, new DropRange(0, 0));
        ENTITIES.put(EntityType.PIG, new DropRange(0, 0));
        ENTITIES.put(EntityType.PUFFERFISH, new DropRange(0, 0));
        ENTITIES.put(EntityType.POLAR_BEAR, new DropRange(0, 0));
        ENTITIES.put(EntityType.RABBIT, new DropRange(0, 0));
        ENTITIES.put(EntityType.SALMON, new DropRange(0, 0));
        ENTITIES.put(EntityType.SHEEP, new DropRange(0, 0));
        ENTITIES.put(EntityType.SHULKER, new DropRange(10, 50));
        ENTITIES.put(EntityType.SILVERFISH, new DropRange(1, 10));
        ENTITIES.put(EntityType.SKELETON, new DropRange(5, 15));
        ENTITIES.put(EntityType.SKELETON_HORSE, new DropRange(30, 60));
        ENTITIES.put(EntityType.SNOW_GOLEM, new DropRange(0, 0));
        ENTITIES.put(EntityType.SPIDER, new DropRange(5, 15));
        ENTITIES.put(EntityType.SQUID, new DropRange(0, 0));
        ENTITIES.put(EntityType.STRAY, new DropRange(10, 20));
        ENTITIES.put(EntityType.TRADER_LLAMA, new DropRange(0, 0));
        ENTITIES.put(EntityType.TROPICAL_FISH, new DropRange(0, 0));
        ENTITIES.put(EntityType.TURTLE, new DropRange(0, 0));
        ENTITIES.put(EntityType.VEX, new DropRange(5, 20));
        ENTITIES.put(EntityType.VILLAGER, new DropRange(0, 0));
        ENTITIES.put(EntityType.IRON_GOLEM, new DropRange(0, 0));
        ENTITIES.put(EntityType.VINDICATOR, new DropRange(50, 100));
        ENTITIES.put(EntityType.PILLAGER, new DropRange(50, 100));
        ENTITIES.put(EntityType.WANDERING_TRADER, new DropRange(0, 0));
        ENTITIES.put(EntityType.WITCH, new DropRange(50, 100));
        ENTITIES.put(EntityType.WITHER, new DropRange(5000, 7500));
        ENTITIES.put(EntityType.WITHER_SKELETON, new DropRange(10, 40));
        ENTITIES.put(EntityType.WOLF, new DropRange(0, 0));
        ENTITIES.put(EntityType.ZOMBIE, new DropRange(1, 10));
        ENTITIES.put(EntityType.ZOMBIE_HORSE, new DropRange(30, 100));
        ENTITIES.put(EntityType.ZOMBIE_VILLAGER, new DropRange(1, 10));
        ENTITIES.put(EntityType.PHANTOM, new DropRange(20, 50));
        ENTITIES.put(EntityType.RAVAGER, new DropRange(1000, 1500));
        ENTITIES.put(EntityType.ZOMBIFIED_PIGLIN, new DropRange(10, 20));
        ENTITIES.put(EntityType.PIGLIN, new DropRange(10, 30));
        ENTITIES.put(EntityType.HOGLIN, new DropRange(30, 50));
        ENTITIES.put(EntityType.ZOGLIN, new DropRange(200, 300));
        ENTITIES.put(EntityType.field_242287_aj, new DropRange(200, 300));
        ENTITIES.put(EntityType.STRIDER, new DropRange(0, 0));

        Map<SlimeSize, DropRange> regularSlimes = new EnumMap<>(SlimeSize.class);
        regularSlimes.put(SlimeSize.SMALL, new DropRange(1, 2));
        regularSlimes.put(SlimeSize.MEDIUM, new DropRange(2, 3));
        regularSlimes.put(SlimeSize.LARGE, new DropRange(4, 5));
        SLIMES.put(EntityType.SLIME, regularSlimes);

        Map<SlimeSize, DropRange> magmaSlimes = new EnumMap<>(SlimeSize.class);
        magmaSlimes.put(SlimeSize.SMALL, new DropRange(1, 10));
        magmaSlimes.put(SlimeSize.MEDIUM, new DropRange(10, 20));
        magmaSlimes.put(SlimeSize.LARGE, new DropRange(20, 40));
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

        CustomMobDrops.read(COMMON.customMobDrops.get(), CUSTOM_DROPS, MAX_VALUE);

        COMMON.mobDrops.forEach((k, v) ->
            ENTITIES.put(k, bakeDrop(String.valueOf(k.getRegistryName()), v))
        );

        dogDrop = bakeDrop("dog", COMMON.dogDrop);

        COMMON.slimeDrops.forEach((k, v) -> {
            final Map<SlimeSize, DropRange> slimes = SLIMES.get(k);
            v.forEach((kk, vv) ->
                slimes.put(kk, bakeDrop(k.getRegistryName() + " (" + kk.getName() + ")", vv))
            );
        });
    }

    private static DropRange bakeDrop(String mob, DropValues values) {
        final int min = values.min.get();
        final int max = values.max.get();
        if (min > max)
            LOGGER.warn("{}: minimum drop ({}) is higher than maximum drop ({}), every drop will be {} cents", mob, min, max, min);

        return new DropRange(min, max);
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
        public final ForgeConfigSpec.ConfigValue<List<? extends String>> customMobDrops;
        public final ForgeConfigSpec.IntValue emeraldValue;
        public final ForgeConfigSpec.IntValue goldValue;
        public final Map<EntityType<?>, DropValues> mobDrops = new HashMap<>();
        public final Map<EntityType<?>, Map<SlimeSize, DropValues>> slimeDrops = new HashMap<>();
        public final DropValues dogDrop;

        public CommonConfig(ForgeConfigSpec.Builder builder) {
            builder.push("Villager Exchanger");
            allowExchanger = defineBoolean(builder, "allowExchanger", "Allow new villagers to become exchangers. Only affects ATMs placed after it is changed", true);
            emeraldValue = defineInt(builder, "emeraldValue", "Value of one emerald in cents when trading with the exchanger", 300, 1);
            goldValue = defineInt(builder, "goldValue", "Value of one gold ingot in cents when trading with the exchanger", 100, 1);
            builder.pop();

            builder.push("Mob Drops");
            doMobsDropMoney = defineBoolean(builder, "doMobsDropMoney", "Allow mobs to drop money when killed", true);
            customMobDrops = builder.comment("Money dropped by other mobs, such as those of other mods, as <mob id>=<min>-<max> in cents, "
                    + "e.g. \"somemod:some_mob=5-15\". /summon completes the ids. "
                    + "An entry wins over the other settings of its mob")
                .defineList("customMobDrops", Collections.emptyList(), entry -> entry instanceof String);

            MoneyConfig.ENTITIES.forEach((type, drop) -> mobDrops.put(type, defineDrop(builder, getName(type), drop)));
            // Dogs are tamed wolves, so they have no entity type of their own
            dogDrop = defineDrop(builder, "dog", new DropRange(0, 0));
            MoneyConfig.SLIMES.forEach((type, sizes) -> slimeDrops.put(type, defineSlimeDrops(builder, getName(type), sizes)));
            builder.pop();
        }

        private static String getName(EntityType<?> type) {
            return Objects.requireNonNull(type.getRegistryName()).getPath();
        }

        private static Map<SlimeSize, DropValues> defineSlimeDrops(ForgeConfigSpec.Builder builder, String name,
                                                                   Map<SlimeSize, DropRange> sizes) {
            final Map<SlimeSize, DropValues> drops = new EnumMap<>(SlimeSize.class);
            builder.push(name);
            sizes.forEach((size, drop) -> drops.put(size, defineDrop(builder, size.getName(), drop)));
            builder.pop();
            return drops;
        }

        private static DropValues defineDrop(ForgeConfigSpec.Builder builder, String name, DropRange defaults) {
            builder.push(name);
            final ForgeConfigSpec.IntValue min = defineInt(builder, "min", "Minimum money dropped, in cents", defaults.min, 0);
            final ForgeConfigSpec.IntValue max = defineInt(builder, "max", "Maximum money dropped, in cents", defaults.max, 0);
            builder.pop();
            return new DropValues(min, max);
        }

        private static ForgeConfigSpec.BooleanValue defineBoolean(ForgeConfigSpec.Builder builder, String key, String comment,
                                                                  boolean defaultValue) {
            return builder.comment(comment).define(key, defaultValue);
        }

        private static ForgeConfigSpec.IntValue defineInt(ForgeConfigSpec.Builder builder, String key, String comment,
                                                          int defaultValue, int minValue) {
            return builder.comment(comment).defineInRange(key, defaultValue, minValue, MAX_VALUE);
        }
    }

    /**
     * The config entries behind a {@link DropRange}.
     */
    public static class DropValues {

        public final ForgeConfigSpec.IntValue min;
        public final ForgeConfigSpec.IntValue max;

        private DropValues(ForgeConfigSpec.IntValue min, ForgeConfigSpec.IntValue max) {
            this.min = min;
            this.max = max;
        }
    }
}
