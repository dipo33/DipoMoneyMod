package com.dipo33.moneymod.config;

import com.dipo33.moneymod.util.ConfigUtils;
import net.minecraft.entity.Entity;
import net.minecraft.entity.boss.EntityDragon;
import net.minecraft.entity.boss.EntityWither;
import net.minecraft.entity.monster.EntityBlaze;
import net.minecraft.entity.monster.EntityCaveSpider;
import net.minecraft.entity.monster.EntityCreeper;
import net.minecraft.entity.monster.EntityElderGuardian;
import net.minecraft.entity.monster.EntityEnderman;
import net.minecraft.entity.monster.EntityEndermite;
import net.minecraft.entity.monster.EntityEvoker;
import net.minecraft.entity.monster.EntityGhast;
import net.minecraft.entity.monster.EntityGiantZombie;
import net.minecraft.entity.monster.EntityGuardian;
import net.minecraft.entity.monster.EntityHusk;
import net.minecraft.entity.monster.EntityIllusionIllager;
import net.minecraft.entity.monster.EntityIronGolem;
import net.minecraft.entity.monster.EntityMagmaCube;
import net.minecraft.entity.monster.EntityPigZombie;
import net.minecraft.entity.monster.EntityPolarBear;
import net.minecraft.entity.monster.EntityShulker;
import net.minecraft.entity.monster.EntitySilverfish;
import net.minecraft.entity.monster.EntitySkeleton;
import net.minecraft.entity.monster.EntitySlime;
import net.minecraft.entity.monster.EntitySnowman;
import net.minecraft.entity.monster.EntitySpider;
import net.minecraft.entity.monster.EntityStray;
import net.minecraft.entity.monster.EntityVex;
import net.minecraft.entity.monster.EntityVindicator;
import net.minecraft.entity.monster.EntityWitch;
import net.minecraft.entity.monster.EntityWitherSkeleton;
import net.minecraft.entity.monster.EntityZombie;
import net.minecraft.entity.monster.EntityZombieVillager;
import net.minecraft.entity.passive.EntityBat;
import net.minecraft.entity.passive.EntityChicken;
import net.minecraft.entity.passive.EntityCow;
import net.minecraft.entity.passive.EntityDonkey;
import net.minecraft.entity.passive.EntityHorse;
import net.minecraft.entity.passive.EntityLlama;
import net.minecraft.entity.passive.EntityMooshroom;
import net.minecraft.entity.passive.EntityMule;
import net.minecraft.entity.passive.EntityOcelot;
import net.minecraft.entity.passive.EntityParrot;
import net.minecraft.entity.passive.EntityPig;
import net.minecraft.entity.passive.EntityRabbit;
import net.minecraft.entity.passive.EntitySheep;
import net.minecraft.entity.passive.EntitySkeletonHorse;
import net.minecraft.entity.passive.EntitySquid;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.entity.passive.EntityWolf;
import net.minecraft.entity.passive.EntityZombieHorse;
import net.minecraftforge.common.config.Configuration;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.Arrays;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Map;

public class MoneyConfig {

    private static final Logger LOGGER = LogManager.getLogger();
    private static final String DROPS_CATEGORY = "mob drops";
    private static final String VILLAGER_CATEGORY = "villager exchanger";
    private static final int MAX_VALUE = 3200000;

    public static boolean doMobsDropMoney;
    public static boolean allowExchanger;

    public static int emeraldValue;
    public static int goldValue;
    public static final Map<Class<? extends Entity>, DropRange> ENTITIES = new HashMap<>();
    public static final Map<Class<? extends Entity>, Map<SlimeSize, DropRange>> SLIMES = new HashMap<>();
    public static final Map<String, DropRange> CUSTOM_DROPS = new HashMap<>();
    public static DropRange dogDrop;
    public static DropRange catDrop;

    public static void loadConfiguration(FMLPreInitializationEvent event) {
        Configuration config = new Configuration(event.getSuggestedConfigurationFile());
        config.load();

        migrateConfiguration(config);

        loadExchanger(config);
        loadMobDrops(config);

        config.save();
    }

