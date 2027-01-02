package com.dipo33.moneymod.container.slot;

import com.dipo33.moneymod.tileentity.AtmTileEntity;
import net.minecraft.item.ItemStack;

/**
 * Only the ATM itself puts items in, the player can just take them.
 */
public class AtmOutputSlot extends AtmSlot {

    public AtmOutputSlot(AtmTileEntity tileEntity, int index, int x, int y) {
        super(tileEntity, index, x, y);
    }

    @Override
    public boolean isItemValid(ItemStack stack) {
        return false;
    }
}
