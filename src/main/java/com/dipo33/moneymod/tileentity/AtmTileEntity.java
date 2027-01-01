package com.dipo33.moneymod.tileentity;

import com.dipo33.moneymod.init.ModBlocks;
import com.dipo33.moneymod.init.ModTileEntityTypes;
import com.dipo33.moneymod.util.MoneyUtils;
import com.dipo33.moneymod.util.VanillaConstants;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.INameable;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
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
    @Nullable
    private Integer repairCost;

    public final ItemStackHandler inventory = new ItemStackHandler(INV_SIZE) {
        @Override
        public boolean isItemValid(final int slot, final ItemStack stack) {
            return MoneyUtils.hasMonetaryValue(stack);
        }

        @Override
        public ItemStack insertItem(final int slot, final ItemStack stack, final boolean simulate) {
            // ItemStackHandler doesn't check isItemValid on its own
            return isItemValid(slot, stack) ? super.insertItem(slot, stack, simulate) : stack;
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
        super(ModTileEntityTypes.ATM);
    }

    @Override
    public void read(NBTTagCompound compound) {
        super.read(compound);
        inventory.deserializeNBT(compound.getCompound(INVENTORY_KEY));
        if (compound.contains(CUSTOM_NAME_KEY, Constants.NBT.TAG_STRING))
            customName = ITextComponent.Serializer.fromJson(compound.getString(CUSTOM_NAME_KEY));
        if (compound.contains(VanillaConstants.REPAIR_COST_KEY, Constants.NBT.TAG_INT))
            repairCost = compound.getInt(VanillaConstants.REPAIR_COST_KEY);
    }

    @Override
    public NBTTagCompound write(NBTTagCompound compound) {
        compound.setTag(INVENTORY_KEY, inventory.serializeNBT());
        if (customName != null)
            compound.setString(CUSTOM_NAME_KEY, ITextComponent.Serializer.toJson(customName));
        if (repairCost != null)
            compound.setInt(VanillaConstants.REPAIR_COST_KEY, repairCost);
        return super.write(compound);
    }

    @Override
    public <T> LazyOptional<T> getCapability(Capability<T> capability, @Nullable EnumFacing side) {
        if (capability != CapabilityItemHandler.ITEM_HANDLER_CAPABILITY)
            return super.getCapability(capability, side);
        if (side == null)
            return inventoryCapability.cast();
        return side == EnumFacing.DOWN ? outputCapability.cast() : inputCapability.cast();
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
        return customName != null ? customName : new TextComponentTranslation(ModBlocks.ATM.getTranslationKey());
    }

    @Override
    public boolean hasCustomName() {
        return customName != null;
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

    public void setRepairCost(int repairCost) {
        this.repairCost = repairCost;
        markDirty();
    }

    @Nullable
    public Integer getRepairCost() {
        return repairCost;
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
