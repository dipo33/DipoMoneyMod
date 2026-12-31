package com.dipo33.moneymod.event;

import com.dipo33.moneymod.MoneyMod;
import com.dipo33.moneymod.config.MoneyConfig;
import com.dipo33.moneymod.init.ModItems;
import com.dipo33.moneymod.item.WalletItem;
import com.dipo33.moneymod.util.MoneyUtils;
import com.dipo33.moneymod.world.AccountWorldSavedData;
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
import net.minecraft.entity.monster.IMob;
import net.minecraft.entity.passive.EntitySkeletonHorse;
import net.minecraft.entity.passive.EntityZombieHorse;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.item.ItemStack;
import net.minecraftforge.event.entity.living.LivingDropsEvent;
import net.minecraftforge.event.entity.player.EntityItemPickupEvent;
import net.minecraftforge.event.world.WorldEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.PlayerEvent;
import net.minecraftforge.items.ItemHandlerHelper;

@Mod.EventBusSubscriber(modid = MoneyMod.MOD_ID)
public class EventHandler {

    @SubscribeEvent
    public static void onItemPickup(EntityItemPickupEvent event) {
        ItemStack stack = event.getItem().getItem();
        if (!MoneyUtils.isMoney(stack))
            return;

        ItemStack remainder = stack.copy();

        InventoryPlayer inventory = event.getEntityPlayer().inventory;
        for (int slot = 0; slot < inventory.getSizeInventory() && !remainder.isEmpty(); slot++) {
            ItemStack wallet = inventory.getStackInSlot(slot);
            if (wallet.getItem() == ModItems.WALLET && WalletItem.isAutoPickupEnabled(wallet)) {
                remainder = ItemHandlerHelper.insertItemStacked(WalletItem.getInventory(wallet), remainder, false);
            }
        }
        stack.setCount(remainder.getCount());
        if (stack.isEmpty())
            event.setResult(Event.Result.ALLOW);
    }

