package com.dipo33.moneymod.container;

import com.dipo33.moneymod.atm.AtmSession;
import com.dipo33.moneymod.container.slot.AtmOutputSlot;
import com.dipo33.moneymod.init.ModBlocks;
import com.dipo33.moneymod.init.ModContainerTypes;
import com.dipo33.moneymod.tileentity.AtmTileEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.container.Slot;
import net.minecraft.item.ItemStack;
import net.minecraft.network.PacketBuffer;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.Hand;
import net.minecraft.util.IWorldPosCallable;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.items.SlotItemHandler;

import javax.annotation.Nullable;
import java.util.Objects;

public class AtmContainer extends HeldItemContainer {

    private static final int SLOTS_LEFT = 42;
    private static final int INPUT_TOP = 40;
    private static final int OUTPUT_TOP = 90;
    private static final int INVENTORY_TOP = 140;

    private final AtmTileEntity tileEntity;
    private final IWorldPosCallable worldPos;
    /**
     * Only exists on the server.
     */
    @Nullable
    private final AtmSession session;

    /**
     * The client's copy, which only holds the slots.
     */
    public AtmContainer(int windowId, PlayerInventory playerInventory, PacketBuffer data) {
        this(windowId, playerInventory, readTileEntity(playerInventory, data), data.readEnumValue(Hand.class), null);
    }

    public AtmContainer(int windowId, PlayerInventory playerInventory, AtmTileEntity tileEntity, Hand hand,
                        @Nullable AtmSession session) {
        super(ModContainerTypes.ATM.get(), windowId, playerInventory, hand);
        this.tileEntity = tileEntity;
        this.worldPos = IWorldPosCallable.of(Objects.requireNonNull(tileEntity.getWorld()), tileEntity.getPos());
        this.session = session;
        if (session != null)
            tileEntity.lockAtm();

        addInputSlots();
        addOutputSlots();
        addPlayerSlots(playerInventory, SLOTS_LEFT, INVENTORY_TOP);
    }

    private void addInputSlots() {
        for (int i = 0; i < AtmTileEntity.INPUT_SLOTS; i++) {
            this.addSlot(new SlotItemHandler(tileEntity.inventory, i, getSlotX(i), INPUT_TOP + getSlotY(i)));
        }
    }

    private void addOutputSlots() {
        for (int i = 0; i < AtmTileEntity.OUTPUT_SLOTS; i++) {
            this.addSlot(new AtmOutputSlot(tileEntity.inventory, AtmTileEntity.INPUT_SLOTS + i, getSlotX(i), OUTPUT_TOP + getSlotY(i)));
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

    private static AtmTileEntity readTileEntity(PlayerInventory playerInventory, PacketBuffer data) {
        final BlockPos pos = data.readBlockPos();
        final TileEntity tileEntity = playerInventory.player.world.getTileEntity(pos);
        if (tileEntity instanceof AtmTileEntity)
            return (AtmTileEntity) tileEntity;
        throw new IllegalStateException("No ATM to open at " + pos);
    }

    @Override
    public ItemStack transferStackInSlot(PlayerEntity player, int index) {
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
    public boolean canInteractWith(PlayerEntity player) {
        return super.canInteractWith(player) && isWithinUsableDistance(worldPos, player, ModBlocks.ATM_BLOCK.get());
    }

    @Override
    public void onContainerClosed(PlayerEntity player) {
        if (this.session != null)
            this.tileEntity.freeAtm();
        super.onContainerClosed(player);
    }
}
