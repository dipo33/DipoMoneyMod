package com.dipo33.moneymod.register;

import net.minecraft.util.ResourceLocation;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import net.minecraftforge.fml.common.registry.GameRegistry;
import com.dipo33.moneymod.MoneyMod;
import com.dipo33.moneymod.handler.CapabilityHandler;
import com.dipo33.moneymod.handler.EventHandlerDipo;
import com.dipo33.moneymod.handler.GuiHandler;
import com.dipo33.moneymod.tileentity.TileEntityATM;
import com.dipo33.moneymod.utils.Reference;

public class CommonRegisters {

    public static void registerHandlers() {
        NetworkRegistry.INSTANCE.registerGuiHandler(MoneyMod.instance, new GuiHandler());
        MinecraftForge.EVENT_BUS.register(new CapabilityHandler());
        MinecraftForge.EVENT_BUS.register(new EventHandlerDipo());
    }

    public static void registerTileEntities() {
        GameRegistry.registerTileEntity(TileEntityATM.class, new ResourceLocation(Reference.MODID, "atm"));
    }
}