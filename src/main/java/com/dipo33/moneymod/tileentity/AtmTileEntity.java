package com.dipo33.moneymod.tileentity;

import com.dipo33.moneymod.container.AtmContainer;
import com.dipo33.moneymod.init.ModBlocks;
import com.dipo33.moneymod.init.ModTileEntityTypes;
import com.dipo33.moneymod.util.MoneyUtils;
import net.minecraft.block.BlockState;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.container.Container;
import net.minecraft.inventory.container.INamedContainerProvider;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.CompoundNBT;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.Direction;
import net.minecraft.util.Hand;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TranslationTextComponent;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.util.LazyOptional;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.ItemHandlerHelper;
import net.minecraftforge.items.ItemStackHandler;
import net.minecraftforge.items.wrapper.RangedWrapper;

import javax.annotation.Nullable;

public class AtmTileEntity extends TileEntity implements INamedContainerProvider {

    public Hand hand;
    private boolean isAvailable = true;

    public final ItemStackHandler inventory = new ItemStackHandler(36) {
        @Override
        public boolean isItemValid(final int slot, final ItemStack stack) {
            if (slot >= 0 && slot < 18)
                return MoneyUtils.hasMonetaryValue(stack);
            else
                return false;
        }

        @Override
        protected void onContentsChanged(final int slot) {
            super.onContentsChanged(slot);
            markDirty();
        }
    };

    private final LazyOptional<IItemHandler> inventoryCapability = LazyOptional.of(() -> inventory);
    private final LazyOptional<IItemHandler> inputCapability = LazyOptional.of(() -> new RangedWrapper(inventory, 0, 18) {
        @Override
        public ItemStack extractItem(int slot, int amount, boolean simulate) {
            return ItemStack.EMPTY;
        }
    });
    private final LazyOptional<IItemHandler> outputCapability = LazyOptional.of(() -> new RangedWrapper(inventory, 18, 36) {
        @Override
        public ItemStack insertItem(int slot, ItemStack stack, boolean simulate) {
            return stack;
        }
    });

    public AtmTileEntity() {
        super(ModTileEntityTypes.ATM.get());
    }

    @Override
    public void read(BlockState state, CompoundNBT compound) {
        super.read(state, compound);
        inventory.deserializeNBT(compound.getCompound("Inventory"));
    }

    @Override
    public CompoundNBT write(CompoundNBT compound) {
        compound.put("Inventory", inventory.serializeNBT());
        return super.write(compound);
    }

    @Override
    public <T> LazyOptional<T> getCapability(Capability<T> cap, @Nullable Direction side) {
        if (cap != CapabilityItemHandler.ITEM_HANDLER_CAPABILITY)
            return super.getCapability(cap, side);
        if (side == null)
            return inventoryCapability.cast();
        return side == Direction.DOWN ? outputCapability.cast() : inputCapability.cast();
    }

    @Override
    public void remove() {
        super.remove();
        inventoryCapability.invalidate();
        inputCapability.invalidate();
        outputCapability.invalidate();
    }

    @Override
    public ITextComponent getDisplayName() {
        return new TranslationTextComponent(ModBlocks.ATM_BLOCK.get().getTranslationKey());
    }

    @Nullable
    @Override
    public Container createMenu(int windowId, PlayerInventory playerInventory, PlayerEntity playerEntity) {
        lockAtm();
        return new AtmContainer(windowId, playerInventory, this);
    }

    public int deposit() {
        int value = 0;
        for (int i = 0; i < 18; i++) {
            ItemStack stack = inventory.getStackInSlot(i);
            if (!MoneyUtils.hasMonetaryValue(stack))
                continue;

            value += MoneyUtils.getValueInCents(stack);
            inventory.setStackInSlot(i, ItemStack.EMPTY);
        }
        return value;
    }

    public int withdraw(int value) {
        int leftover = 0;
        for (ItemStack stack : MoneyUtils.getStacksForValue(value)) {
            for (int i = 18; i < 36 && !stack.isEmpty(); i++) {
                stack = insertItemForce(i, stack, false);
            }
            leftover += MoneyUtils.getValueInCents(stack);
        }
        return leftover;
    }

    public ItemStack insertItemForce(int slot, ItemStack stack, boolean simulate) {
        if (stack.isEmpty())
            return ItemStack.EMPTY;

        if (slot < 0 || slot >= 36)
            throw new RuntimeException("Slot " + slot + " not in valid range - [0,36)");

        ItemStack existing = inventory.getStackInSlot(slot);

        int limit = Math.min(inventory.getSlotLimit(slot), stack.getMaxStackSize());

        if (!existing.isEmpty()) {
            if (!ItemHandlerHelper.canItemStacksStack(stack, existing))
                return stack;

            limit -= existing.getCount();
        }

        if (limit <= 0)
            return stack;

        boolean reachedLimit = stack.getCount() > limit;

        if (!simulate) {
            if (existing.isEmpty()) {
                inventory.setStackInSlot(slot, reachedLimit ? ItemHandlerHelper.copyStackWithSize(stack, limit) : stack);
            } else {
                final ItemStack newStack = ItemHandlerHelper.copyStackWithSize(stack, (reachedLimit ? limit : stack.getCount() + existing.getCount()));
                inventory.setStackInSlot(slot, newStack);
            }
        }

        return reachedLimit ? ItemHandlerHelper.copyStackWithSize(stack, stack.getCount() - limit) : ItemStack.EMPTY;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void lockAtm() {
        isAvailable = false;
    }

    public void freeAtm() {
        isAvailable = true;
    }
}
