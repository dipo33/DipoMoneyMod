package com.dipo33.moneymod.container.slot;

import com.dipo33.moneymod.tileentity.AtmTileEntity;
import net.minecraftforge.items.SlotItemHandler;

/**
 * Marks the ATM for saving when a stack changes in place, which {@link SlotItemHandler} does not do.
 */
public class AtmSlot extends SlotItemHandler {

    private final AtmTileEntity tileEntity;

    public AtmSlot(AtmTileEntity tileEntity, int index, int x, int y) {
        super(tileEntity.inventory, index, x, y);
        this.tileEntity = tileEntity;
    }

    @Override
    public void onSlotChanged() {
        super.onSlotChanged();
        tileEntity.markDirty();
    }
}
