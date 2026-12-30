package com.dipo33.moneymod.event;

import com.dipo33.moneymod.MoneyMod;
import com.dipo33.moneymod.capability.provider.WalletProvider;
import com.dipo33.moneymod.config.MoneyConfig;
import com.dipo33.moneymod.entity.villager.ModVillagerTrades;
import com.dipo33.moneymod.init.ModItems;
import com.dipo33.moneymod.init.ModVillagerProfessions;
import com.dipo33.moneymod.util.MoneyUtils;
import com.dipo33.moneymod.world.AccountWorldSavedData;
import net.minecraft.entity.merchant.villager.VillagerTrades;
import net.minecraft.entity.monster.SlimeEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Tuple;
import net.minecraftforge.event.entity.living.LivingDropsEvent;
import net.minecraftforge.event.entity.player.EntityItemPickupEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.event.village.VillagerTradesEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.server.FMLServerStartingEvent;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.ItemHandlerHelper;

import java.util.List;

@Mod.EventBusSubscriber(modid = MoneyMod.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class EventHandler {

    @SubscribeEvent
    public static void onItemPickup(EntityItemPickupEvent event) {
        ItemStack stack = event.getItem().getItem();
        if (!MoneyUtils.isMoney(stack))
            return;

        ItemStack remainder = stack.copy();

        PlayerInventory inventory = event.getPlayer().inventory;
        for (int slot = 0; slot < 36 && remainder != ItemStack.EMPTY; slot++) {
            if (inventory.mainInventory.get(slot).getItem() == ModItems.WALLET.get()) {
                IItemHandler walletInventory = inventory.mainInventory.get(slot).getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY).orElseThrow(
                    () -> new NullPointerException("Null WALLET capability")
                );
                for (int walletSlot = 0; walletSlot < WalletProvider.INV_SIZE && remainder != ItemStack.EMPTY; walletSlot++) {
                    remainder = walletInventory.insertItem(walletSlot, remainder, false);
                }
            }
        }
        stack.setCount(remainder.getCount());
        if (stack.isEmpty())
            event.setResult(Event.Result.ALLOW);
    }

    @SubscribeEvent
    public static void onEntityDropEvent(LivingDropsEvent event) {
        if (!MoneyConfig.doMobsDropMoney)
            return;
        if (MoneyConfig.ENTITIES.containsKey(event.getEntity().getType())) {
            Tuple<Integer, Integer> values = MoneyConfig.ENTITIES.get(event.getEntity().getType());
            MoneyUtils.addRandomMoneyDrop(event, values.getA(), values.getB());
        } else if (event.getEntity() instanceof SlimeEntity && MoneyConfig.SLIMES.containsKey(event.getEntity().getType())) {
            final SlimeEntity slime = (SlimeEntity) event.getEntity();
            Tuple<Integer, Integer> values = MoneyConfig.SLIMES.get(event.getEntity().getType()).get(slime.getSlimeSize());
            MoneyUtils.addRandomMoneyDrop(event, values.getA(), values.getB());
        }
    }

    @SubscribeEvent
    public static void onVillagerAddTrades(VillagerTradesEvent event) {
        if (event.getType() == ModVillagerProfessions.EXCHANGER.get()) {
            for (int i = 1; i < 6; i++) {
                List<VillagerTrades.ITrade> trades = ModVillagerTrades.EXCHANGER_TRADES.get(i);
                if (trades != null)
                    event.getTrades().put(i, trades);
            }
        }
    }/*
     */

    @SubscribeEvent
    public static void onServerStarting(FMLServerStartingEvent event) {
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
