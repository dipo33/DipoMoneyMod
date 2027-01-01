package com.dipo33.moneymod.tileentity;

import com.dipo33.moneymod.util.ItemUtils;
import com.dipo33.moneymod.util.MoneyUtils;
import com.dipo33.moneymod.util.VanillaConstants;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.ISidedInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.S35PacketUpdateTileEntity;
import net.minecraft.tileentity.TileEntity;
import net.minecraftforge.common.util.Constants;

import java.util.stream.IntStream;
import javax.annotation.Nullable;

public class AtmTileEntity extends TileEntity implements ISidedInventory {

    public static final int INPUT_SLOTS = 18;
    public static final int OUTPUT_SLOTS = 18;
    public static final int INV_SIZE = INPUT_SLOTS + OUTPUT_SLOTS;

    private static final String INVENTORY_KEY = "ATMItems";
    private static final String SLOT_KEY = "Slot";
    private static final String CUSTOM_NAME_KEY = "CustomName";
    private static final int BOTTOM_SIDE = 0;
    private static final int STACK_LIMIT = 64;
    private static final double MAX_DISTANCE_SQUARED = 64.0;
    private static final int[] ACCESSIBLE_INPUT_SLOTS = IntStream.range(0, INPUT_SLOTS).toArray();
    private static final int[] ACCESSIBLE_OUTPUT_SLOTS = IntStream.range(INPUT_SLOTS, INV_SIZE).toArray();

    private boolean isAvailable = true;
    private String customName;
    @Nullable
    private Integer repairCost;
    private ItemStack[] inventory = new ItemStack[INV_SIZE];

    @Override
    public void readFromNBT(NBTTagCompound nbt) {
        super.readFromNBT(nbt);

        final NBTTagList items = nbt.getTagList(INVENTORY_KEY, Constants.NBT.TAG_COMPOUND);
        this.inventory = new ItemStack[INV_SIZE];
        for (int i = 0; i < items.tagCount(); ++i) {
            final NBTTagCompound item = items.getCompoundTagAt(i);
            final int slot = item.getByte(SLOT_KEY) & 255;
            if (slot < INV_SIZE)
                this.inventory[slot] = ItemStack.loadItemStackFromNBT(item);
        }

        if (nbt.hasKey(CUSTOM_NAME_KEY, Constants.NBT.TAG_STRING))
            this.customName = nbt.getString(CUSTOM_NAME_KEY);
        if (nbt.hasKey(VanillaConstants.REPAIR_COST_KEY, Constants.NBT.TAG_INT))
            this.repairCost = nbt.getInteger(VanillaConstants.REPAIR_COST_KEY);
    }

    @Override
    public void writeToNBT(NBTTagCompound nbt) {
        super.writeToNBT(nbt);

        final NBTTagList items = new NBTTagList();
        for (int slot = 0; slot < INV_SIZE; ++slot) {
            if (this.inventory[slot] != null) {
                final NBTTagCompound item = new NBTTagCompound();
                item.setByte(SLOT_KEY, (byte) slot);
                this.inventory[slot].writeToNBT(item);
                items.appendTag(item);
            }
        }
        nbt.setTag(INVENTORY_KEY, items);

        if (this.customName != null)
            nbt.setString(CUSTOM_NAME_KEY, this.customName);
        if (this.repairCost != null)
            nbt.setInteger(VanillaConstants.REPAIR_COST_KEY, this.repairCost);
    }

    /**
     * Sends the custom name to the client.
     */
    @Override
    public Packet getDescriptionPacket() {
        final NBTTagCompound nbt = new NBTTagCompound();
        if (this.customName != null)
            nbt.setString(CUSTOM_NAME_KEY, this.customName);
        return new S35PacketUpdateTileEntity(this.xCoord, this.yCoord, this.zCoord, 0, nbt);
    }

    @Override
    public void onDataPacket(NetworkManager networkManager, S35PacketUpdateTileEntity packet) {
        final NBTTagCompound nbt = packet.func_148857_g();
        if (nbt.hasKey(CUSTOM_NAME_KEY, Constants.NBT.TAG_STRING))
            this.customName = nbt.getString(CUSTOM_NAME_KEY);
    }

    @Override
    public int getSizeInventory() {
        return inventory.length;
    }

    @Override
    public ItemStack getStackInSlot(int slot) {
        return inventory[slot];
    }

    @Override
    public ItemStack decrStackSize(int slot, int count) {
        ItemStack stack = getStackInSlot(slot);
        if (stack != null) {
            if (stack.stackSize > count) {
                stack = stack.splitStack(count);
                markDirty();
            } else {
                setInventorySlotContents(slot, null);
            }
        }

        return stack;
    }

    @Override
    public ItemStack getStackInSlotOnClosing(int slot) {
        ItemStack stack = getStackInSlot(slot);
        setInventorySlotContents(slot, null);

        return stack;
    }

    @Override
    public void setInventorySlotContents(int slot, ItemStack stack) {
        inventory[slot] = stack;

        if (stack != null && stack.stackSize > getInventoryStackLimit()) {
            stack.stackSize = getInventoryStackLimit();
        }
        markDirty();
    }

    @Override
    public String getInventoryName() {
        return hasCustomInventoryName() ? customName : getBlockType().getUnlocalizedName() + ".name";
    }

    @Override
    public boolean hasCustomInventoryName() {
        return customName != null;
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

    @Override
    public int getInventoryStackLimit() {
        return STACK_LIMIT;
    }

    @Override
    public boolean isUseableByPlayer(EntityPlayer player) {
        return worldObj.getTileEntity(xCoord, yCoord, zCoord) == this
            && player.getDistanceSq(xCoord + 0.5, yCoord + 0.5, zCoord + 0.5) <= MAX_DISTANCE_SQUARED;
    }

    @Override
    public void openInventory() {
    }

    @Override
    public void closeInventory() {
    }

    @Override
    public boolean isItemValidForSlot(int slot, ItemStack stack) {
        return MoneyUtils.hasMonetaryValue(stack);
    }

    @Override
    public int[] getAccessibleSlotsFromSide(int side) {
        if (side == BOTTOM_SIDE)
            return ACCESSIBLE_OUTPUT_SLOTS;
        return ACCESSIBLE_INPUT_SLOTS;
    }

    @Override
    public boolean canInsertItem(int slot, ItemStack stack, int side) {
        return slot < INPUT_SLOTS && side != BOTTOM_SIDE && isItemValidForSlot(slot, stack);
    }

    @Override
    public boolean canExtractItem(int slot, ItemStack stack, int side) {
        return slot >= INPUT_SLOTS && side == BOTTOM_SIDE;
    }

    public int getDepositValue() {
        int value = 0;
        for (int i = 0; i < INPUT_SLOTS; i++) {
            value += MoneyUtils.getValueInCents(getStackInSlot(i));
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
            if (MoneyUtils.hasMonetaryValue(getStackInSlot(i)))
                setInventorySlotContents(i, null);
        }
        return value;
    }

    /**
     * Puts money of the given value in the output slots.
     *
     * @return the value in cents that didn't fit
     */
    public int withdraw(int value) {
        int leftover = 0;
        for (ItemStack stack : MoneyUtils.getStacksForValue(value)) {
            ItemUtils.insertItemStacked(this, stack, INPUT_SLOTS, INV_SIZE);
            leftover += MoneyUtils.getValueInCents(stack);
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
