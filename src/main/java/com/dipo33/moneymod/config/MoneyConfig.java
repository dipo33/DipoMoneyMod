package com.dipo33.moneymod.config;

import com.dipo33.moneymod.util.ConfigUtils;
import cpw.mods.fml.common.event.FMLPreInitializationEvent;
import net.minecraft.entity.Entity;
import net.minecraft.entity.boss.EntityDragon;
import net.minecraft.entity.boss.EntityWither;
import net.minecraft.entity.monster.EntityBlaze;
import net.minecraft.entity.monster.EntityCaveSpider;
import net.minecraft.entity.monster.EntityCreeper;
import net.minecraft.entity.monster.EntityEnderman;
import net.minecraft.entity.monster.EntityGhast;
import net.minecraft.entity.monster.EntityMagmaCube;
import net.minecraft.entity.monster.EntityPigZombie;
import net.minecraft.entity.monster.EntitySilverfish;
import net.minecraft.entity.monster.EntitySkeleton;
import net.minecraft.entity.monster.EntitySlime;
import net.minecraft.entity.monster.EntitySpider;
import net.minecraft.entity.monster.EntityWitch;
import net.minecraft.entity.monster.EntityZombie;
import net.minecraftforge.common.config.Configuration;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.HashMap;
import java.util.Map;

public class MoneyConfig {

    private static final Logger LOGGER = LogManager.getLogger();
    private static final String VILLAGER_CATEGORY = "villager exchanger";

    public static boolean shouldMobsDropMoney;
    public static boolean allowExchanger;

    public static int emeraldValue;
    public static int goldValue;
    public static final Map<Class<? extends Entity>, DropRange> ENTITIES = new HashMap<>();
    public static final Map<Class<? extends Entity>, Map<Integer, DropRange>> SLIMES = new HashMap<>();
    public static DropRange zombieVillagerDrop;
    public static DropRange witherSkeletonDrop;

    public static void loadConfiguration(FMLPreInitializationEvent event) {
        Configuration config = new Configuration(event.getSuggestedConfigurationFile());
        config.load();

        migrateConfiguration(config);

        allowExchanger = config.getBoolean("allowExchanger", VILLAGER_CATEGORY, true, "Allow new villagers to become exchangers");
        emeraldValue = config.getInt("emeraldValue", VILLAGER_CATEGORY, 500, 1, 3200000, "Value of one emerald in cents when trading with the exchanger");
        goldValue = config.getInt("goldValue", VILLAGER_CATEGORY, 100, 1, 3200000, "Value of one gold ingot in cents when trading with the exchanger");

        shouldMobsDropMoney = config.getBoolean("shouldMobsDropMoney", "Mobs", true, "Allow mobs to drop money when killed");
        ENTITIES.put(EntityZombie.class, readDrop(config, "Mobs.Zombie", "zombie", "zombie", 1, 2));
        ENTITIES.put(EntitySkeleton.class, readDrop(config, "Mobs.Skeleton", "skeleton", "skeleton", 1, 2));
        ENTITIES.put(EntitySpider.class, readDrop(config, "Mobs.Spider", "spider", "spider", 1, 2));
        ENTITIES.put(EntityCreeper.class, readDrop(config, "Mobs.Creeper", "creeper", "creeper", 1, 2));
        ENTITIES.put(EntitySilverfish.class, readDrop(config, "Mobs.Silverfish", "silverfish", "silverfish", 1, 2));
        ENTITIES.put(EntityCaveSpider.class, readDrop(config, "Mobs.CaveSpider", "caveSpider", "cave spider", 2, 5));
        ENTITIES.put(EntityGhast.class, readDrop(config, "Mobs.Ghast", "ghast", "ghast", 5, 10));
        ENTITIES.put(EntityBlaze.class, readDrop(config, "Mobs.Blaze", "blaze", "blaze", 5, 10));
        ENTITIES.put(EntityPigZombie.class, readDrop(config, "Mobs.PigZombie", "pigZombie", "pig zombie", 5, 10));
        ENTITIES.put(EntityEnderman.class, readDrop(config, "Mobs.Enderman", "enderman", "enderman", 10, 20));
        ENTITIES.put(EntityWitch.class, readDrop(config, "Mobs.Witch", "witch", "witch", 10, 20));
        ENTITIES.put(EntityWither.class, readDrop(config, "Mobs.Wither", "wither", "wither", 20, 50));
        ENTITIES.put(EntityDragon.class, readDrop(config, "Mobs.EnderDragon", "enderDragon", "ender dragon", 50, 100));

        final Map<Integer, DropRange> slimeSizes = new HashMap<>();
        slimeSizes.put(1, readDrop(config, "Mobs.Slime", "slimeS", "small slime", 1, 2));
        slimeSizes.put(2, readDrop(config, "Mobs.Slime", "slimeM", "middle slime", 2, 3));
        slimeSizes.put(4, readDrop(config, "Mobs.Slime", "slimeL", "large slime", 3, 5));
        SLIMES.put(EntitySlime.class, slimeSizes);

        final Map<Integer, DropRange> magmaCubeSizes = new HashMap<>();
        magmaCubeSizes.put(1, readDrop(config, "Mobs.MagmaCube", "magmaCubeS", "small magma cube", 10, 12));
        magmaCubeSizes.put(2, readDrop(config, "Mobs.MagmaCube", "magmaCubeM", "middle magma cube", 12, 15));
        magmaCubeSizes.put(4, readDrop(config, "Mobs.MagmaCube", "magmaCubeL", "large magma cube", 15, 20));
        SLIMES.put(EntityMagmaCube.class, magmaCubeSizes);

        zombieVillagerDrop = readDrop(config, "Mobs.ZombieVillager", "zombieVillager", "zombie villager", 10, 20);
        witherSkeletonDrop = readDrop(config, "Mobs.WitherSkeleton", "witherSkeleton", "wither skeleton", 10, 20);

        config.save();
    }

    private static DropRange readDrop(Configuration config, String category, String key, String mob, int defaultMin, int defaultMax) {
        final int min = config.getInt(key + "DropMin", category, defaultMin, 0, 500000,
            "Minimum amount of money dropped by " + mob + " (value is in cents)");
        final int max = config.getInt(key + "DropMax", category, defaultMax, 0, 500000,
            "Maximum amount of money dropped by " + mob + " (value is in cents)");
        if (min > max)
            LOGGER.warn("{}: minimum drop ({}) is higher than maximum drop ({}), every drop will be {} cents", mob, min, max, min);

        return new DropRange(min, max);
    }

    private static void migrateConfiguration(Configuration config) {
        config.moveProperty(Configuration.CATEGORY_GENERAL, "allowVillager", VILLAGER_CATEGORY);
        config.moveProperty(Configuration.CATEGORY_GENERAL, "emeraldValue", VILLAGER_CATEGORY);
        config.moveProperty(Configuration.CATEGORY_GENERAL, "goldValue", VILLAGER_CATEGORY);
        ConfigUtils.renameProperty(config, VILLAGER_CATEGORY, "allowVillager", "allowExchanger");
    }
}
