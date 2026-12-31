package com.dipo33.moneymod.container;

import com.dipo33.moneymod.atm.AtmSession;
import com.dipo33.moneymod.init.ModBlocks;
import com.dipo33.moneymod.init.ModContainerTypes;
import com.dipo33.moneymod.tileentity.AtmTileEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.entity.player.ServerPlayerEntity;
import net.minecraft.inventory.container.Container;
import net.minecraft.inventory.container.Slot;
import net.minecraft.item.ItemStack;
import net.minecraft.network.PacketBuffer;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.Hand;
import net.minecraft.util.IWorldPosCallable;
import net.minecraftforge.items.SlotItemHandler;

import javax.annotation.Nullable;
import java.util.Objects;

public class AtmContainer extends HeldItemContainer {

    private static final int SLOTS_LEFT = 42;
    private static final int INPUT_TOP = 40;
    private static final int OUTPUT_TOP = 90;
    private static final int INVENTORY_TOP = 140;

    private final AtmTileEntity tileEntity;
    private final IWorldPosCallable canInteractWithCallable;
    /**
     * Only exists on the server.
     */
    @Nullable
    private final AtmSession session;

    public AtmContainer(final int windowId, final PlayerInventory playerInventory, final PacketBuffer data) {
        this(windowId, playerInventory, getTileEntity(playerInventory, data), data.readEnumValue(Hand.class));
    }

    public AtmContainer(final int windowId, final PlayerInventory playerInventory, final AtmTileEntity tileEntity, final Hand hand) {
        super(ModContainerTypes.ATM.get(), windowId, playerInventory, hand);
        this.tileEntity = tileEntity;
        this.canInteractWithCallable = IWorldPosCallable.of(Objects.requireNonNull(tileEntity.getWorld()), tileEntity.getPos());

        if (playerInventory.player instanceof ServerPlayerEntity) {
            tileEntity.lockAtm();
            this.session = new AtmSession((ServerPlayerEntity) playerInventory.player, this.heldStack, tileEntity);
        } else {
            this.session = null;
        }

        addAtmSlots(0, AtmTileEntity.INPUT_SLOTS, INPUT_TOP);
        addAtmSlots(AtmTileEntity.INPUT_SLOTS, AtmTileEntity.OUTPUT_SLOTS, OUTPUT_TOP);
        addPlayerSlots(playerInventory, SLOTS_LEFT, INVENTORY_TOP);
    }

    private void addAtmSlots(int firstIndex, int count, int top) {
        for (int i = 0; i < count; i++) {
            this.addSlot(new SlotItemHandler(tileEntity.inventory, firstIndex + i,
                SLOTS_LEFT + i % COLUMNS * SLOT_SIZE, top + i / COLUMNS * SLOT_SIZE));
        }
    }

    @Nullable
    public AtmSession getSession() {
        return session;
    }

    private static AtmTileEntity getTileEntity(final PlayerInventory playerInventory, final PacketBuffer data) {
        Objects.requireNonNull(playerInventory, "PlayerInventory is null");
        Objects.requireNonNull(data, "Data is null");
        final TileEntity tileAtPos = playerInventory.player.world.getTileEntity(data.readBlockPos());
        if (tileAtPos instanceof AtmTileEntity) {
            return (AtmTileEntity) tileAtPos;
        }
        throw new IllegalStateException("Tile entity is not correct - " + tileAtPos);
    }

    /**
     * Generic & dynamic version of {@link Container#transferStackInSlot(PlayerEntity, int)}.
     * Handle when the stack in slot {@code index} is shift-clicked.
     * Normally this moves the stack between the player inventory and the other inventory(s).
     *
     * @param player the player passed in
     * @param index  the index passed in
     * @return the {@link ItemStack}
     */
    @Override
    public ItemStack transferStackInSlot(final PlayerEntity player, final int index) {
        ItemStack returnStack = ItemStack.EMPTY;
        final Slot slot = this.inventorySlots.get(index);
        if (slot != null && slot.getHasStack()) {
            final ItemStack slotStack = slot.getStack();
            returnStack = slotStack.copy();

            final int containerSlots = this.inventorySlots.size() - player.inventory.mainInventory.size();
            if (index < containerSlots) {
                if (!mergeItemStack(slotStack, containerSlots, this.inventorySlots.size(), true)) {
                    return ItemStack.EMPTY;
                }
            } else if (!mergeItemStack(slotStack, 0, containerSlots, false)) {
                return ItemStack.EMPTY;
            }
            if (slotStack.getCount() == 0) {
                slot.putStack(ItemStack.EMPTY);
            } else {
                slot.onSlotChanged();
            }
            if (slotStack.getCount() == returnStack.getCount()) {
                return ItemStack.EMPTY;
            }
            slot.onTake(player, slotStack);
        }
        return returnStack;
    }

    @Override
    public boolean canInteractWith(PlayerEntity playerIn) {
        return super.canInteractWith(playerIn) && isWithinUsableDistance(canInteractWithCallable, playerIn, ModBlocks.ATM_BLOCK.get());
    }

    @Override
    public void onContainerClosed(PlayerEntity playerIn) {
        if (this.session != null)
            this.tileEntity.freeAtm();
        super.onContainerClosed(playerIn);
    }
}
