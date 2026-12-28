package com.dipo33.moneymod.init;

import com.dipo33.moneymod.MoneyMod;
import com.dipo33.moneymod.client.renderer.AtmItemRenderer;
import com.dipo33.moneymod.client.renderer.AtmTileEntityRenderer;
import com.dipo33.moneymod.entity.villager.ModVillagerTrades;
import com.dipo33.moneymod.event.EventHandler;
import com.dipo33.moneymod.network.GuiHandler;
import com.dipo33.moneymod.tileentity.AtmTileEntity;
import com.dipo33.moneymod.util.Reference;
import cpw.mods.fml.client.registry.ClientRegistry;
import cpw.mods.fml.common.FMLCommonHandler;
import cpw.mods.fml.common.network.NetworkRegistry;
import cpw.mods.fml.common.registry.GameRegistry;
import cpw.mods.fml.common.registry.VillagerRegistry;
import net.minecraft.item.Item;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.client.MinecraftForgeClient;
import net.minecraftforge.common.MinecraftForge;

public class ModRegistration {

    public static void registerHandlers() {
        NetworkRegistry.INSTANCE.registerGuiHandler(MoneyMod.instance, new GuiHandler());

        final EventHandler eventHandler = new EventHandler();
        MinecraftForge.EVENT_BUS.register(eventHandler);
        // Player login events are posted on FML's bus.
        FMLCommonHandler.instance().bus().register(eventHandler);
    }

    public static void registerTileEntities() {
        GameRegistry.registerTileEntity(AtmTileEntity.class, Reference.MODID + ":te_atm");
    }

    public static void registerVillagers() {
        VillagerRegistry.instance().registerVillageTradeHandler(ModVillagerTrades.VILLAGER_EXCHANGER_ID,
            new ModVillagerTrades());
        VillagerRegistry.instance().registerVillagerId(ModVillagerTrades.VILLAGER_EXCHANGER_ID);
        VillagerRegistry.instance().registerVillagerSkin(ModVillagerTrades.VILLAGER_EXCHANGER_ID,
            new ResourceLocation(Reference.MODID, "textures/entity/exchanger.png"));
    }

    public static void registerRenderers() {
        ClientRegistry.bindTileEntitySpecialRenderer(AtmTileEntity.class, new AtmTileEntityRenderer());
        MinecraftForgeClient.registerItemRenderer(Item.getItemFromBlock(ModBlocks.atm), new AtmItemRenderer());
    }
}
