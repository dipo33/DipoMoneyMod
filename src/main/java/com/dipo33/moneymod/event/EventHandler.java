package com.dipo33.moneymod.event;

import com.dipo33.moneymod.MoneyMod;
import com.dipo33.moneymod.config.DropRange;
import com.dipo33.moneymod.config.MoneyConfig;
import com.dipo33.moneymod.config.SlimeSize;
import com.dipo33.moneymod.init.ModItems;
import com.dipo33.moneymod.item.WalletItem;
import com.dipo33.moneymod.util.MoneyUtils;
import com.dipo33.moneymod.util.VanillaConstants;
import com.dipo33.moneymod.world.AccountWorldSavedData;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.monster.EntitySlime;
import net.minecraft.entity.monster.IMob;
import net.minecraft.entity.passive.EntityOcelot;
import net.minecraft.entity.passive.EntityWolf;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.item.ItemStack;
import net.minecraftforge.event.entity.living.LivingDropsEvent;
import net.minecraftforge.event.entity.player.EntityItemPickupEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.gameevent.PlayerEvent;
import net.minecraftforge.fml.event.server.FMLServerStartingEvent;
import net.minecraftforge.items.ItemHandlerHelper;

import java.util.Map;
import javax.annotation.Nullable;

@Mod.EventBusSubscriber(modid = MoneyMod.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class EventHandler {

    @SubscribeEvent
    public static void onServerStarting(FMLServerStartingEvent event) {
        AccountWorldSavedData.verifyIntegrity(event.getServer());
    }

    @SubscribeEvent
    public static void onPlayerLogin(PlayerEvent.PlayerLoggedInEvent event) {
        final EntityPlayer player = event.getPlayer();
        if (AccountWorldSavedData.get(player.world).createAccount(player.getUniqueID(), player.getGameProfile().getName())) {
            ItemHandlerHelper.giveItemToPlayer(player, new ItemStack(ModItems.CREDIT_CARD));
        }
    }

    @SubscribeEvent
    public static void onItemPickup(EntityItemPickupEvent event) {
        ItemStack stack = event.getItem().getItem();
        if (!MoneyUtils.isMoney(stack)) {
            return;
        }

        ItemStack remainder = stack.copy();

        InventoryPlayer inventory = event.getEntityPlayer().inventory;
        for (int slot = 0; slot < inventory.getSizeInventory() && !remainder.isEmpty(); slot++) {
            ItemStack wallet = inventory.getStackInSlot(slot);
            if (wallet.getItem() == ModItems.WALLET && WalletItem.isAutoPickupEnabled(wallet)) {
                remainder = ItemHandlerHelper.insertItemStacked(WalletItem.getInventory(wallet), remainder, false);
            }
        }
        stack.setCount(remainder.getCount());
        if (stack.isEmpty()) {
            event.setResult(Event.Result.ALLOW);
        }
    }

    @SubscribeEvent
    public static void onEntityDropEvent(LivingDropsEvent event) {
        if (!MoneyConfig.doMobsDropMoney || !event.getEntity().world.getGameRules().getBoolean(VanillaConstants.DO_MOB_LOOT))
            return;

        // Like vanilla loot, baby animals drop nothing while baby monsters do
        if (event.getEntityLiving().isChild() && !(event.getEntity() instanceof IMob))
            return;

        final DropRange drop = getDrop(event.getEntity());
        if (drop != null)
            MoneyUtils.addRandomMoneyDrop(event, drop.min, drop.max);
    }

    @Nullable
    private static DropRange getDrop(Entity entity) {
        final DropRange custom = MoneyConfig.CUSTOM_DROPS.get(String.valueOf(entity.getType().getRegistryName()));
        if (custom != null)
            return custom;

        if (entity instanceof EntitySlime)
            return getSlimeDrop((EntitySlime) entity);
        if (entity.getType() == EntityType.WOLF && ((EntityWolf) entity).isTamed())
            return MoneyConfig.dogDrop;
        if (entity.getType() == EntityType.OCELOT && ((EntityOcelot) entity).isTamed())
            return MoneyConfig.catDrop;

        return MoneyConfig.ENTITIES.get(entity.getType());
    }

    @Nullable
    private static DropRange getSlimeDrop(EntitySlime slime) {
        final Map<SlimeSize, DropRange> sizes = MoneyConfig.SLIMES.get(slime.getType());
        if (sizes == null)
            return null;

        return sizes.get(SlimeSize.fromSize(slime.getSlimeSize()));
    }
}
