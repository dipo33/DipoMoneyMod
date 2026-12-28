package com.dipo33.moneymod.init;

import com.dipo33.moneymod.MoneyMod;
import com.dipo33.moneymod.capability.CapabilityHandler;
import com.dipo33.moneymod.event.EventHandler;
import com.dipo33.moneymod.network.GuiHandler;
import com.dipo33.moneymod.tileentity.AtmTileEntity;
import com.dipo33.moneymod.util.Reference;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import net.minecraftforge.fml.common.registry.GameRegistry;

public class ModRegistration {

    public static void registerHandlers() {
        NetworkRegistry.INSTANCE.registerGuiHandler(MoneyMod.instance, new GuiHandler());
        MinecraftForge.EVENT_BUS.register(new CapabilityHandler());
        MinecraftForge.EVENT_BUS.register(new EventHandler());
    }

    public static void registerTileEntities() {
        GameRegistry.registerTileEntity(AtmTileEntity.class, new ResourceLocation(Reference.MODID, "atm"));
    }
}
