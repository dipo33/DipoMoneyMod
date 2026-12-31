package com.dipo33.moneymod.config;

import com.dipo33.moneymod.MoneyMod;
import net.minecraftforge.common.ForgeConfigSpec;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import org.apache.commons.lang3.tuple.Pair;

@Mod.EventBusSubscriber(modid = MoneyMod.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class MoneyConfig {

    public static final CommonConfig COMMON;
    public static final ForgeConfigSpec COMMON_SPEC;
    public static boolean allowExchanger;
    public static int emeraldValue;
    public static int goldValue;

    static {
        final Pair<CommonConfig, ForgeConfigSpec> specPair = new ForgeConfigSpec.Builder().configure(CommonConfig::new);
        COMMON_SPEC = specPair.getRight();
        COMMON = specPair.getLeft();
    }

    public static void bakeConfig() {
        allowExchanger = COMMON.allowExchanger.get();
        emeraldValue = COMMON.emeraldValue.get();
        goldValue = COMMON.goldValue.get();
    }

    @SubscribeEvent
    public static void onModConfigEvent(final ModConfig.ModConfigEvent configEvent) {
        if (configEvent.getConfig().getSpec() == MoneyConfig.COMMON_SPEC) {
            bakeConfig();
        }
    }

    public static class CommonConfig {

        public final ForgeConfigSpec.BooleanValue allowExchanger;
        public final ForgeConfigSpec.IntValue emeraldValue;
        public final ForgeConfigSpec.IntValue goldValue;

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
        }
    }
}
