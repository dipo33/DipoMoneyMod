package com.dipo33.moneymod.event;

import com.dipo33.moneymod.config.MoneyConfig;
import com.dipo33.moneymod.container.WalletContainer;
import com.dipo33.moneymod.init.ModItems;
import com.dipo33.moneymod.item.WalletItem;
import com.dipo33.moneymod.util.ItemUtils;
import com.dipo33.moneymod.util.MoneyUtils;
import com.dipo33.moneymod.world.AccountWorldSavedData;
import cpw.mods.fml.common.eventhandler.Event;
import cpw.mods.fml.common.eventhandler.EventPriority;
import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import cpw.mods.fml.common.gameevent.PlayerEvent;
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
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.item.ItemStack;
import net.minecraftforge.event.entity.living.LivingDropsEvent;
import net.minecraftforge.event.entity.player.EntityItemPickupEvent;
import net.minecraftforge.event.world.WorldEvent;

public class EventHandler {

    @SubscribeEvent
    public void onItemPickup(EntityItemPickupEvent event) {
        ItemStack stack = event.item.getEntityItem();
        if (!MoneyUtils.isMoney(stack))
            return;

        InventoryPlayer inventory = event.entityPlayer.inventory;
        for (int slot = 0; slot < inventory.getSizeInventory() && stack.stackSize > 0; slot++) {
            ItemStack wallet = inventory.getStackInSlot(slot);
            if (wallet != null && wallet.getItem() == ModItems.WALLET && WalletItem.isAutoPickupEnabled(wallet)) {
                ItemUtils.insertItemStacked(WalletContainer.getWalletInventory(event.entityPlayer, wallet), stack);
            }
        }
        if (stack.stackSize == 0)
            event.setResult(Event.Result.ALLOW);
    }

    @SubscribeEvent(priority = EventPriority.NORMAL, receiveCanceled = true)
    public void onEntityDropEvent(LivingDropsEvent event) {
        if (!MoneyConfig.shouldMobsDropMoney || !event.entity.worldObj.getGameRules().getGameRuleBooleanValue("doMobLoot"))
            return;
        if (event.entity instanceof EntityPigZombie) {
            MoneyUtils.addRandomMoneyDrop(event, MoneyConfig.pigZombieDropMin, MoneyConfig.pigZombieDropMax);
        } else if (event.entity instanceof EntityZombie) {
            if (!((EntityZombie) event.entity).isVillager()) {
                MoneyUtils.addRandomMoneyDrop(event, MoneyConfig.zombieDropMin, MoneyConfig.zombieDropMax);
            } else {
                MoneyUtils.addRandomMoneyDrop(event, MoneyConfig.zombieVillagerDropMin, MoneyConfig.zombieVillagerDropMax);
            }
        } else if (event.entity instanceof EntitySkeleton) {
            if (((EntitySkeleton) event.entity).getSkeletonType() == 0) {
                MoneyUtils.addRandomMoneyDrop(event, MoneyConfig.skeletonDropMin, MoneyConfig.skeletonDropMax);
            } else if (((EntitySkeleton) event.entity).getSkeletonType() == 1) {
                MoneyUtils.addRandomMoneyDrop(event, MoneyConfig.witherSkeletonDropMin, MoneyConfig.witherSkeletonDropMax);
            }
        } else if (event.entity instanceof EntityCaveSpider) {
            MoneyUtils.addRandomMoneyDrop(event, MoneyConfig.caveSpiderDropMin, MoneyConfig.caveSpiderDropMax);
        } else if (event.entity instanceof EntitySpider) {
            MoneyUtils.addRandomMoneyDrop(event, MoneyConfig.spiderDropMin, MoneyConfig.spiderDropMax);
        } else if (event.entity instanceof EntityCreeper) {
            MoneyUtils.addRandomMoneyDrop(event, MoneyConfig.creeperDropMin, MoneyConfig.creeperDropMax);
        } else if (event.entity instanceof EntitySilverfish) {
            MoneyUtils.addRandomMoneyDrop(event, MoneyConfig.silverfishDropMin, MoneyConfig.silverfishDropMax);
        } else if (event.entity instanceof EntitySlime) {
            if (event.entity instanceof EntityMagmaCube) {
                if (((EntityMagmaCube) event.entity).getSlimeSize() >= 4) {
                    MoneyUtils.addRandomMoneyDrop(event, MoneyConfig.magmaCubeLDropMin, MoneyConfig.magmaCubeLDropMax);
                } else if (((EntityMagmaCube) event.entity).getSlimeSize() >= 2) {
                    MoneyUtils.addRandomMoneyDrop(event, MoneyConfig.magmaCubeMDropMin, MoneyConfig.magmaCubeMDropMax);
                } else {
                    MoneyUtils.addRandomMoneyDrop(event, MoneyConfig.magmaCubeSDropMin, MoneyConfig.magmaCubeSDropMax);
                }
            } else {
                if (((EntitySlime) event.entity).getSlimeSize() >= 4) {
                    MoneyUtils.addRandomMoneyDrop(event, MoneyConfig.slimeLDropMin, MoneyConfig.slimeLDropMax);
                } else if (((EntitySlime) event.entity).getSlimeSize() >= 2) {
                    MoneyUtils.addRandomMoneyDrop(event, MoneyConfig.slimeMDropMin, MoneyConfig.slimeMDropMax);
                } else {
                    MoneyUtils.addRandomMoneyDrop(event, MoneyConfig.slimeSDropMin, MoneyConfig.slimeSDropMax);
                }
            }
        } else if (event.entity instanceof EntityGhast) {
            MoneyUtils.addRandomMoneyDrop(event, MoneyConfig.ghastDropMin, MoneyConfig.ghastDropMax);
        } else if (event.entity instanceof EntityBlaze) {
            MoneyUtils.addRandomMoneyDrop(event, MoneyConfig.blazeDropMin, MoneyConfig.blazeDropMax);
        } else if (event.entity instanceof EntityEnderman) {
            MoneyUtils.addRandomMoneyDrop(event, MoneyConfig.endermanDropMin, MoneyConfig.endermanDropMax);
        } else if (event.entity instanceof EntityWitch) {
            MoneyUtils.addRandomMoneyDrop(event, MoneyConfig.witchDropMin, MoneyConfig.witchDropMax);
        } else if (event.entity instanceof EntityWither) {
            MoneyUtils.addRandomMoneyDrop(event, MoneyConfig.witherDropMin, MoneyConfig.witherDropMax);
        } else if (event.entity instanceof EntityDragon) {
            MoneyUtils.addRandomMoneyDrop(event, MoneyConfig.enderDragonDropMin, MoneyConfig.enderDragonDropMax);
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
