package com.dipo33.moneymod.proxy;

import com.dipo33.moneymod.MoneyMod;
import com.dipo33.moneymod.client.renderer.AtmItemRenderer;
import com.dipo33.moneymod.client.renderer.AtmTileEntityRenderer;
import com.dipo33.moneymod.config.MoneyConfig;
import com.dipo33.moneymod.entity.villager.ModVillagerTrades;
import com.dipo33.moneymod.init.ModBlocks;
import com.dipo33.moneymod.tileentity.AtmTileEntity;
import cpw.mods.fml.client.registry.ClientRegistry;
import cpw.mods.fml.common.event.FMLInitializationEvent;
import cpw.mods.fml.common.network.simpleimpl.MessageContext;
import cpw.mods.fml.common.registry.VillagerRegistry;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.client.MinecraftForgeClient;

public class ClientProxy extends CommonProxy {

    @Override
    public void init(FMLInitializationEvent event) {
        super.init(event);
        registerRenderers();
    }

    @Override
    public EntityPlayer getPlayerEntity(MessageContext ctx) {
        return (ctx.side.isClient() ? Minecraft.getMinecraft().thePlayer : super.getPlayerEntity(ctx));
    }

    private void registerRenderers() {
        ClientRegistry.bindTileEntitySpecialRenderer(AtmTileEntity.class, new AtmTileEntityRenderer());
        MinecraftForgeClient.registerItemRenderer(Item.getItemFromBlock(ModBlocks.atm), new AtmItemRenderer());
        if (MoneyConfig.allowVillager)
            VillagerRegistry.instance().registerVillagerSkin(ModVillagerTrades.VILLAGER_EXCHANGER_ID,
                new ResourceLocation(MoneyMod.MOD_ID, "textures/entity/exchanger.png"));
    }
}
