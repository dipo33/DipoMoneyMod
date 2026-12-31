package com.dipo33.moneymod.tileentity;

import com.dipo33.moneymod.init.ModBlocks;
import com.dipo33.moneymod.init.ModTileEntityTypes;
import com.dipo33.moneymod.util.MoneyUtils;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.CompoundNBT;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.Direction;
import net.minecraft.util.INameable;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TranslationTextComponent;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.util.Constants;
import net.minecraftforge.common.util.LazyOptional;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.ItemHandlerHelper;
import net.minecraftforge.items.ItemStackHandler;
import net.minecraftforge.items.wrapper.RangedWrapper;

import javax.annotation.Nullable;

public class AtmTileEntity extends TileEntity implements INameable {

    public static final int INPUT_SLOTS = 18;
    public static final int OUTPUT_SLOTS = 18;
    public static final int INV_SIZE = INPUT_SLOTS + OUTPUT_SLOTS;

    private static final String INVENTORY_KEY = "Inventory";
    private static final String CUSTOM_NAME_KEY = "CustomName";

    private boolean isAvailable = true;
    @Nullable
    private ITextComponent customName;

    public final ItemStackHandler inventory = new ItemStackHandler(INV_SIZE) {
        @Override
        public boolean isItemValid(final int slot, final ItemStack stack) {
            if (slot >= 0 && slot < INPUT_SLOTS)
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
    private final LazyOptional<IItemHandler> inputCapability = LazyOptional.of(() -> new RangedWrapper(inventory, 0, INPUT_SLOTS) {
        @Override
        public ItemStack extractItem(int slot, int amount, boolean simulate) {
            return ItemStack.EMPTY;
        }
    });
    private final LazyOptional<IItemHandler> outputCapability = LazyOptional.of(() -> new RangedWrapper(inventory, INPUT_SLOTS, INV_SIZE) {
        @Override
        public ItemStack insertItem(int slot, ItemStack stack, boolean simulate) {
            return stack;
        }
    });

    public AtmTileEntity() {
        super(ModTileEntityTypes.ATM.get());
    }

    @Override
    public void read(CompoundNBT compound) {
        super.read(compound);
        inventory.deserializeNBT(compound.getCompound(INVENTORY_KEY));
        if (compound.contains(CUSTOM_NAME_KEY, Constants.NBT.TAG_STRING))
            customName = ITextComponent.Serializer.fromJson(compound.getString(CUSTOM_NAME_KEY));
    }

    @Override
    public CompoundNBT write(CompoundNBT compound) {
        compound.put(INVENTORY_KEY, inventory.serializeNBT());
        if (customName != null)
            compound.putString(CUSTOM_NAME_KEY, ITextComponent.Serializer.toJson(customName));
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
    public ITextComponent getName() {
        return customName != null ? customName : new TranslationTextComponent(ModBlocks.ATM_BLOCK.get().getTranslationKey());
    }

    @Nullable
    @Override
    public ITextComponent getCustomName() {
        return customName;
    }

    public void setCustomName(ITextComponent customName) {
        this.customName = customName;
        markDirty();
    }

    public int getDepositValue() {
        int value = 0;
        for (int i = 0; i < INPUT_SLOTS; i++) {
            value += MoneyUtils.getValueInCents(inventory.getStackInSlot(i));
        }
        return value;
    }

    public int deposit() {
        int value = 0;
        for (int i = 0; i < INPUT_SLOTS; i++) {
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
            for (int i = INPUT_SLOTS; i < INV_SIZE && !stack.isEmpty(); i++) {
                stack = insertItemForce(i, stack, false);
            }
            leftover += MoneyUtils.getValueInCents(stack);
        }
        return leftover;
    }

    public ItemStack insertItemForce(int slot, ItemStack stack, boolean simulate) {
        if (stack.isEmpty())
            return ItemStack.EMPTY;

        if (slot < 0 || slot >= INV_SIZE)
            throw new RuntimeException("Slot " + slot + " not in valid range - [0," + INV_SIZE + ")");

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
