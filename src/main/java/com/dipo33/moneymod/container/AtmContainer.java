package com.dipo33.moneymod.container;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;
import com.dipo33.moneymod.container.slot.AtmInputSlot;
import com.dipo33.moneymod.container.slot.AtmOutputSlot;
import com.dipo33.moneymod.init.ModItems;
import com.dipo33.moneymod.network.ModPacketHandler;
import com.dipo33.moneymod.network.message.client.AtmOpenCloseMessage;
import com.dipo33.moneymod.tileentity.AtmTileEntity;

public class AtmContainer extends Container {

    private final IInventory inventoryATM;
    private final AtmTileEntity te;

    private static final int INV_START = AtmTileEntity.INV_SIZE, INV_END = INV_START + 26, HOTBAR_START = INV_END + 1, HOTBAR_END = HOTBAR_START + 8;

    public AtmContainer(InventoryPlayer playerInventory, AtmTileEntity inventoryATM) {
        this.inventoryATM = inventoryATM;
        this.te = inventoryATM;

        for (int i = 0; i < 2; ++i) {
            for (int j = 0; j < 2; ++j) {
                for (int k = 0; k < 9; ++k) {
                    if (i == 0)
                        this.addSlotToContainer(new AtmInputSlot(inventoryATM, k + j * 9 + i * 18, 42 + k * 18, j * 18 + i * 50 + 40));
                    else
                        this.addSlotToContainer(new AtmOutputSlot(inventoryATM, k + j * 9 + i * 18, 42 + k * 18, j * 18 + i * 50 + 40));
                }
            }
        }

        for (int j = 0; j < 3; ++j) {
            for (int k = 0; k < 9; ++k) {
                this.addSlotToContainer(new Slot(playerInventory, k + j * 9 + 9, 42 + k * 18, 140 + j * 18));
            }
        }

        for (int j = 0; j < 9; ++j) {
            this.addSlotToContainer(new Slot(playerInventory, j, 42 + j * 18, 198));
        }
    }

    @Override
    public boolean canInteractWith(EntityPlayer player) {
        return inventoryATM.isUseableByPlayer(player);
    }

    @Override
    public ItemStack transferStackInSlot(EntityPlayer player, int index) {
        ItemStack itemstack = null;
        Slot slot = (Slot) this.inventorySlots.get(index);

        if (slot != null && slot.getHasStack()) {
            ItemStack itemstack1 = slot.getStack();
            itemstack = itemstack1.copy();

            if (index < INV_START) {
                if (!this.mergeItemStack(itemstack1, INV_START, HOTBAR_END + 1, true)) {
                    return null;
                }

                slot.onSlotChange(itemstack1, itemstack);
            } else {
                AtmInputSlot slotOut = (AtmInputSlot) this.inventorySlots.get(0);
                if (slotOut.isItemValid(itemstack1)) {
                    if (!this.mergeItemStack(itemstack1, 0, 18, false)) {
                        return null;
                    }
                }
            }

            if (itemstack1.stackSize == 0) {
                slot.putStack((ItemStack) null);
            } else {
                slot.onSlotChanged();
            }

            if (itemstack1.stackSize == itemstack.stackSize) {
                return null;
            }

            slot.onPickupFromSlot(player, itemstack1);
        }

        return itemstack;
    }

    @Override
    public ItemStack slotClick(int slot, int button, int flag, EntityPlayer player) {
        if (slot >= 0 && getSlot(slot) != null && getSlot(slot).getStack() == player.getHeldItem() && getSlot(slot).getStack() != null
                && getSlot(slot).getStack().getItem() == ModItems.creditCard) {
            return null;
        }

        return super.slotClick(slot, button, flag, player);
    }

    @Override
    public void onContainerClosed(EntityPlayer player) {
        super.onContainerClosed(player);
        this.te.openable = true;
        this.te.attempts = 3;
        if (!player.worldObj.isRemote)
            ModPacketHandler.sendToDimension(new AtmOpenCloseMessage(true, this.te.xCoord, this.te.yCoord, this.te.zCoord),
                    player.worldObj.provider.dimensionId);
    }
}