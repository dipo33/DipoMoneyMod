package com.dipo33.moneymod.container;

import com.dipo33.moneymod.atm.AtmSession;
import com.dipo33.moneymod.container.slot.AtmInputSlot;
import com.dipo33.moneymod.container.slot.AtmOutputSlot;
import com.dipo33.moneymod.network.ModPacketHandler;
import com.dipo33.moneymod.network.message.client.AtmDisplayMessage;
import com.dipo33.moneymod.tileentity.AtmTileEntity;
import com.dipo33.moneymod.util.MoneyUtils;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;

import javax.annotation.Nullable;

public class AtmContainer extends HeldItemContainer {

    private static final int SLOTS_LEFT = 8;
    private static final int INPUT_TOP = 40;
    private static final int OUTPUT_TOP = 90;
    private static final int INVENTORY_TOP = 140;

    private final AtmTileEntity tileEntity;
    /**
     * Only exists on the server.
     */
    @Nullable
    private final AtmSession session;

    public AtmContainer(InventoryPlayer playerInventory, AtmTileEntity tileEntity, @Nullable AtmSession session) {
        super(playerInventory);
        this.tileEntity = tileEntity;
        this.session = session;
        if (session != null)
            tileEntity.lockAtm();

        addInputSlots();
        addOutputSlots();
        addPlayerSlots(playerInventory, SLOTS_LEFT, INVENTORY_TOP);
    }

    private void addInputSlots() {
        for (int i = 0; i < AtmTileEntity.INPUT_SLOTS; i++) {
            this.addSlotToContainer(new AtmInputSlot(tileEntity, i, getSlotX(i), INPUT_TOP + getSlotY(i)));
        }
    }

    private void addOutputSlots() {
        for (int i = 0; i < AtmTileEntity.OUTPUT_SLOTS; i++) {
            this.addSlotToContainer(new AtmOutputSlot(tileEntity, AtmTileEntity.INPUT_SLOTS + i, getSlotX(i), OUTPUT_TOP + getSlotY(i)));
        }
    }

    private static int getSlotX(int index) {
        return SLOTS_LEFT + index % COLUMNS * SLOT_SIZE;
    }

    private static int getSlotY(int index) {
        return index / COLUMNS * SLOT_SIZE;
    }

    @Nullable
    public AtmSession getSession() {
        return session;
    }

    public AtmTileEntity getTileEntity() {
        return tileEntity;
    }

    @Override
    public ItemStack transferStackInSlot(EntityPlayer player, int index) {
        final Slot slot = this.inventorySlots.get(index);
        if (!slot.getHasStack())
            return null;

        final ItemStack stack = slot.getStack();
        final ItemStack original = stack.copy();
        final boolean fromAtm = index < AtmTileEntity.INV_SIZE;
        // Merging doesn't ask the slots what they accept, so only money may be moved into the input
        final boolean moved = fromAtm
            ? mergeItemStack(stack, AtmTileEntity.INV_SIZE, this.inventorySlots.size(), true)
            : MoneyUtils.hasMonetaryValue(stack) && mergeItemStack(stack, 0, AtmTileEntity.INPUT_SLOTS, false);
        if (!moved)
            return null;

        if (stack.stackSize == 0)
            slot.putStack(null);
        else
            slot.onSlotChanged();

        slot.onPickupFromSlot(player, stack);
        return original;
    }

    @Override
    public void detectAndSendChanges() {
        super.detectAndSendChanges();
        if (session != null && session.refreshBalance())
            ModPacketHandler.sendTo(new AtmDisplayMessage(windowId, session.getDisplay()), session.getPlayer());
    }

    @Override
    public boolean canInteractWith(EntityPlayer player) {
        return super.canInteractWith(player) && tileEntity.isUseableByPlayer(player);
    }

    @Override
    public void onContainerClosed(EntityPlayer player) {
        if (this.session != null)
            this.tileEntity.freeAtm();
        super.onContainerClosed(player);
    }
}