    @SubscribeEvent(priority = EventPriority.NORMAL, receiveCanceled = true)
    public static void onEntityDropEvent(LivingDropsEvent event) {
        if (!MoneyConfig.shouldMobsDropMoney || !event.getEntity().getEntityWorld().getGameRules().getBoolean("doMobLoot"))
            return;

        // Like vanilla loot, baby animals drop nothing while baby monsters do
        if (event.getEntityLiving().isChild() && !(event.getEntity() instanceof IMob))
            return;

        if (event.getEntity() instanceof EntityPigZombie) {
            MoneyUtils.addRandomMoneyDrop(event, MoneyConfig.pigZombieDropMin, MoneyConfig.pigZombieDropMax);
        } else if (event.getEntity() instanceof EntityHusk) {
            MoneyUtils.addRandomMoneyDrop(event, MoneyConfig.huskDropMin, MoneyConfig.huskDropMax);
        } else if (event.getEntity() instanceof EntityZombieVillager) {
            MoneyUtils.addRandomMoneyDrop(event, MoneyConfig.zombieVillagerDropMin, MoneyConfig.zombieVillagerDropMax);
        } else if (event.getEntity() instanceof EntityZombie) {
            MoneyUtils.addRandomMoneyDrop(event, MoneyConfig.zombieDropMin, MoneyConfig.zombieDropMax);
        } else if (event.getEntity() instanceof EntitySkeleton) {
            MoneyUtils.addRandomMoneyDrop(event, MoneyConfig.skeletonDropMin, MoneyConfig.skeletonDropMax);
        } else if (event.getEntity() instanceof EntityWitherSkeleton) {
            MoneyUtils.addRandomMoneyDrop(event, MoneyConfig.witherSkeletonDropMin, MoneyConfig.witherSkeletonDropMax);
        } else if (event.getEntity() instanceof EntityCaveSpider) {
            MoneyUtils.addRandomMoneyDrop(event, MoneyConfig.caveSpiderDropMin, MoneyConfig.caveSpiderDropMax);
        } else if (event.getEntity() instanceof EntitySpider) {
            MoneyUtils.addRandomMoneyDrop(event, MoneyConfig.spiderDropMin, MoneyConfig.spiderDropMax);
        } else if (event.getEntity() instanceof EntityCreeper) {
            MoneyUtils.addRandomMoneyDrop(event, MoneyConfig.creeperDropMin, MoneyConfig.creeperDropMax);
        } else if (event.getEntity() instanceof EntitySilverfish) {
            MoneyUtils.addRandomMoneyDrop(event, MoneyConfig.silverfishDropMin, MoneyConfig.silverfishDropMax);
        } else if (event.getEntity() instanceof EntitySlime) {
            if (event.getEntity() instanceof EntityMagmaCube) {
                if (((EntityMagmaCube) event.getEntity()).getSlimeSize() >= 4) {
                    MoneyUtils.addRandomMoneyDrop(event, MoneyConfig.magmaCubeLDropMin, MoneyConfig.magmaCubeLDropMax);
                } else if (((EntityMagmaCube) event.getEntity()).getSlimeSize() >= 2) {
                    MoneyUtils.addRandomMoneyDrop(event, MoneyConfig.magmaCubeMDropMin, MoneyConfig.magmaCubeMDropMax);
                } else {
                    MoneyUtils.addRandomMoneyDrop(event, MoneyConfig.magmaCubeSDropMin, MoneyConfig.magmaCubeSDropMax);
                }
            } else {
                if (((EntitySlime) event.getEntity()).getSlimeSize() >= 4) {
                    MoneyUtils.addRandomMoneyDrop(event, MoneyConfig.slimeLDropMin, MoneyConfig.slimeLDropMax);
                } else if (((EntitySlime) event.getEntity()).getSlimeSize() >= 2) {
                    MoneyUtils.addRandomMoneyDrop(event, MoneyConfig.slimeMDropMin, MoneyConfig.slimeMDropMax);
                } else {
                    MoneyUtils.addRandomMoneyDrop(event, MoneyConfig.slimeSDropMin, MoneyConfig.slimeSDropMax);
                }
            }
        } else if (event.getEntity() instanceof EntityGhast) {
            MoneyUtils.addRandomMoneyDrop(event, MoneyConfig.ghastDropMin, MoneyConfig.ghastDropMax);
        } else if (event.getEntity() instanceof EntityBlaze) {
            MoneyUtils.addRandomMoneyDrop(event, MoneyConfig.blazeDropMin, MoneyConfig.blazeDropMax);
        } else if (event.getEntity() instanceof EntityEnderman) {
            MoneyUtils.addRandomMoneyDrop(event, MoneyConfig.endermanDropMin, MoneyConfig.endermanDropMax);
        } else if (event.getEntity() instanceof EntityWitch) {
            MoneyUtils.addRandomMoneyDrop(event, MoneyConfig.witchDropMin, MoneyConfig.witchDropMax);
        } else if (event.getEntity() instanceof EntityWither) {
            MoneyUtils.addRandomMoneyDrop(event, MoneyConfig.witherDropMin, MoneyConfig.witherDropMax);
        } else if (event.getEntity() instanceof EntityDragon) {
            MoneyUtils.addRandomMoneyDrop(event, MoneyConfig.enderDragonDropMin, MoneyConfig.enderDragonDropMax);
        } else if (event.getEntity() instanceof EntityElderGuardian) {
            MoneyUtils.addRandomMoneyDrop(event, MoneyConfig.elderGuardianDropMin, MoneyConfig.elderGuardianDropMax);
        } else if (event.getEntity() instanceof EntityEndermite) {
            MoneyUtils.addRandomMoneyDrop(event, MoneyConfig.endermiteDropMin, MoneyConfig.endermiteDropMax);
        } else if (event.getEntity() instanceof EntityEvoker) {
            MoneyUtils.addRandomMoneyDrop(event, MoneyConfig.evokerDropMin, MoneyConfig.evokerDropMax);
        } else if (event.getEntity() instanceof EntityGuardian) {
            MoneyUtils.addRandomMoneyDrop(event, MoneyConfig.guardianDropMin, MoneyConfig.guardianDropMax);
        } else if (event.getEntity() instanceof EntityPolarBear) {
            MoneyUtils.addRandomMoneyDrop(event, MoneyConfig.polarBearDropMin, MoneyConfig.polarBearDropMax);
        } else if (event.getEntity() instanceof EntityShulker) {
            MoneyUtils.addRandomMoneyDrop(event, MoneyConfig.shulkerDropMin, MoneyConfig.shulkerDropMax);
        } else if (event.getEntity() instanceof EntitySkeletonHorse) {
            MoneyUtils.addRandomMoneyDrop(event, MoneyConfig.skeletonHorseDropMin, MoneyConfig.skeletonHorseDropMax);
        } else if (event.getEntity() instanceof EntityStray) {
            MoneyUtils.addRandomMoneyDrop(event, MoneyConfig.strayDropMin, MoneyConfig.strayDropMax);
        } else if (event.getEntity() instanceof EntityVex) {
            MoneyUtils.addRandomMoneyDrop(event, MoneyConfig.vexDropMin, MoneyConfig.vexDropMax);
        } else if (event.getEntity() instanceof EntityZombieHorse) {
            MoneyUtils.addRandomMoneyDrop(event, MoneyConfig.zombieHorseDropMin, MoneyConfig.zombieHorseDropMax);
        }
    }

    @SubscribeEvent
    public static void onPlayerLogin(PlayerEvent.PlayerLoggedInEvent event) {
        final EntityPlayer player = event.player;
        if (AccountWorldSavedData.get(player.world).createAccount(player.getUniqueID(), player.getGameProfile().getName())) {
            ItemHandlerHelper.giveItemToPlayer(player, new ItemStack(ModItems.CREDIT_CARD));
        }
    }

    @SubscribeEvent
    public static void onWorldLoad(WorldEvent.Load event) {
        // The overworld loads first, and the accounts are shared by all dimensions.
        if (event.getWorld().isRemote || event.getWorld().provider.getDimension() != 0)
            return;
        AccountWorldSavedData.Migration.run(event.getWorld());
    }
}
