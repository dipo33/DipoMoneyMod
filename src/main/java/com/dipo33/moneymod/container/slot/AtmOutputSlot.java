package com.dipo33.moneymod.container.slot;

import com.dipo33.moneymod.tileentity.AtmTileEntity;
import net.minecraft.item.ItemStack;
import net.minecraftforge.items.IItemHandler;

public class AtmOutputSlot extends AtmSlot {

    public AtmOutputSlot(AtmTileEntity tileEntity, IItemHandler inventory, int i, int x, int y) {
        super(tileEntity, inventory, i, x, y);
    }

    @Override
    public boolean isItemValid(ItemStack stack) {
        return false;
    }
}