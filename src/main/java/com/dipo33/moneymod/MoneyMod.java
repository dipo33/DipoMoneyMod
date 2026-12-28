package com.dipo33.moneymod;

import com.dipo33.moneymod.proxy.CommonProxy;
import cpw.mods.fml.common.Mod;
import cpw.mods.fml.common.Mod.EventHandler;
import cpw.mods.fml.common.Mod.Instance;
import cpw.mods.fml.common.SidedProxy;
import cpw.mods.fml.common.event.FMLInitializationEvent;
import cpw.mods.fml.common.event.FMLPreInitializationEvent;

@Mod(modid = MoneyMod.MOD_ID, name = MoneyMod.MOD_NAME, version = MoneyMod.VERSION)
public class MoneyMod {

    public static final String MOD_ID = "dipomoneymod";
    public static final String MOD_NAME = "Dipo's Money Mod";
    public static final String VERSION = Tags.VERSION;
    public static final String CLIENT_PROXY = "com.dipo33.moneymod.proxy.ClientProxy";
    public static final String SERVER_PROXY = "com.dipo33.moneymod.proxy.CommonProxy";

    @Instance(MOD_ID)
    public static MoneyMod instance;

    @SidedProxy(clientSide = CLIENT_PROXY, serverSide = SERVER_PROXY)
    public static CommonProxy proxy;

    @EventHandler
    public void preInit(FMLPreInitializationEvent event) {
        proxy.preInit(event);
    }

    @EventHandler
    public void init(FMLInitializationEvent event) {
        proxy.init(event);
    }
}