    private static void loadExchanger(Configuration config) {
        allowExchanger = config.getBoolean("allowExchanger", VILLAGER_CATEGORY, true, "Allow new villagers to become exchangers");
        emeraldValue = config.getInt("emeraldValue", VILLAGER_CATEGORY, 300, 1, MAX_VALUE, "Value of one emerald in cents when trading with the exchanger");
        goldValue = config.getInt("goldValue", VILLAGER_CATEGORY, 100, 1, MAX_VALUE, "Value of one gold ingot in cents when trading with the exchanger");
    }

    private static void loadMobDrops(Configuration config) {
        doMobsDropMoney = config.getBoolean("doMobsDropMoney", DROPS_CATEGORY, true, "Allow mobs to drop money when killed");
        CustomMobDrops.read(Arrays.asList(config.getStringList("customMobDrops", DROPS_CATEGORY, new String[0],
            "Money dropped by other mobs, such as those of other mods, as <mob id>=<min>-<max> in cents, "
            + "e.g. \"somemod:some_mob=5-15\". /summon completes the ids. "
            + "An entry wins over the other settings of its mob")), CUSTOM_DROPS, MAX_VALUE);

        ENTITIES.put(EntityZombie.class, readDrop(config, "zombie", 1, 10));
        ENTITIES.put(EntitySkeleton.class, readDrop(config, "skeleton", 5, 15));
        ENTITIES.put(EntitySpider.class, readDrop(config, "spider", 5, 15));
        ENTITIES.put(EntityCreeper.class, readDrop(config, "creeper", 10, 20));
        ENTITIES.put(EntitySilverfish.class, readDrop(config, "silverfish", 1, 10));
        ENTITIES.put(EntityCaveSpider.class, readDrop(config, "cave_spider", 5, 10));
        ENTITIES.put(EntityHusk.class, readDrop(config, "husk", 1, 10));
        ENTITIES.put(EntityStray.class, readDrop(config, "stray", 10, 20));
        ENTITIES.put(EntityGhast.class, readDrop(config, "ghast", 50, 100));
        ENTITIES.put(EntityBlaze.class, readDrop(config, "blaze", 20, 50));
        ENTITIES.put(EntityPigZombie.class, readDrop(config, "zombie_pigman", 10, 20));
        ENTITIES.put(EntityEnderman.class, readDrop(config, "enderman", 15, 40));
        ENTITIES.put(EntityWitch.class, readDrop(config, "witch", 50, 100));
        ENTITIES.put(EntityGuardian.class, readDrop(config, "guardian", 15, 30));
        ENTITIES.put(EntityPolarBear.class, readDrop(config, "polar_bear", 0, 0));
        ENTITIES.put(EntityShulker.class, readDrop(config, "shulker", 10, 50));
        ENTITIES.put(EntitySkeletonHorse.class, readDrop(config, "skeleton_horse", 30, 60));
        ENTITIES.put(EntityZombieHorse.class, readDrop(config, "zombie_horse", 30, 100));
        ENTITIES.put(EntityVex.class, readDrop(config, "vex", 5, 20));
        ENTITIES.put(EntityZombieVillager.class, readDrop(config, "zombie_villager", 1, 10));
        ENTITIES.put(EntityWitherSkeleton.class, readDrop(config, "wither_skeleton", 10, 40));
        ENTITIES.put(EntityElderGuardian.class, readDrop(config, "elder_guardian", 1000, 3000));
        ENTITIES.put(EntityEndermite.class, readDrop(config, "endermite", 10, 50));
        ENTITIES.put(EntityEvoker.class, readDrop(config, "evoker", 300, 1000));
        ENTITIES.put(EntityVindicator.class, readDrop(config, "vindicator", 50, 100));
        ENTITIES.put(EntityWither.class, readDrop(config, "wither", 5000, 7500));
        ENTITIES.put(EntityDragon.class, readDrop(config, "ender_dragon", 10000, 20000));
        ENTITIES.put(EntityBat.class, readDrop(config, "bat", 0, 0));
        ENTITIES.put(EntityChicken.class, readDrop(config, "chicken", 0, 0));
        ENTITIES.put(EntityCow.class, readDrop(config, "cow", 0, 0));
        ENTITIES.put(EntityMooshroom.class, readDrop(config, "mooshroom", 0, 0));
        ENTITIES.put(EntityPig.class, readDrop(config, "pig", 0, 0));
        ENTITIES.put(EntitySheep.class, readDrop(config, "sheep", 0, 0));
        ENTITIES.put(EntitySquid.class, readDrop(config, "squid", 0, 0));
        ENTITIES.put(EntityWolf.class, readDrop(config, "wolf", 0, 0));
        ENTITIES.put(EntityOcelot.class, readDrop(config, "ocelot", 0, 0));
        ENTITIES.put(EntityHorse.class, readDrop(config, "horse", 0, 0));
        ENTITIES.put(EntityVillager.class, readDrop(config, "villager", 0, 0));
        ENTITIES.put(EntityIronGolem.class, readDrop(config, "iron_golem", 0, 0));
        ENTITIES.put(EntitySnowman.class, readDrop(config, "snow_golem", 0, 0));
        ENTITIES.put(EntityGiantZombie.class, readDrop(config, "giant", 0, 0));
        ENTITIES.put(EntityDonkey.class, readDrop(config, "donkey", 0, 0));
        ENTITIES.put(EntityMule.class, readDrop(config, "mule", 0, 0));
        ENTITIES.put(EntityLlama.class, readDrop(config, "llama", 0, 0));
        ENTITIES.put(EntityRabbit.class, readDrop(config, "rabbit", 0, 0));
        ENTITIES.put(EntityParrot.class, readDrop(config, "parrot", 0, 0));
        ENTITIES.put(EntityIllusionIllager.class, readDrop(config, "illusioner", 0, 0));
        dogDrop = readDrop(config, "dog", 0, 0);
        catDrop = readDrop(config, "cat", 0, 0);

        SLIMES.put(EntitySlime.class, readSlimeDrops(config, "slime",
            new DropRange(1, 2), new DropRange(2, 3), new DropRange(4, 5)));
        SLIMES.put(EntityMagmaCube.class, readSlimeDrops(config, "magma_cube",
            new DropRange(1, 10), new DropRange(10, 20), new DropRange(20, 40)));
    }

