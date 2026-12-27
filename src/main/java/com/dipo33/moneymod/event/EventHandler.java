package com.dipo33.moneymod.event;

import java.util.ArrayList;

import net.minecraft.entity.boss.EntityDragon;
import net.minecraft.entity.boss.EntityWither;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.monster.EntityBlaze;
import net.minecraft.entity.monster.EntityCaveSpider;
import net.minecraft.entity.monster.EntityCreeper;
import net.minecraft.entity.monster.EntityElderGuardian;
import net.minecraft.entity.monster.EntityEnderman;
import net.minecraft.entity.monster.EntityEndermite;
import net.minecraft.entity.monster.EntityEvoker;
import net.minecraft.entity.monster.EntityGhast;
import net.minecraft.entity.monster.EntityGuardian;
import net.minecraft.entity.monster.EntityHusk;
import net.minecraft.entity.monster.EntityMagmaCube;
import net.minecraft.entity.monster.EntityPigZombie;
import net.minecraft.entity.monster.EntityPolarBear;
import net.minecraft.entity.monster.EntityShulker;
import net.minecraft.entity.monster.EntitySilverfish;
import net.minecraft.entity.monster.EntitySkeleton;
import net.minecraft.entity.monster.EntitySlime;
import net.minecraft.entity.monster.EntitySpider;
import net.minecraft.entity.monster.EntityStray;
import net.minecraft.entity.monster.EntityVex;
import net.minecraft.entity.monster.EntityWitch;
import net.minecraft.entity.monster.EntityWitherSkeleton;
import net.minecraft.entity.monster.EntityZombie;
import net.minecraft.entity.monster.EntityZombieVillager;
import net.minecraft.entity.passive.EntitySkeletonHorse;
import net.minecraft.entity.passive.EntityZombieHorse;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraftforge.event.entity.EntityJoinWorldEvent;
import net.minecraftforge.event.entity.living.LivingDropsEvent;
import net.minecraftforge.event.world.WorldEvent;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import com.dipo33.moneymod.MoneyMod;
import com.dipo33.moneymod.config.MoneyConfig;
import com.dipo33.moneymod.database.Database;
import com.dipo33.moneymod.init.ModItems;
import com.dipo33.moneymod.util.MoneyUtils;

public class EventHandler {

