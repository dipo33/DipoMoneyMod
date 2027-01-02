package com.dipo33.moneymod.event;

import com.dipo33.moneymod.config.DropRange;
import com.dipo33.moneymod.config.MoneyConfig;
import com.dipo33.moneymod.config.SlimeSize;
import com.dipo33.moneymod.container.WalletContainer;
import com.dipo33.moneymod.init.ModItems;
import com.dipo33.moneymod.item.WalletItem;
import com.dipo33.moneymod.util.ItemUtils;
import com.dipo33.moneymod.util.MoneyUtils;
import com.dipo33.moneymod.util.VanillaConstants;
import com.dipo33.moneymod.world.AccountWorldSavedData;
import cpw.mods.fml.common.eventhandler.Event;
import cpw.mods.fml.common.eventhandler.EventPriority;
import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import cpw.mods.fml.common.gameevent.PlayerEvent;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityList;
import net.minecraft.entity.monster.EntitySkeleton;
import net.minecraft.entity.monster.EntitySlime;
import net.minecraft.entity.monster.EntityZombie;
import net.minecraft.entity.monster.IMob;
import net.minecraft.entity.passive.EntityHorse;
import net.minecraft.entity.passive.EntityOcelot;
import net.minecraft.entity.passive.EntityWolf;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.item.ItemStack;
import net.minecraftforge.event.entity.living.LivingDropsEvent;
import net.minecraftforge.event.entity.player.EntityItemPickupEvent;
import net.minecraftforge.event.world.WorldEvent;

import java.util.Map;
import java.util.Objects;
import javax.annotation.Nullable;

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
        if (!MoneyConfig.doMobsDropMoney || !event.entity.worldObj.getGameRules().getGameRuleBooleanValue(VanillaConstants.DO_MOB_LOOT))
            return;

        // Like vanilla loot, baby animals drop nothing while baby monsters do
        if (event.entityLiving.isChild() && !(event.entity instanceof IMob))
            return;

        final DropRange drop = getDrop(event.entity);
        if (drop != null)
            MoneyUtils.addRandomMoneyDrop(event, drop.min, drop.max);
    }

    @Nullable
    private static DropRange getDrop(Entity entity) {
        final DropRange custom = MoneyConfig.CUSTOM_DROPS.get(EntityList.getEntityString(entity));
        if (custom != null)
            return custom;

        if (entity instanceof EntitySlime)
            return getSlimeDrop((EntitySlime) entity);
        if (entity instanceof EntityZombie && ((EntityZombie) entity).isVillager())
            return MoneyConfig.zombieVillagerDrop;
        if (entity instanceof EntitySkeleton && ((EntitySkeleton) entity).getSkeletonType() == VanillaConstants.WITHER_SKELETON_TYPE)
            return MoneyConfig.witherSkeletonDrop;
        if (entity instanceof EntityWolf && ((EntityWolf) entity).isTamed())
            return MoneyConfig.dogDrop;
        if (entity instanceof EntityOcelot && ((EntityOcelot) entity).isTamed())
            return MoneyConfig.catDrop;
        if (entity instanceof EntityHorse)
            return getHorseDrop((EntityHorse) entity);

        return findByClass(MoneyConfig.ENTITIES, entity);
    }

    @Nullable
    private static DropRange getSlimeDrop(EntitySlime slime) {
        final Map<SlimeSize, DropRange> sizes = Objects.requireNonNull(findByClass(MoneyConfig.SLIMES, slime));
        return sizes.get(SlimeSize.fromSize(slime.getSlimeSize()));
    }

    @Nullable
    private static DropRange getHorseDrop(EntityHorse horse) {
        switch (horse.getHorseType()) {
            case VanillaConstants.DONKEY_TYPE:
                return MoneyConfig.donkeyDrop;
            case VanillaConstants.MULE_TYPE:
                return MoneyConfig.muleDrop;
            case VanillaConstants.ZOMBIE_HORSE_TYPE:
                return MoneyConfig.zombieHorseDrop;
            case VanillaConstants.SKELETON_HORSE_TYPE:
                return MoneyConfig.skeletonHorseDrop;
            default:
                return findByClass(MoneyConfig.ENTITIES, horse);
        }
    }

    /**
     * Returns the value of the entity's class or of its closest superclass, so subclasses from other mods are covered.
     */
    @Nullable
    private static <T> T findByClass(Map<Class<? extends Entity>, T> values, Entity entity) {
        for (Class<?> type = entity.getClass(); type != null; type = type.getSuperclass()) {
            final T value = values.get(type);
            if (value != null)
                return value;
        }
        return null;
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
        AccountWorldSavedData.verifyIntegrity(event.world);
        AccountWorldSavedData.Migration.run(event.world);
    }
}
