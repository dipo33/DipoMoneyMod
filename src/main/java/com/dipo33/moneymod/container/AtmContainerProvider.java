package com.dipo33.moneymod.container;

import com.dipo33.moneymod.MoneyMod;
import com.dipo33.moneymod.atm.AtmSession;
import com.dipo33.moneymod.tileentity.AtmTileEntity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.Container;
import net.minecraft.util.EnumHand;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.world.IInteractionObject;

import javax.annotation.Nullable;

/**
 * Opens the screen of an ATM for the card held in the given hand.
 */
public class AtmContainerProvider implements IInteractionObject {

    public static final ResourceLocation GUI_ID = new ResourceLocation(MoneyMod.MOD_ID, "atm");

    private final AtmTileEntity atm;
    private final EnumHand hand;
    private final AtmSession session;

    public AtmContainerProvider(AtmTileEntity atm, EnumHand hand, AtmSession session) {
        this.atm = atm;
        this.hand = hand;
        this.session = session;
    }

    @Override
    public Container createContainer(InventoryPlayer playerInventory, EntityPlayer player) {
        return new AtmContainer(playerInventory, this.atm, this.hand, this.session);
    }

    @Override
    public String getGuiID() {
        return GUI_ID.toString();
    }

    @Override
    public ITextComponent getName() {
        return this.atm.getName();
    }

    @Override
    public boolean hasCustomName() {
        return this.atm.hasCustomName();
    }

    @Nullable
    @Override
    public ITextComponent getCustomName() {
        return this.atm.getCustomName();
    }
}
