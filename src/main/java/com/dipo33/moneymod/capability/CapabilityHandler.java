package com.dipo33.moneymod.capability;

import com.dipo33.moneymod.MoneyMod;
import com.dipo33.moneymod.capability.provider.CreditCardProvider;
import com.dipo33.moneymod.capability.provider.WalletProvider;
import com.dipo33.moneymod.init.ModItems;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.event.AttachCapabilitiesEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = MoneyMod.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class CapabilityHandler {

    public static final ResourceLocation WALLET_CAPABILITY = new ResourceLocation(MoneyMod.MOD_ID, "wallet");
    public static final ResourceLocation CREDIT_CARD_CAPABILITY = new ResourceLocation(MoneyMod.MOD_ID, "credit_card");
    public static final ResourceLocation BANK_ACCOUNT_CAPABILITY = new ResourceLocation(MoneyMod.MOD_ID, "bank_account");

    @SubscribeEvent
    public static void attachCapabilityStack(AttachCapabilitiesEvent<ItemStack> event) {
        if (event.getObject().getItem() == ModItems.WALLET.get())
            event.addCapability(WALLET_CAPABILITY, new WalletProvider());
        else if (event.getObject().getItem() == ModItems.CREDIT_CARD.get())
            event.addCapability(CREDIT_CARD_CAPABILITY, new CreditCardProvider());
    }
}
