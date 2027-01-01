package com.dipo33.moneymod.capability.provider;

import com.dipo33.moneymod.item.WalletItem;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.INBTBase;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.ICapabilitySerializable;
import net.minecraftforge.common.util.LazyOptional;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.ItemStackHandler;

import javax.annotation.Nullable;
import java.util.Objects;

public class WalletProvider implements ICapabilitySerializable<INBTBase> {

    public static final int INV_SIZE = 27;

    private final ItemStackHandler inventory = new ItemStackHandler(INV_SIZE) {
        @Override
        public boolean isItemValid(int slot, ItemStack stack) {
            return WalletItem.canHold(stack);
        }

        @Override
        public ItemStack insertItem(int slot, ItemStack stack, boolean simulate) {
            // ItemStackHandler doesn't check isItemValid on its own
            return isItemValid(slot, stack) ? super.insertItem(slot, stack, simulate) : stack;
        }
    };

    private final LazyOptional<IItemHandler> lazyOptional = LazyOptional.of(() -> inventory);

    @Override
    public <T> LazyOptional<T> getCapability(Capability<T> capability, @Nullable EnumFacing side) {
        return capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY ? lazyOptional.cast() : LazyOptional.empty();
    }

    @Override
    public INBTBase serializeNBT() {
        return Objects.requireNonNull(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY.writeNBT(inventory, null));
    }

    @Override
    public void deserializeNBT(INBTBase nbt) {
        CapabilityItemHandler.ITEM_HANDLER_CAPABILITY.readNBT(inventory, null, nbt);
    }
}
