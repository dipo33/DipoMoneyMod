package com.dipo33.moneymod.container;

import com.dipo33.moneymod.capability.provider.WalletProvider;
import com.dipo33.moneymod.container.slot.LockedSlot;
import com.dipo33.moneymod.container.slot.WalletSlot;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.ClickType;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumHand;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.items.IItemHandler;

import java.util.Objects;

public class WalletContainer extends Container {

    private static final int INV_START = WalletProvider.INV_SIZE, INV_END = INV_START + 26, HOTBAR_START = INV_END + 1, HOTBAR_END = HOTBAR_START + 8;

    private static final int OFFHAND_SLOT = 40;

    /**
     * Player inventory index of the opened wallet.
     */
    private final int walletSlot;

    public WalletContainer(InventoryPlayer playerInventory, EnumHand hand) {
        walletSlot = hand == EnumHand.MAIN_HAND ? playerInventory.currentItem : OFFHAND_SLOT;
        IItemHandler walletInventory = Objects.requireNonNull(
            playerInventory.player.getHeldItem(hand).getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, null));

        for (int j = 0; j < 3; ++j) {
            for (int k = 0; k < 9; ++k) {
                this.addSlotToContainer(new WalletSlot(walletInventory, k + j * 9, 8 + k * 18, 17 + j * 18));
            }
        }

        for (int j = 0; j < 3; ++j) {
            for (int k = 0; k < 9; ++k) {
                this.addSlotToContainer(new Slot(playerInventory, k + j * 9 + 9, 8 + k * 18, 84 + j * 18));
            }
        }

        for (int j = 0; j < 9; ++j) {
            int x = 8 + j * 18;
            int y = 142;
            this.addSlotToContainer(j == walletSlot ? new LockedSlot(playerInventory, j, x, y) : new Slot(playerInventory, j, x, y));
        }
    }

    @Override
    public boolean canInteractWith(EntityPlayer player) {
        return true;
    }

    @Override
    public ItemStack transferStackInSlot(EntityPlayer player, int index) {
        ItemStack itemstack = ItemStack.EMPTY;
        Slot slot = this.inventorySlots.get(index);

        if (slot != null && slot.getHasStack() && !slot.getStack().isEmpty()) {
            ItemStack itemstack1 = slot.getStack();
            itemstack = itemstack1.copy();

            if (index < INV_START) {
                if (!this.mergeItemStack(itemstack1, INV_START, HOTBAR_END + 1, true)) {
                    return ItemStack.EMPTY;
                }

                slot.onSlotChange(itemstack1, itemstack);
            } else {
                WalletSlot slotOut = (WalletSlot) this.inventorySlots.get(0);
                if (slotOut.isItemValid(itemstack1)) {
                    if (!this.mergeItemStack(itemstack1, 0, INV_START, false)) {
                        return ItemStack.EMPTY;
                    }
                }
            }

            if (itemstack1.getCount() == 0) {
                slot.putStack(ItemStack.EMPTY);
            } else {
                slot.onSlotChanged();
            }

            if (itemstack1.getCount() == itemstack.getCount()) {
                return ItemStack.EMPTY;
            }

            slot.onTake(player, itemstack1);
        }

        return itemstack;
    }

    @Override
    public ItemStack slotClick(int slot, int dragType, ClickType clickType, EntityPlayer player) {
        // A swap only asks the hovered slot, not the one it swaps with
        if (clickType == ClickType.SWAP && dragType == walletSlot) {
            return ItemStack.EMPTY;
        }

        return super.slotClick(slot, dragType, clickType, player);
    }
}
