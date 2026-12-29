package com.dipo33.moneymod.event;

import com.dipo33.moneymod.config.MoneyConfig;
import com.dipo33.moneymod.init.ModItems;
import com.dipo33.moneymod.util.ItemUtils;
import com.dipo33.moneymod.util.MoneyUtils;
import com.dipo33.moneymod.world.AccountWorldSavedData;
import cpw.mods.fml.common.eventhandler.EventPriority;
import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import cpw.mods.fml.common.gameevent.PlayerEvent;
import net.minecraft.entity.boss.EntityDragon;
import net.minecraft.entity.boss.EntityWither;
import net.minecraft.entity.item.EntityItem;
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
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraftforge.event.entity.living.LivingDropsEvent;
import net.minecraftforge.event.world.WorldEvent;

import java.util.ArrayList;

public class EventHandler {

    @SubscribeEvent(priority = EventPriority.NORMAL, receiveCanceled = true)
    public void onEntityDropEvent(LivingDropsEvent event) {
        if (!MoneyConfig.shouldMobsDropMoney)
            return;
        if (event.entity instanceof EntityZombie) {
            if (!((EntityZombie) event.entity).isVillager()) {
                ArrayList<EntityItem> itemsToDrop = MoneyUtils.randomCoinValue(event, MoneyConfig.zombieDropMin, MoneyConfig.zombieDropMax);
                event.drops.addAll(itemsToDrop);
            } else {
                ArrayList<EntityItem> itemsToDrop = MoneyUtils.randomCoinValue(event, MoneyConfig.zombieVillagerDropMin, MoneyConfig.zombieVillagerDropMax);
                event.drops.addAll(itemsToDrop);
            }
        } else if (event.entity instanceof EntitySkeleton) {
            if (((EntitySkeleton) event.entity).getSkeletonType() == 0) {
                ArrayList<EntityItem> itemsToDrop = MoneyUtils.randomCoinValue(event, MoneyConfig.skeletonDropMin, MoneyConfig.skeletonDropMax);
                event.drops.addAll(itemsToDrop);
            } else if (((EntitySkeleton) event.entity).getSkeletonType() == 1) {
                ArrayList<EntityItem> itemsToDrop = MoneyUtils.randomCoinValue(event, MoneyConfig.witherSkeletonDropMin, MoneyConfig.witherSkeletonDropMax);
                event.drops.addAll(itemsToDrop);
            }
        } else if (event.entity instanceof EntitySpider) {
            ArrayList<EntityItem> itemsToDrop = MoneyUtils.randomCoinValue(event, MoneyConfig.spiderDropMin, MoneyConfig.spiderDropMax);
            event.drops.addAll(itemsToDrop);
        } else if (event.entity instanceof EntityCreeper) {
            ArrayList<EntityItem> itemsToDrop = MoneyUtils.randomCoinValue(event, MoneyConfig.creeperDropMin, MoneyConfig.creeperDropMax);
            event.drops.addAll(itemsToDrop);
        } else if (event.entity instanceof EntitySilverfish) {
            ArrayList<EntityItem> itemsToDrop = MoneyUtils.randomCoinValue(event, MoneyConfig.silverfishDropMin, MoneyConfig.silverfishDropMax);
            event.drops.addAll(itemsToDrop);
        } else if (event.entity instanceof EntitySlime) {
            if (event.entity instanceof EntityMagmaCube) {
                if (((EntityMagmaCube) event.entity).getSlimeSize() == 1) {
                    ArrayList<EntityItem> itemsToDrop = MoneyUtils.randomCoinValue(event, MoneyConfig.magmaCubeSDropMin, MoneyConfig.magmaCubeSDropMax);
                    event.drops.addAll(itemsToDrop);
                } else if (((EntityMagmaCube) event.entity).getSlimeSize() == 4) {
                    ArrayList<EntityItem> itemsToDrop = MoneyUtils.randomCoinValue(event, MoneyConfig.magmaCubeLDropMin, MoneyConfig.magmaCubeLDropMax);
                    event.drops.addAll(itemsToDrop);
                } else {
                    ArrayList<EntityItem> itemsToDrop = MoneyUtils.randomCoinValue(event, MoneyConfig.magmaCubeMDropMin, MoneyConfig.magmaCubeMDropMax);
                    event.drops.addAll(itemsToDrop);
                }
            } else {
                if (((EntitySlime) event.entity).getSlimeSize() == 1) {
                    ArrayList<EntityItem> itemsToDrop = MoneyUtils.randomCoinValue(event, MoneyConfig.slimeSDropMin, MoneyConfig.slimeSDropMax);
                    event.drops.addAll(itemsToDrop);
                } else if (((EntitySlime) event.entity).getSlimeSize() == 4) {
                    ArrayList<EntityItem> itemsToDrop = MoneyUtils.randomCoinValue(event, MoneyConfig.slimeLDropMin, MoneyConfig.slimeLDropMax);
                    event.drops.addAll(itemsToDrop);
                } else {
                    ArrayList<EntityItem> itemsToDrop = MoneyUtils.randomCoinValue(event, MoneyConfig.slimeMDropMin, MoneyConfig.slimeMDropMax);
                    event.drops.addAll(itemsToDrop);
                }
            }
        } else if (event.entity instanceof EntityCaveSpider) {
            ArrayList<EntityItem> itemsToDrop = MoneyUtils.randomCoinValue(event, MoneyConfig.caveSpiderDropMin, MoneyConfig.caveSpiderDropMax);
            event.drops.addAll(itemsToDrop);
        } else if (event.entity instanceof EntityGhast) {
            ArrayList<EntityItem> itemsToDrop = MoneyUtils.randomCoinValue(event, MoneyConfig.ghastDropMin, MoneyConfig.ghastDropMax);
            event.drops.addAll(itemsToDrop);
        } else if (event.entity instanceof EntityBlaze) {
            ArrayList<EntityItem> itemsToDrop = MoneyUtils.randomCoinValue(event, MoneyConfig.blazeDropMin, MoneyConfig.blazeDropMax);
            event.drops.addAll(itemsToDrop);
        } else if (event.entity instanceof EntityPigZombie) {
            ArrayList<EntityItem> itemsToDrop = MoneyUtils.randomCoinValue(event, MoneyConfig.pigZombieDropMin, MoneyConfig.pigZombieDropMax);
            event.drops.addAll(itemsToDrop);
        } else if (event.entity instanceof EntityEnderman) {
            ArrayList<EntityItem> itemsToDrop = MoneyUtils.randomCoinValue(event, MoneyConfig.endermanDropMin, MoneyConfig.endermanDropMax);
            event.drops.addAll(itemsToDrop);
        } else if (event.entity instanceof EntityWitch) {
            ArrayList<EntityItem> itemsToDrop = MoneyUtils.randomCoinValue(event, MoneyConfig.witchDropMin, MoneyConfig.witchDropMax);
            event.drops.addAll(itemsToDrop);
        } else if (event.entity instanceof EntityWither) {
            ArrayList<EntityItem> itemsToDrop = MoneyUtils.randomCoinValue(event, MoneyConfig.witherDropMin, MoneyConfig.witherDropMax);
            event.drops.addAll(itemsToDrop);
        } else if (event.entity instanceof EntityDragon) {
            ArrayList<EntityItem> itemsToDrop = MoneyUtils.randomCoinValue(event, MoneyConfig.enderDragonDropMin, MoneyConfig.enderDragonDropMax);
            event.drops.addAll(itemsToDrop);
        }
    }

    @SubscribeEvent
    public void onPlayerLogin(PlayerEvent.PlayerLoggedInEvent event) {
        final EntityPlayer player = event.player;
        if (AccountWorldSavedData.get(player.worldObj).createAccount(player.getUniqueID(), player.getGameProfile().getName())) {
            ItemUtils.giveItemToPlayer(player, new ItemStack(ModItems.CREDIT_CARD));
        }
    }

    @SubscribeEvent
    public void onWorldLoad(WorldEvent.Load event) {
        // The overworld loads first, and the accounts are shared by all dimensions.
        if (event.world.isRemote || event.world.provider.dimensionId != 0)
            return;
        AccountWorldSavedData.Migration.run(event.world);
    }
}
