package com.dipo33.moneymod.capability.provider;

import com.dipo33.moneymod.capability.ICreditCardInfo;
import net.minecraft.nbt.INBT;
import net.minecraft.util.Direction;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.CapabilityInject;
import net.minecraftforge.common.capabilities.ICapabilitySerializable;
import net.minecraftforge.common.util.LazyOptional;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;

public class CreditCardProvider implements ICapabilitySerializable<INBT> {

    @CapabilityInject(ICreditCardInfo.class)
    public static final Capability<ICreditCardInfo> CREDIT_CARD_CAPABILITY = injected();

    private final ICreditCardInfo instance = CREDIT_CARD_CAPABILITY.getDefaultInstance();
    private final LazyOptional<ICreditCardInfo> lazyOptional = LazyOptional.of(() -> instance);

    @Nonnull
    @Override
    public <T> LazyOptional<T> getCapability(@Nonnull Capability<T> cap, @Nullable Direction side) {
        return cap == CREDIT_CARD_CAPABILITY ? lazyOptional.cast() : LazyOptional.empty();
    }

    @Override
    public INBT serializeNBT() {
        return CREDIT_CARD_CAPABILITY.writeNBT(this.instance, null);
    }

    @Override
    public void deserializeNBT(INBT nbt) {
        CREDIT_CARD_CAPABILITY.readNBT(this.instance, null, nbt);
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
