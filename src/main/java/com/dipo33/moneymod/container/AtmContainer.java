package com.dipo33.moneymod.container;

import com.dipo33.moneymod.atm.AtmSession;
import com.dipo33.moneymod.container.slot.AtmOutputSlot;
import com.dipo33.moneymod.container.slot.AtmSlot;
import com.dipo33.moneymod.network.ModPacketHandler;
import com.dipo33.moneymod.network.message.client.AtmDisplayMessage;
import com.dipo33.moneymod.tileentity.AtmTileEntity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.items.IItemHandler;

import javax.annotation.Nullable;
import java.util.Objects;

public class AtmContainer extends HeldItemContainer {

    private static final int SLOTS_LEFT = 8;
    private static final int INPUT_TOP = 40;
    private static final int OUTPUT_TOP = 90;
    private static final int INVENTORY_TOP = 140;
    private static final double MAX_DISTANCE_SQUARED = 64.0;

    private final AtmTileEntity tileEntity;
    /**
     * Only exists on the server.
     */
    @Nullable
    private final AtmSession session;

    public AtmContainer(InventoryPlayer playerInventory, AtmTileEntity tileEntity, EnumHand hand,
                        @Nullable AtmSession session) {
        super(playerInventory, hand);
        this.tileEntity = tileEntity;
        this.session = session;
        if (session != null)
            tileEntity.lockAtm();

        final IItemHandler inventory = Objects.requireNonNull(
            tileEntity.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, null));
        addInputSlots(inventory);
        addOutputSlots(inventory);
        addPlayerSlots(playerInventory, SLOTS_LEFT, INVENTORY_TOP);
    }

    private void addInputSlots(IItemHandler inventory) {
        for (int i = 0; i < AtmTileEntity.INPUT_SLOTS; i++) {
            this.addSlotToContainer(new AtmSlot(tileEntity, inventory, i, getSlotX(i), INPUT_TOP + getSlotY(i)));
        }
    }

    private void addOutputSlots(IItemHandler inventory) {
        for (int i = 0; i < AtmTileEntity.OUTPUT_SLOTS; i++) {
            this.addSlotToContainer(new AtmOutputSlot(tileEntity, inventory, AtmTileEntity.INPUT_SLOTS + i, getSlotX(i), OUTPUT_TOP + getSlotY(i)));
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
            return ItemStack.EMPTY;

        final ItemStack stack = slot.getStack();
        final ItemStack original = stack.copy();
        final boolean fromAtm = index < AtmTileEntity.INV_SIZE;
        final boolean moved = fromAtm
            ? mergeItemStack(stack, AtmTileEntity.INV_SIZE, this.inventorySlots.size(), true)
            : mergeItemStack(stack, 0, AtmTileEntity.INPUT_SLOTS, false);
        if (!moved)
            return ItemStack.EMPTY;

        if (stack.isEmpty())
            slot.putStack(ItemStack.EMPTY);
        else
            slot.onSlotChanged();

        slot.onTake(player, stack);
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
        final BlockPos pos = tileEntity.getPos();
        return super.canInteractWith(player) && player.world.getTileEntity(pos) == tileEntity
            && player.getDistanceSqToCenter(pos) <= MAX_DISTANCE_SQUARED;
    }

    @Override
    public void onContainerClosed(EntityPlayer player) {
        if (this.session != null)
            this.tileEntity.freeAtm();
        super.onContainerClosed(player);
    }
}
