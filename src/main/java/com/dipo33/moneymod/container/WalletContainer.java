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

    private static final int OFFHAND_SLOT = 40;

    /**
     * Player inventory index of the opened wallet.
     */
    private final int openedWalletIndex;
    private final ItemStack wallet;

    public WalletContainer(InventoryPlayer playerInventory, EnumHand hand) {
        openedWalletIndex = hand == EnumHand.MAIN_HAND ? playerInventory.currentItem : OFFHAND_SLOT;
        wallet = playerInventory.player.getHeldItem(hand);
        IItemHandler walletInventory = Objects.requireNonNull(
            wallet.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, null));

        for (int row = 0; row < 3; ++row) {
            for (int col = 0; col < 9; ++col) {
                this.addSlotToContainer(new WalletSlot(walletInventory, col + row * 9, 8 + col * 18, 17 + row * 18));
            }
        }

        for (int row = 0; row < 3; ++row) {
            for (int col = 0; col < 9; ++col) {
                this.addSlotToContainer(new Slot(playerInventory, col + row * 9 + 9, 8 + col * 18, 84 + row * 18));
            }
        }

        for (int col = 0; col < 9; ++col) {
            int x = 8 + col * 18;
            int y = 142;
            this.addSlotToContainer(col == openedWalletIndex ? new LockedSlot(playerInventory, col, x, y) : new Slot(playerInventory, col, x, y));
        }
    }

    @Override
    public boolean canInteractWith(EntityPlayer player) {
        return player.inventory.getStackInSlot(openedWalletIndex) == wallet;
    }

    @Override
    public ItemStack transferStackInSlot(EntityPlayer player, int index) {
        ItemStack returnStack = ItemStack.EMPTY;
        Slot slot = this.inventorySlots.get(index);

        if (slot != null && slot.getHasStack() && !slot.getStack().isEmpty()) {
            ItemStack slotStack = slot.getStack();
            returnStack = slotStack.copy();

            if (index < WalletProvider.INV_SIZE) {
                if (!this.mergeItemStack(slotStack, WalletProvider.INV_SIZE, this.inventorySlots.size(), true)) {
                    return ItemStack.EMPTY;
                }

                slot.onSlotChange(slotStack, returnStack);
            } else {
                WalletSlot moneySlot = (WalletSlot) this.inventorySlots.get(0);
                if (moneySlot.isItemValid(slotStack)) {
                    if (!this.mergeItemStack(slotStack, 0, WalletProvider.INV_SIZE, false)) {
                        return ItemStack.EMPTY;
                    }
                }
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
    public ItemStack slotClick(int slotId, int dragType, ClickType clickType, EntityPlayer player) {
        // A swap only asks the hovered slot, not the one it swaps with
        if (clickType == ClickType.SWAP && dragType == openedWalletIndex) {
            return ItemStack.EMPTY;
        }

        return super.slotClick(slotId, dragType, clickType, player);
    }
}