    private static Map<SlimeSize, DropRange> readSlimeDrops(Configuration config, String mob,
                                                            DropRange small, DropRange medium, DropRange large) {
        final Map<SlimeSize, DropRange> sizes = new EnumMap<>(SlimeSize.class);
        sizes.put(SlimeSize.SMALL, readDrop(config, mob + "." + SlimeSize.SMALL.getName(), small.min, small.max));
        sizes.put(SlimeSize.MEDIUM, readDrop(config, mob + "." + SlimeSize.MEDIUM.getName(), medium.min, medium.max));
        sizes.put(SlimeSize.LARGE, readDrop(config, mob + "." + SlimeSize.LARGE.getName(), large.min, large.max));
        return sizes;
    }

    private static DropRange readDrop(Configuration config, String mob, int defaultMin, int defaultMax) {
        final String category = DROPS_CATEGORY + "." + mob;
        final int min = config.getInt("min", category, defaultMin, 0, MAX_VALUE, "Minimum money dropped, in cents");
        final int max = config.getInt("max", category, defaultMax, 0, MAX_VALUE, "Maximum money dropped, in cents");
        if (min > max)
            LOGGER.warn("{}: minimum drop ({}) is higher than maximum drop ({}), every drop will be {} cents", mob, min, max, min);

        return new DropRange(min, max);
    }

