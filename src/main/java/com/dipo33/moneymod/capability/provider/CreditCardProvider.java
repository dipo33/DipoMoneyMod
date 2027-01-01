package com.dipo33.moneymod.capability.provider;

import com.dipo33.moneymod.capability.ICreditCardInfo;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.INBTBase;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.CapabilityInject;
import net.minecraftforge.common.capabilities.ICapabilitySerializable;
import net.minecraftforge.common.util.LazyOptional;

import java.util.Objects;
import javax.annotation.Nullable;

import static com.dipo33.moneymod.util.ForgeInjection.injected;

public class CreditCardProvider implements ICapabilitySerializable<INBTBase> {

    @CapabilityInject(ICreditCardInfo.class)
    public static final Capability<ICreditCardInfo> CREDIT_CARD_CAPABILITY = injected();

    private final ICreditCardInfo instance = Objects.requireNonNull(CREDIT_CARD_CAPABILITY.getDefaultInstance());
    private final LazyOptional<ICreditCardInfo> lazyOptional = LazyOptional.of(() -> instance);

    public static ICreditCardInfo get(ItemStack stack) {
        return stack.getCapability(CREDIT_CARD_CAPABILITY).orElseThrow(
            () -> new IllegalStateException("Credit card without card data: " + stack)
        );
    }

    @Override
    public <T> LazyOptional<T> getCapability(Capability<T> capability, @Nullable EnumFacing side) {
        return capability == CREDIT_CARD_CAPABILITY ? lazyOptional.cast() : LazyOptional.empty();
    }

    @Override
    public INBTBase serializeNBT() {
        return Objects.requireNonNull(CREDIT_CARD_CAPABILITY.writeNBT(this.instance, null));
    }

    @Override
    public void deserializeNBT(INBTBase nbt) {
        CREDIT_CARD_CAPABILITY.readNBT(this.instance, null, nbt);
    }
}
