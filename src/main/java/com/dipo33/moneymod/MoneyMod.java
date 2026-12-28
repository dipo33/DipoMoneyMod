package com.dipo33.moneymod;

import com.dipo33.moneymod.proxy.CommonProxy;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.Mod.EventHandler;
import net.minecraftforge.fml.common.Mod.Instance;
import net.minecraftforge.fml.common.SidedProxy;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;

@Mod(modid = MoneyMod.MOD_ID, name = MoneyMod.MOD_NAME, version = MoneyMod.VERSION, updateJSON = MoneyMod.UPDATE_JSON)
public class MoneyMod {

    public static final String MOD_ID = "dipomoneymod";
    public static final String MOD_NAME = "Dipo's Money Mod";
    public static final String VERSION = Tags.VERSION;
    public static final String UPDATE_JSON = "https://dipo33.com/minecraft/dipomoneymod/update.json";
    public static final String CLIENT_PROXY = "com.dipo33.moneymod.proxy.ClientProxy";
    public static final String SERVER_PROXY = "com.dipo33.moneymod.proxy.CommonProxy";

    @SidedProxy(clientSide = CLIENT_PROXY, serverSide = SERVER_PROXY)
    public static CommonProxy proxy;

    @Instance(MOD_ID)
    public static MoneyMod instance;

    @EventHandler
    public void preInit(FMLPreInitializationEvent event) {
        proxy.preInit(event);
    }

    @EventHandler
    public void init(FMLInitializationEvent event) {
        proxy.init(event);
    }
}
