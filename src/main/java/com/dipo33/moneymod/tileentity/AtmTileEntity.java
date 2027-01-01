package com.dipo33.moneymod.tileentity;

import com.dipo33.moneymod.util.MoneyUtils;
import com.dipo33.moneymod.util.VanillaConstants;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.world.IWorldNameable;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.ItemHandlerHelper;
import net.minecraftforge.items.ItemStackHandler;
import net.minecraftforge.items.wrapper.RangedWrapper;

import javax.annotation.Nullable;
import net.minecraftforge.common.util.Constants;

public class AtmTileEntity extends TileEntity implements IWorldNameable {

    public static final int INPUT_SLOTS = 18;
    public static final int OUTPUT_SLOTS = 18;
    public static final int INV_SIZE = INPUT_SLOTS + OUTPUT_SLOTS;

    private static final String INVENTORY_KEY = "Inventory";
    private static final String CUSTOM_NAME_KEY = "CustomName";

    private boolean isAvailable = true;
    @Nullable
    private String customName;
    @Nullable
    private Integer repairCost;

    public final ItemStackHandler inventory = new ItemStackHandler(INV_SIZE) {
        @Override
        public boolean isItemValid(int slot, ItemStack stack) {
            return MoneyUtils.hasMonetaryValue(stack);
        }

        @Override
        public ItemStack insertItem(int slot, ItemStack stack, boolean simulate) {
            // ItemStackHandler doesn't check isItemValid on its own
            return isItemValid(slot, stack) ? super.insertItem(slot, stack, simulate) : stack;
        }

        @Override
        protected void onContentsChanged(int slot) {
            markDirty();
        }
    };
    private final IItemHandler inputInventory = new RangedWrapper(inventory, 0, INPUT_SLOTS) {
        @Override
        public ItemStack extractItem(int slot, int amount, boolean simulate) {
            return ItemStack.EMPTY;
        }
    };
    private final IItemHandler outputInventory = new RangedWrapper(inventory, INPUT_SLOTS, INV_SIZE) {
        @Override
        public ItemStack insertItem(int slot, ItemStack stack, boolean simulate) {
            return stack;
        }
    };

    @Override
    public NBTTagCompound getUpdateTag() {
        NBTTagCompound nbt = super.getUpdateTag();
        if (customName != null) {
            nbt.setString(CUSTOM_NAME_KEY, this.customName);
        }
        return nbt;
    }

    @Override
    public void handleUpdateTag(NBTTagCompound tag) {
        if (tag.hasKey(CUSTOM_NAME_KEY))
            this.customName = tag.getString(CUSTOM_NAME_KEY);
        super.handleUpdateTag(tag);
    }

    @Override
    public void readFromNBT(NBTTagCompound compound) {
        super.readFromNBT(compound);
        this.inventory.deserializeNBT(compound.getCompoundTag(INVENTORY_KEY));
        if (compound.hasKey(CUSTOM_NAME_KEY)) {
            this.customName = compound.getString(CUSTOM_NAME_KEY);
        }
        if (compound.hasKey(VanillaConstants.REPAIR_COST_KEY, Constants.NBT.TAG_INT)) {
            this.repairCost = compound.getInteger(VanillaConstants.REPAIR_COST_KEY);
        }
    }

    @Override
    public NBTTagCompound writeToNBT(NBTTagCompound compound) {
        compound.setTag(INVENTORY_KEY, this.inventory.serializeNBT());
        if (this.customName != null) {
            compound.setString(CUSTOM_NAME_KEY, this.customName);
        }
        if (this.repairCost != null) {
            compound.setInteger(VanillaConstants.REPAIR_COST_KEY, this.repairCost);
        }
        return super.writeToNBT(compound);
    }

    @Override
    public boolean hasCapability(Capability<?> capability, @Nullable EnumFacing facing) {
        return capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY;
    }

    @Override
    @Nullable
    public <T> T getCapability(Capability<T> capability, @Nullable EnumFacing facing) {
        if (capability != CapabilityItemHandler.ITEM_HANDLER_CAPABILITY)
            return null;

        IItemHandler handler = inventory;
        if (facing != null)
            handler = facing == EnumFacing.DOWN ? outputInventory : inputInventory;
        return CapabilityItemHandler.ITEM_HANDLER_CAPABILITY.cast(handler);
    }

    @Override
    public String getName() {
        return customName != null ? customName : getBlockType().getTranslationKey() + ".name";
    }

    @Override
    public boolean hasCustomName() {
        return customName != null;
    }

    @Override
    public ITextComponent getDisplayName() {
        return hasCustomName() ? new TextComponentString(getName()) : new TextComponentTranslation(getName());
    }

    public void setCustomName(String customName) {
        this.customName = customName;
        markDirty();
    }

    @Nullable
    public Integer getRepairCost() {
        return repairCost;
    }

    public void setRepairCost(int repairCost) {
        this.repairCost = repairCost;
        markDirty();
    }

    public int getDepositValue() {
        int value = 0;
        for (int i = 0; i < INPUT_SLOTS; i++) {
            value += MoneyUtils.getValueInCents(inventory.getStackInSlot(i));
        }
        return value;
    }

    /**
     * Empties the money out of the input slots.
     *
     * @return its value in cents
     */
    public int deposit() {
        final int value = getDepositValue();
        for (int i = 0; i < INPUT_SLOTS; i++) {
            if (MoneyUtils.hasMonetaryValue(inventory.getStackInSlot(i)))
                inventory.setStackInSlot(i, ItemStack.EMPTY);
        }
        return value;
    }

    /**
     * Puts money of the given value in the output slots.
     *
     * @return the value in cents that didn't fit
     */
    public int withdraw(int value) {
        final IItemHandler output = new RangedWrapper(inventory, INPUT_SLOTS, INV_SIZE);
        int leftover = 0;
        for (ItemStack stack : MoneyUtils.getStacksForValue(value)) {
            leftover += MoneyUtils.getValueInCents(ItemHandlerHelper.insertItemStacked(output, stack, false));
        }
        return leftover;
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
