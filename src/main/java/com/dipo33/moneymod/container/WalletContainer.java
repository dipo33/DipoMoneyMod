package com.dipo33.moneymod.container;

import com.dipo33.moneymod.capability.provider.WalletProvider;
import com.dipo33.moneymod.container.slot.LockedSlot;
import com.dipo33.moneymod.init.ModContainerTypes;
import com.dipo33.moneymod.item.WalletItem;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.container.ClickType;
import net.minecraft.inventory.container.Container;
import net.minecraft.inventory.container.Slot;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Hand;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.SlotItemHandler;

public class WalletContainer extends Container {

    public static final int ROWS = WalletProvider.INV_SIZE / 9;
    public static final int AUTO_PICKUP_BUTTON = 0;

    private static final int OFFHAND_SLOT = 40;

    /**
     * Player inventory index of the opened wallet.
     */
    private final int openedWalletIndex;
    private final ItemStack wallet;

    public WalletContainer(int windowId, PlayerInventory playerInventory, Hand hand) {
        super(ModContainerTypes.WALLET.get(), windowId);
        this.openedWalletIndex = hand == Hand.MAIN_HAND ? playerInventory.currentItem : OFFHAND_SLOT;
        this.wallet = playerInventory.player.getHeldItem(hand);

        IItemHandler walletInventory = this.wallet.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY).orElseThrow(
            () -> new IllegalStateException("Wallet without an inventory")
        );
        for (int row = 0; row < ROWS; ++row) {
            for (int col = 0; col < 9; ++col) {
                this.addSlot(new SlotItemHandler(walletInventory, col + row * 9, 8 + col * 18, 18 + row * 18));
            }
        }

        for (int row = 0; row < 3; ++row) {
            for (int col = 0; col < 9; ++col) {
                this.addSlot(new Slot(playerInventory, col + row * 9 + 9, 8 + col * 18, 31 + ROWS * 18 + row * 18));
            }
        }

        for (int col = 0; col < 9; ++col) {
            int x = 8 + col * 18;
            int y = 89 + ROWS * 18;
            this.addSlot(col == this.openedWalletIndex ? new LockedSlot(playerInventory, col, x, y) : new Slot(playerInventory, col, x, y));
        }
    }

    @Override
    public boolean canInteractWith(PlayerEntity player) {
        return player.inventory.getStackInSlot(this.openedWalletIndex) == this.wallet;
    }

    public boolean isAutoPickupEnabled(PlayerInventory playerInventory) {
        return WalletItem.isAutoPickupEnabled(playerInventory.getStackInSlot(this.openedWalletIndex));
    }

    /**
     * Handles the screen's buttons. Runs on both sides.
     */
    @Override
    public boolean enchantItem(PlayerEntity player, int id) {
        if (id != AUTO_PICKUP_BUTTON)
            return false;
        WalletItem.toggleAutoPickup(player.inventory.getStackInSlot(this.openedWalletIndex));
        return true;
    }

    @Override
    public ItemStack transferStackInSlot(PlayerEntity player, int index) {
        ItemStack returnStack = ItemStack.EMPTY;
        Slot slot = this.inventorySlots.get(index);

        if (slot != null && slot.getHasStack()) {
            ItemStack slotStack = slot.getStack();
            returnStack = slotStack.copy();

            if (index < WalletProvider.INV_SIZE) {
                if (!this.mergeItemStack(slotStack, WalletProvider.INV_SIZE, this.inventorySlots.size(), true)) {
                    return ItemStack.EMPTY;
                }
            } else if (!WalletItem.canHold(slotStack) || !this.mergeItemStack(slotStack, 0, WalletProvider.INV_SIZE, false)) {
                return ItemStack.EMPTY;
            }

            if (slotStack.isEmpty()) {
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
    public ItemStack slotClick(int slotId, int dragType, ClickType clickType, PlayerEntity player) {
        // A swap only asks the hovered slot, not the one it swaps with
        if (clickType == ClickType.SWAP && dragType == this.openedWalletIndex)
            return ItemStack.EMPTY;

        return super.slotClick(slotId, dragType, clickType, player);
    }
}
