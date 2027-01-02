package com.dipo33.moneymod.event;

import com.dipo33.moneymod.MoneyMod;
import com.dipo33.moneymod.config.DropRange;
import com.dipo33.moneymod.config.MoneyConfig;
import com.dipo33.moneymod.config.SlimeSize;
import com.dipo33.moneymod.entity.villager.ModVillagerTrades;
import com.dipo33.moneymod.init.ModItems;
import com.dipo33.moneymod.init.ModVillagerProfessions;
import com.dipo33.moneymod.item.WalletItem;
import com.dipo33.moneymod.util.MoneyUtils;
import com.dipo33.moneymod.world.AccountWorldSavedData;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.monster.IMob;
import net.minecraft.entity.monster.SlimeEntity;
import net.minecraft.entity.passive.WolfEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.world.GameRules;
import net.minecraftforge.event.entity.living.LivingDropsEvent;
import net.minecraftforge.event.entity.player.EntityItemPickupEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.event.village.VillagerTradesEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.server.FMLServerStartingEvent;
import net.minecraftforge.items.ItemHandlerHelper;

import javax.annotation.Nullable;
import java.util.Map;

@Mod.EventBusSubscriber(modid = MoneyMod.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class EventHandler {

    @SubscribeEvent
    public static void onItemPickup(EntityItemPickupEvent event) {
        ItemStack stack = event.getItem().getItem();
        if (!MoneyUtils.isMoney(stack))
            return;

        ItemStack remainder = stack.copy();

        PlayerInventory inventory = event.getPlayer().inventory;
        for (int slot = 0; slot < inventory.getSizeInventory() && !remainder.isEmpty(); slot++) {
            ItemStack wallet = inventory.getStackInSlot(slot);
            if (wallet.getItem() == ModItems.WALLET.get() && WalletItem.isAutoPickupEnabled(wallet)) {
                remainder = ItemHandlerHelper.insertItemStacked(WalletItem.getInventory(wallet), remainder, false);
            }
        }
        stack.setCount(remainder.getCount());
        if (stack.isEmpty())
            event.setResult(Event.Result.ALLOW);
    }

    @SubscribeEvent
    public static void onEntityDropEvent(LivingDropsEvent event) {
        if (!MoneyConfig.doMobsDropMoney || !event.getEntity().world.getGameRules().getBoolean(GameRules.DO_MOB_LOOT))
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

        if (entity instanceof SlimeEntity)
            return getSlimeDrop((SlimeEntity) entity);
        if (entity.getType() == EntityType.WOLF && ((WolfEntity) entity).isTamed())
            return MoneyConfig.dogDrop;

        return MoneyConfig.ENTITIES.get(entity.getType());
    }

    @Nullable
    private static DropRange getSlimeDrop(SlimeEntity slime) {
        final Map<SlimeSize, DropRange> sizes = MoneyConfig.SLIMES.get(slime.getType());
        if (sizes == null)
            return null;

        return sizes.get(SlimeSize.fromSize(slime.getSlimeSize()));
    }

    @SubscribeEvent
    public static void onVillagerAddTrades(VillagerTradesEvent event) {
        if (event.getType() == ModVillagerProfessions.EXCHANGER.get()) {
            event.getTrades().putAll(ModVillagerTrades.getExchangerTrades());
        }
    }

    @SubscribeEvent
    public static void onServerStarting(FMLServerStartingEvent event) {
        AccountWorldSavedData.verifyIntegrity(event.getServer());
        AccountWorldSavedData.Migration.run(event.getServer());
    }

    @SubscribeEvent
    public static void onPlayerLogin(PlayerEvent.PlayerLoggedInEvent event) {
        final PlayerEntity player = event.getPlayer();
        if (AccountWorldSavedData.get(player.world).createAccount(player.getUniqueID(), player.getGameProfile().getName())) {
            ItemHandlerHelper.giveItemToPlayer(player, new ItemStack(ModItems.CREDIT_CARD.get()));
        }
    }
}
