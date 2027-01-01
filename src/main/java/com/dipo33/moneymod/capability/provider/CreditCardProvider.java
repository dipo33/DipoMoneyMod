package com.dipo33.moneymod.capability.provider;

import com.dipo33.moneymod.capability.ICreditCardInfo;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTBase;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.CapabilityInject;
import net.minecraftforge.common.capabilities.ICapabilitySerializable;

import javax.annotation.Nullable;
import java.util.Objects;

import static com.dipo33.moneymod.util.ForgeInjection.injected;

public class CreditCardProvider implements ICapabilitySerializable<NBTBase> {

    @CapabilityInject(ICreditCardInfo.class)
    public static final Capability<ICreditCardInfo> CREDIT_CARD_CAPABILITY = injected();

    private final ICreditCardInfo instance = Objects.requireNonNull(CREDIT_CARD_CAPABILITY.getDefaultInstance());

    public static ICreditCardInfo get(ItemStack stack) {
        final ICreditCardInfo card = stack.getCapability(CREDIT_CARD_CAPABILITY, null);
        if (card == null)
            throw new IllegalStateException("Credit card without card data: " + stack);
        return card;
    }

    @Override
    public boolean hasCapability(Capability<?> capability, @Nullable EnumFacing facing) {
        return capability == CREDIT_CARD_CAPABILITY;
    }

    @Override
    @Nullable
    public <T> T getCapability(Capability<T> capability, @Nullable EnumFacing facing) {
        return capability == CREDIT_CARD_CAPABILITY ? CREDIT_CARD_CAPABILITY.cast(instance) : null;
    }

    @Override
    public NBTBase serializeNBT() {
        return Objects.requireNonNull(CREDIT_CARD_CAPABILITY.writeNBT(instance, null));
    }

    @Override
    public void deserializeNBT(NBTBase nbt) {
        CREDIT_CARD_CAPABILITY.readNBT(instance, null, nbt);
    }
}
