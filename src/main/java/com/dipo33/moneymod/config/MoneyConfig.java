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
    public static final Map<EntityType<?>, DropRange> ENTITIES = new HashMap<>();
    public static final Map<EntityType<?>, Map<Integer, DropRange>> SLIMES = new HashMap<>();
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

        Map<Integer, DropRange> regularSlimes = new HashMap<>();
        regularSlimes.put(1, new DropRange(1, 2));
        regularSlimes.put(2, new DropRange(2, 3));
        regularSlimes.put(4, new DropRange(4, 5));
        SLIMES.put(EntityType.SLIME, regularSlimes);

        Map<Integer, DropRange> magmaSlimes = new HashMap<>();
        magmaSlimes.put(1, new DropRange(1, 10));
        magmaSlimes.put(2, new DropRange(10, 20));
        magmaSlimes.put(4, new DropRange(20, 40));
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
            final Map<Integer, DropRange> slimes = SLIMES.get(k);
            v.forEach((kk, vv) ->
                slimes.put(kk, bakeDrop(k.getRegistryName() + " (" + getSizeName(kk) + ")", vv))
            );
        });
    }

    private static String getSizeName(int slimeSize) {
        return slimeSize == 1 ? "small" : slimeSize == 2 ? "medium" : "large";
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
        public final ForgeConfigSpec.IntValue emeraldValue;
        public final ForgeConfigSpec.IntValue goldValue;
        public final Map<EntityType<?>, DropValues> ENTITIES = new HashMap<>();
        public final Map<EntityType<?>, Map<Integer, DropValues>> SLIMES = new HashMap<>();
        public final DropValues dogDrop;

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
            dogDrop = defineDrop(builder, new DropRange(0, 0));
            builder.pop();
            MoneyConfig.SLIMES.forEach((entityType, map) -> {
                Map<Integer, DropValues> slimes = new HashMap<>();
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

        private static DropValues defineDrop(ForgeConfigSpec.Builder builder, DropRange defaults) {
            final ForgeConfigSpec.IntValue min = builder
                .comment("Minimum money dropped, in cents")
                .translation(MoneyMod.MOD_ID + ".config." + "min")
                .defineInRange("min", defaults.min, 0, 3200000);
            final ForgeConfigSpec.IntValue max = builder
                .comment("Maximum money dropped, in cents")
                .translation(MoneyMod.MOD_ID + ".config." + "max")
                .defineInRange("max", defaults.max, 0, 3200000);
            return new DropValues(min, max);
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
