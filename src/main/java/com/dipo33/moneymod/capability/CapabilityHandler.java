package com.dipo33.moneymod.capability;

import com.dipo33.moneymod.MoneyMod;
import com.dipo33.moneymod.capability.provider.CreditCardProvider;
import com.dipo33.moneymod.capability.provider.WalletProvider;
import com.dipo33.moneymod.init.ModItems;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.event.AttachCapabilitiesEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

@Mod.EventBusSubscriber(modid = MoneyMod.MOD_ID)
public class CapabilityHandler {

    public static final ResourceLocation WALLET_CAPABILITY = new ResourceLocation(MoneyMod.MOD_ID, "wallet");
    public static final ResourceLocation CREDIT_CARD_CAPABILITY = new ResourceLocation(MoneyMod.MOD_ID, "credit_card");
    public static final ResourceLocation ATM_CAPABILITY = new ResourceLocation(MoneyMod.MOD_ID, "atm");

    @SubscribeEvent
    public static void attachCapability(AttachCapabilitiesEvent<ItemStack> event) {
        if (event.getObject().getItem() == ModItems.WALLET)
            event.addCapability(WALLET_CAPABILITY, new WalletProvider());
        else if (event.getObject().getItem() == ModItems.CREDIT_CARD)
            event.addCapability(CREDIT_CARD_CAPABILITY, new CreditCardProvider());
        //event.addCapability(ATM_CAPABILITY, new AtmTileEntity());
    }
}
