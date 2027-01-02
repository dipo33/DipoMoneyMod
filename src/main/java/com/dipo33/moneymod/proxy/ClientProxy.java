package com.dipo33.moneymod.proxy;

import com.dipo33.moneymod.MoneyMod;
import com.dipo33.moneymod.client.font.EuroGlyph;
import com.dipo33.moneymod.client.renderer.AtmItemRenderer;
import com.dipo33.moneymod.client.renderer.AtmTileEntityRenderer;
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
        EuroGlyph.install();
    }

    @Override
    public EntityPlayer getPlayerEntity(MessageContext ctx) {
        return (ctx.side.isClient() ? Minecraft.getMinecraft().thePlayer : super.getPlayerEntity(ctx));
    }

    private void registerRenderers() {
        final AtmTileEntityRenderer atmRenderer = new AtmTileEntityRenderer();
        ClientRegistry.bindTileEntitySpecialRenderer(AtmTileEntity.class, atmRenderer);
        MinecraftForgeClient.registerItemRenderer(Item.getItemFromBlock(ModBlocks.atm), new AtmItemRenderer(atmRenderer));
        VillagerRegistry.instance().registerVillagerSkin(ModVillagerTrades.VILLAGER_EXCHANGER_ID,
            new ResourceLocation(MoneyMod.MOD_ID, "textures/entity/exchanger.png"));
    }
}
