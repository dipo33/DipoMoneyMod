package com.dipo33.moneymod.capability;

import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.event.AttachCapabilitiesEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import com.dipo33.moneymod.capability.provider.WalletProvider;
import com.dipo33.moneymod.init.ModItems;
import com.dipo33.moneymod.util.Reference;

public class CapabilityHandler {
    public static final ResourceLocation WALLET_CAPABILITY = new ResourceLocation(Reference.MODID, "wallet");
    public static final ResourceLocation ATM_CAPABILITY = new ResourceLocation(Reference.MODID, "atm");

    @SubscribeEvent
    public void attachCapability(AttachCapabilitiesEvent<ItemStack> event) {
        if (event.getObject().getItem() == ModItems.wallet)
            event.addCapability(WALLET_CAPABILITY, new WalletProvider());
        //event.addCapability(ATM_CAPABILITY, new AtmTileEntity());
    }
}