package com.dipo33.moneymod.container;

import com.dipo33.moneymod.MoneyMod;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.Container;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumHand;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.world.IInteractionObject;

import javax.annotation.Nullable;

/**
 * Opens the screen of the wallet held in the given hand.
 */
public class WalletContainerProvider implements IInteractionObject {

    public static final ResourceLocation GUI_ID = new ResourceLocation(MoneyMod.MOD_ID, "wallet");

    private final ItemStack wallet;
    private final EnumHand hand;

    public WalletContainerProvider(ItemStack wallet, EnumHand hand) {
        this.wallet = wallet;
        this.hand = hand;
    }

    @Override
    public Container createContainer(InventoryPlayer playerInventory, EntityPlayer player) {
        return new WalletContainer(playerInventory, this.hand);
    }

    @Override
    public String getGuiID() {
        return GUI_ID.toString();
    }

    @Override
    public ITextComponent getName() {
        return this.wallet.getDisplayName();
    }

    @Override
    public boolean hasCustomName() {
        return false;
    }

    @Nullable
    @Override
    public ITextComponent getCustomName() {
        return null;
    }
}
