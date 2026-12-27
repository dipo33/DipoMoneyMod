package com.dipo33.moneymod.register;

import cpw.mods.fml.client.registry.ClientRegistry;
import cpw.mods.fml.common.network.NetworkRegistry;
import cpw.mods.fml.common.registry.GameRegistry;
import cpw.mods.fml.common.registry.VillagerRegistry;
import net.minecraft.item.Item;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.client.MinecraftForgeClient;
import net.minecraftforge.common.MinecraftForge;
import com.dipo33.moneymod.MoneyMod;
import com.dipo33.moneymod.block.MoneyBlocks;
import com.dipo33.moneymod.handler.GuiHandler;
import com.dipo33.moneymod.handler.MoneyVillagerTradeHandler;
import com.dipo33.moneymod.handler.MyEventHandler;
import com.dipo33.moneymod.rendering.tileentity.ItemRenderATM;
import com.dipo33.moneymod.rendering.tileentity.RenderATM;
import com.dipo33.moneymod.tileentity.TileEntityATM;
import com.dipo33.moneymod.utils.Reference;

public class CommonRegisters {

    public static void registerEventHandlers() {
        MinecraftForge.EVENT_BUS.register(new MyEventHandler());
    }

    public static void registerHandlers() {
        NetworkRegistry.INSTANCE.registerGuiHandler(MoneyMod.instance, new GuiHandler());
    }

    public static void registerTileEntities() {
        GameRegistry.registerTileEntity(TileEntityATM.class, Reference.MODID + ":te_atm");
    }

    public static void registerVillagers() {
        VillagerRegistry.instance().registerVillageTradeHandler(MoneyVillagerTradeHandler.VILLAGER_EXCHANGER_ID,
                new MoneyVillagerTradeHandler());
        VillagerRegistry.instance().registerVillagerId(MoneyVillagerTradeHandler.VILLAGER_EXCHANGER_ID);
        VillagerRegistry.instance().registerVillagerSkin(MoneyVillagerTradeHandler.VILLAGER_EXCHANGER_ID,
                new ResourceLocation(Reference.MODID, "textures/entity/exchanger.png"));
    }

    public static void registerRenderers() {
        ClientRegistry.bindTileEntitySpecialRenderer(TileEntityATM.class, new RenderATM());
        MinecraftForgeClient.registerItemRenderer(Item.getItemFromBlock(MoneyBlocks.atm), new ItemRenderATM());
    }
}