    private static void migrateConfiguration(Configuration config) {
        config.moveProperty(Configuration.CATEGORY_GENERAL, "allowVillager", VILLAGER_CATEGORY);
        config.moveProperty(Configuration.CATEGORY_GENERAL, "emeraldValue", VILLAGER_CATEGORY);
        config.moveProperty(Configuration.CATEGORY_GENERAL, "goldValue", VILLAGER_CATEGORY);
        config.renameProperty(VILLAGER_CATEGORY, "allowVillager", "allowExchanger");

        migrateMobDrops(config);
    }

    private static void migrateMobDrops(Configuration config) {
        if (!config.hasCategory("mobs"))
            return;

        ConfigUtils.moveProperty(config, "mobs", "shouldMobsDropMoney", DROPS_CATEGORY, "doMobsDropMoney");
        migrateMobDrop(config, "mobs.zombie", "zombie", "zombie");
        migrateMobDrop(config, "mobs.skeleton", "skeleton", "skeleton");
        migrateMobDrop(config, "mobs.spider", "spider", "spider");
        migrateMobDrop(config, "mobs.creeper", "creeper", "creeper");
        migrateMobDrop(config, "mobs.silverfish", "silverfish", "silverfish");
        migrateMobDrop(config, "mobs.cavespider", "caveSpider", "cave_spider");
        migrateMobDrop(config, "mobs.husk", "husk", "husk");
        migrateMobDrop(config, "mobs.stray", "stray", "stray");
        migrateMobDrop(config, "mobs.ghast", "ghast", "ghast");
        migrateMobDrop(config, "mobs.blaze", "blaze", "blaze");
        migrateMobDrop(config, "mobs.pigzombie", "pigZombie", "zombie_pigman");
        migrateMobDrop(config, "mobs.enderman", "enderman", "enderman");
        migrateMobDrop(config, "mobs.witch", "witch", "witch");
        migrateMobDrop(config, "mobs.guardian", "guardian", "guardian");
        migrateMobDrop(config, "mobs.polarbear", "polarBear", "polar_bear");
        migrateMobDrop(config, "mobs.shulker", "shulker", "shulker");
        migrateMobDrop(config, "mobs.skeletonhorse", "skeletonHorse", "skeleton_horse");
        migrateMobDrop(config, "mobs.zombiehorse", "zombieHorse", "zombie_horse");
        migrateMobDrop(config, "mobs.vex", "vex", "vex");
        migrateMobDrop(config, "mobs.zombievillager", "zombieVillager", "zombie_villager");
        migrateMobDrop(config, "mobs.witherskeleton", "witherSkeleton", "wither_skeleton");
        migrateMobDrop(config, "mobs.elderguardian", "elderGuardian", "elder_guardian");
        migrateMobDrop(config, "mobs.endermite", "endermite", "endermite");
        migrateMobDrop(config, "mobs.evoker", "evoker", "evoker");
        migrateMobDrop(config, "mobs.vindicator", "vindicator", "vindicator");
        migrateMobDrop(config, "mobs.wither", "wither", "wither");
        migrateMobDrop(config, "mobs.enderdragon", "enderDragon", "ender_dragon");
        migrateMobDrop(config, "mobs.slime", "slimeS", "slime.small");
        migrateMobDrop(config, "mobs.slime", "slimeM", "slime.medium");
        migrateMobDrop(config, "mobs.slime", "slimeL", "slime.large");
        migrateMobDrop(config, "mobs.magmacube", "magmaCubeS", "magma_cube.small");
        migrateMobDrop(config, "mobs.magmacube", "magmaCubeM", "magma_cube.medium");
        migrateMobDrop(config, "mobs.magmacube", "magmaCubeL", "magma_cube.large");
        config.removeCategory(config.getCategory("mobs"));
    }

    private static void migrateMobDrop(Configuration config, String oldCategory, String oldKey, String mob) {
        ConfigUtils.moveProperty(config, oldCategory, oldKey + "DropMin", DROPS_CATEGORY + "." + mob, "min");
        ConfigUtils.moveProperty(config, oldCategory, oldKey + "DropMax", DROPS_CATEGORY + "." + mob, "max");
    }
}