    @SubscribeEvent(priority = EventPriority.NORMAL, receiveCanceled = true)
    public void onEntityDropEvent(LivingDropsEvent event) {
        if (!MoneyConfig.shouldMobsDropMoney)
            return;

        if (event.getEntity() instanceof EntityZombie) {
            ArrayList<EntityItem> itemsToDrop = MoneyUtils.randomCoinValue(event, MoneyConfig.zombieDropMin, MoneyConfig.zombieDropMax);
            event.getDrops().addAll(itemsToDrop);
        } else if (event.getEntity() instanceof EntityZombieVillager) {
            ArrayList<EntityItem> itemsToDrop = MoneyUtils.randomCoinValue(event, MoneyConfig.zombieVillagerDropMin, MoneyConfig.zombieVillagerDropMax);
            event.getDrops().addAll(itemsToDrop);
        } else if (event.getEntity() instanceof EntitySkeleton) {
            ArrayList<EntityItem> itemsToDrop = MoneyUtils.randomCoinValue(event, MoneyConfig.skeletonDropMin, MoneyConfig.skeletonDropMax);
            event.getDrops().addAll(itemsToDrop);
        } else if (event.getEntity() instanceof EntityWitherSkeleton) {
            ArrayList<EntityItem> itemsToDrop = MoneyUtils.randomCoinValue(event, MoneyConfig.witherSkeletonDropMin, MoneyConfig.witherSkeletonDropMax);
            event.getDrops().addAll(itemsToDrop);
        } else if (event.getEntity() instanceof EntitySpider) {
            ArrayList<EntityItem> itemsToDrop = MoneyUtils.randomCoinValue(event, MoneyConfig.spiderDropMin, MoneyConfig.spiderDropMax);
            event.getDrops().addAll(itemsToDrop);
        } else if (event.getEntity() instanceof EntityCreeper) {
            ArrayList<EntityItem> itemsToDrop = MoneyUtils.randomCoinValue(event, MoneyConfig.creeperDropMin, MoneyConfig.creeperDropMax);
            event.getDrops().addAll(itemsToDrop);
        } else if (event.getEntity() instanceof EntitySilverfish) {
            ArrayList<EntityItem> itemsToDrop = MoneyUtils.randomCoinValue(event, MoneyConfig.silverfishDropMin, MoneyConfig.silverfishDropMax);
            event.getDrops().addAll(itemsToDrop);
        } else if (event.getEntity() instanceof EntitySlime) {
            if (event.getEntity() instanceof EntityMagmaCube) {
                if (((EntityMagmaCube) event.getEntity()).getSlimeSize() == 1) {
                    ArrayList<EntityItem> itemsToDrop = MoneyUtils.randomCoinValue(event, MoneyConfig.magmaCubeSDropMin, MoneyConfig.magmaCubeSDropMax);
                    event.getDrops().addAll(itemsToDrop);
                } else if (((EntityMagmaCube) event.getEntity()).getSlimeSize() == 4) {
                    ArrayList<EntityItem> itemsToDrop = MoneyUtils.randomCoinValue(event, MoneyConfig.magmaCubeLDropMin, MoneyConfig.magmaCubeLDropMax);
                    event.getDrops().addAll(itemsToDrop);
                } else {
                    ArrayList<EntityItem> itemsToDrop = MoneyUtils.randomCoinValue(event, MoneyConfig.magmaCubeMDropMin, MoneyConfig.magmaCubeMDropMax);
                    event.getDrops().addAll(itemsToDrop);
                }
            } else {
                if (((EntitySlime) event.getEntity()).getSlimeSize() == 1) {
                    ArrayList<EntityItem> itemsToDrop = MoneyUtils.randomCoinValue(event, MoneyConfig.slimeSDropMin, MoneyConfig.slimeSDropMax);
                    event.getDrops().addAll(itemsToDrop);
                } else if (((EntitySlime) event.getEntity()).getSlimeSize() == 4) {
                    ArrayList<EntityItem> itemsToDrop = MoneyUtils.randomCoinValue(event, MoneyConfig.slimeLDropMin, MoneyConfig.slimeLDropMax);
                    event.getDrops().addAll(itemsToDrop);
                } else {
                    ArrayList<EntityItem> itemsToDrop = MoneyUtils.randomCoinValue(event, MoneyConfig.slimeMDropMin, MoneyConfig.slimeMDropMax);
                    event.getDrops().addAll(itemsToDrop);
                }
            }
        } else if (event.getEntity() instanceof EntityCaveSpider) {
            ArrayList<EntityItem> itemsToDrop = MoneyUtils.randomCoinValue(event, MoneyConfig.caveSpiderDropMin, MoneyConfig.caveSpiderDropMax);
            event.getDrops().addAll(itemsToDrop);
        } else if (event.getEntity() instanceof EntityGhast) {
            ArrayList<EntityItem> itemsToDrop = MoneyUtils.randomCoinValue(event, MoneyConfig.ghastDropMin, MoneyConfig.ghastDropMax);
            event.getDrops().addAll(itemsToDrop);
        } else if (event.getEntity() instanceof EntityBlaze) {
            ArrayList<EntityItem> itemsToDrop = MoneyUtils.randomCoinValue(event, MoneyConfig.blazeDropMin, MoneyConfig.blazeDropMax);
            event.getDrops().addAll(itemsToDrop);
        } else if (event.getEntity() instanceof EntityPigZombie) {
            ArrayList<EntityItem> itemsToDrop = MoneyUtils.randomCoinValue(event, MoneyConfig.pigZombieDropMin, MoneyConfig.pigZombieDropMax);
            event.getDrops().addAll(itemsToDrop);
        } else if (event.getEntity() instanceof EntityEnderman) {
            ArrayList<EntityItem> itemsToDrop = MoneyUtils.randomCoinValue(event, MoneyConfig.endermanDropMin, MoneyConfig.endermanDropMax);
            event.getDrops().addAll(itemsToDrop);
        } else if (event.getEntity() instanceof EntityWitch) {
            ArrayList<EntityItem> itemsToDrop = MoneyUtils.randomCoinValue(event, MoneyConfig.witchDropMin, MoneyConfig.witchDropMax);
            event.getDrops().addAll(itemsToDrop);
        } else if (event.getEntity() instanceof EntityWither) {
            ArrayList<EntityItem> itemsToDrop = MoneyUtils.randomCoinValue(event, MoneyConfig.witherDropMin, MoneyConfig.witherDropMax);
            event.getDrops().addAll(itemsToDrop);
        } else if (event.getEntity() instanceof EntityDragon) {
            ArrayList<EntityItem> itemsToDrop = MoneyUtils.randomCoinValue(event, MoneyConfig.enderDragonDropMin, MoneyConfig.enderDragonDropMax);
            event.getDrops().addAll(itemsToDrop);
        } else if (event.getEntity() instanceof EntityElderGuardian) {
            ArrayList<EntityItem> itemsToDrop = MoneyUtils.randomCoinValue(event, MoneyConfig.elderGuardianDropMin, MoneyConfig.elderGuardianDropMax);
            event.getDrops().addAll(itemsToDrop);
        } else if (event.getEntity() instanceof EntityEndermite) {
            ArrayList<EntityItem> itemsToDrop = MoneyUtils.randomCoinValue(event, MoneyConfig.endermiteDropMin, MoneyConfig.endermiteDropMax);
            event.getDrops().addAll(itemsToDrop);
        } else if (event.getEntity() instanceof EntityEvoker) {
            ArrayList<EntityItem> itemsToDrop = MoneyUtils.randomCoinValue(event, MoneyConfig.evokerDropMin, MoneyConfig.evokerDropMax);
            event.getDrops().addAll(itemsToDrop);
        } else if (event.getEntity() instanceof EntityGuardian) {
            ArrayList<EntityItem> itemsToDrop = MoneyUtils.randomCoinValue(event, MoneyConfig.guardianDropMin, MoneyConfig.guardianDropMax);
            event.getDrops().addAll(itemsToDrop);
        } else if (event.getEntity() instanceof EntityHusk) {
            ArrayList<EntityItem> itemsToDrop = MoneyUtils.randomCoinValue(event, MoneyConfig.huskDropMin, MoneyConfig.huskDropMax);
            event.getDrops().addAll(itemsToDrop);
        } else if (event.getEntity() instanceof EntityPolarBear) {
            ArrayList<EntityItem> itemsToDrop = MoneyUtils.randomCoinValue(event, MoneyConfig.polarBearDropMin, MoneyConfig.polarBearDropMax);
            event.getDrops().addAll(itemsToDrop);
        } else if (event.getEntity() instanceof EntityShulker) {
            ArrayList<EntityItem> itemsToDrop = MoneyUtils.randomCoinValue(event, MoneyConfig.shulkerDropMin, MoneyConfig.shulkerDropMax);
            event.getDrops().addAll(itemsToDrop);
        } else if (event.getEntity() instanceof EntitySkeletonHorse) {
            ArrayList<EntityItem> itemsToDrop = MoneyUtils.randomCoinValue(event, MoneyConfig.skeletonHorseDropMin, MoneyConfig.skeletonHorseDropMax);
            event.getDrops().addAll(itemsToDrop);
        } else if (event.getEntity() instanceof EntityStray) {
            ArrayList<EntityItem> itemsToDrop = MoneyUtils.randomCoinValue(event, MoneyConfig.strayDropMin, MoneyConfig.strayDropMax);
            event.getDrops().addAll(itemsToDrop);
        } else if (event.getEntity() instanceof EntityVex) {
            ArrayList<EntityItem> itemsToDrop = MoneyUtils.randomCoinValue(event, MoneyConfig.vexDropMin, MoneyConfig.vexDropMax);
            event.getDrops().addAll(itemsToDrop);
        } else if (event.getEntity() instanceof EntityZombieHorse) {
            ArrayList<EntityItem> itemsToDrop = MoneyUtils.randomCoinValue(event, MoneyConfig.zombieHorseDropMin, MoneyConfig.zombieHorseDropMax);
            event.getDrops().addAll(itemsToDrop);
        }
    }

    @SubscribeEvent(priority = EventPriority.NORMAL, receiveCanceled = true)
    public void onPlayerJoin(EntityJoinWorldEvent event) {
        if (event.getWorld().isRemote)
            return;
        if (!(event.getEntity() instanceof EntityPlayer))
            return;

        EntityPlayer player = (EntityPlayer) event.getEntity();

        if (!MoneyMod.db.exists("Players", player.getUniqueID().toString() + ".Balance")) {
            MoneyMod.db.set("Players", player.getUniqueID().toString() + ".Balance", 50000);
            player.inventory.addItemStackToInventory(new ItemStack(ModItems.creditCard));
        }
    }

    @SubscribeEvent(priority = EventPriority.NORMAL, receiveCanceled = true)
    public void onWorldLoad(WorldEvent.Load event) {
        if (event.getWorld().isRemote)
            return;
        System.out.println("CreateIt");
        MoneyMod.db = new Database("dipomoney");
        MoneyMod.db.put("Players");
    }
}