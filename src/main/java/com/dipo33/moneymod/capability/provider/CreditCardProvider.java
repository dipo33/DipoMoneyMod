package com.dipo33.moneymod.capability.provider;

import com.dipo33.moneymod.capability.ICreditCardInfo;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTBase;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.CapabilityInject;
import net.minecraftforge.common.capabilities.ICapabilitySerializable;

import javax.annotation.Nonnull;
import java.util.Objects;

public class CreditCardProvider implements ICapabilitySerializable<NBTBase> {

    @CapabilityInject(ICreditCardInfo.class)
    public static final Capability<ICreditCardInfo> CREDIT_CARD_CAPABILITY = injected();

    private final ICreditCardInfo instance = CREDIT_CARD_CAPABILITY.getDefaultInstance();

    public static ICreditCardInfo get(ItemStack stack) {
        return Objects.requireNonNull(stack.getCapability(CREDIT_CARD_CAPABILITY, null), "Null CreditCard capability");
    }

    @Override
    public boolean hasCapability(Capability<?> capability, @Nullable EnumFacing facing) {
        return capability == CREDIT_CARD_CAPABILITY;
    }

    @Override
    @Nullable
    public <T> T getCapability(Capability<T> capability, @Nullable EnumFacing facing) {
        return capability == CREDIT_CARD_CAPABILITY ? CREDIT_CARD_CAPABILITY.<T>cast(instance) : null;
    }

    @Override
    public NBTBase serializeNBT() {
        return CREDIT_CARD_CAPABILITY.writeNBT(instance, null);
    }

    @Override
    public void deserializeNBT(NBTBase nbt) {
        CREDIT_CARD_CAPABILITY.readNBT(instance, null, nbt);
    }

    /**
     * Placeholder: Forge sets the field through reflection.
     */
    @Nonnull
    @SuppressWarnings("ConstantConditions")
    private static <T> T injected() {
        return null;
    }
}
