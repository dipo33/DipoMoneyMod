package com.dipo33.moneymod.capability;

import com.dipo33.moneymod.capability.provider.CreditCardProvider;
import com.dipo33.moneymod.capability.provider.WalletProvider;
import com.dipo33.moneymod.init.ModItems;
import com.dipo33.moneymod.util.Reference;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.event.AttachCapabilitiesEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

@Mod.EventBusSubscriber(modid = Reference.MODID)
public class CapabilityHandler {
    public static final ResourceLocation WALLET_CAPABILITY = new ResourceLocation(Reference.MODID, "wallet");
    public static final ResourceLocation CREDIT_CARD_CAPABILITY = new ResourceLocation(Reference.MODID, "credit_card");
    public static final ResourceLocation ATM_CAPABILITY = new ResourceLocation(Reference.MODID, "atm");

    @SubscribeEvent
    public static void attachCapability(AttachCapabilitiesEvent<ItemStack> event) {
        if (event.getObject().getItem() == ModItems.wallet)
            event.addCapability(WALLET_CAPABILITY, new WalletProvider());
        else if (event.getObject().getItem() == ModItems.creditCard)
            event.addCapability(CREDIT_CARD_CAPABILITY, new CreditCardProvider());
        //event.addCapability(ATM_CAPABILITY, new AtmTileEntity());
    }
}
