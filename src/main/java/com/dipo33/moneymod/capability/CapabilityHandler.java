package com.dipo33.moneymod.capability;

import com.dipo33.moneymod.MoneyMod;
import com.dipo33.moneymod.capability.provider.CreditCardProvider;
import com.dipo33.moneymod.capability.provider.WalletProvider;
import com.dipo33.moneymod.init.ModItems;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.event.AttachCapabilitiesEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;

public class CapabilityHandler {
    public static final ResourceLocation WALLET_CAP = new ResourceLocation(MoneyMod.MODID, "wallet");
    public static final ResourceLocation CREDIT_CARD_CAP = new ResourceLocation(MoneyMod.MODID, "credit_card");
    public static final ResourceLocation BANK_ACCOUNT_CAP = new ResourceLocation(MoneyMod.MODID, "bank_account");

    @SubscribeEvent
    public void attachCapabilityStack(AttachCapabilitiesEvent<ItemStack> event) {
        if (event.getObject().getItem() == ModItems.WALLET.get())
            event.addCapability(WALLET_CAP, new WalletProvider());
        else if (event.getObject().getItem() == ModItems.CREDIT_CARD.get())
            event.addCapability(CREDIT_CARD_CAP, new CreditCardProvider());
    }
}
