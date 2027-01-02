package com.dipo33.moneymod.capability.storage;

import com.dipo33.moneymod.capability.ICreditCardInfo;
import com.dipo33.moneymod.util.LegacyNbt;
import net.minecraft.nbt.CompoundNBT;
import net.minecraft.nbt.INBT;
import net.minecraft.util.Direction;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.Capability.IStorage;

import javax.annotation.Nullable;

public class CreditCardStorage implements IStorage<ICreditCardInfo> {

    private static final String HAS_OWNER_KEY = "HasOwner";
    private static final String OWNER_KEY = "Owner";
    private static final String OWNER_NAME_KEY = "OwnerName";
    private static final String NUMBER_KEY = "Number";
    private static final String FAILED_ATTEMPTS_KEY = "FailedAttempts";

    @Nullable
    @Override
    public INBT writeNBT(Capability<ICreditCardInfo> capability, ICreditCardInfo instance, Direction side) {
        CompoundNBT nbt = new CompoundNBT();
        nbt.putBoolean(HAS_OWNER_KEY, instance.hasOwner());
        nbt.putUniqueId(OWNER_KEY, instance.getOwner());
        nbt.putString(OWNER_NAME_KEY, instance.getOwnerName());
        nbt.putInt(NUMBER_KEY, instance.getCardNumber());
        nbt.putInt(FAILED_ATTEMPTS_KEY, instance.getFailedAttempts());
        return nbt;
    }

    @Override
    public void readNBT(Capability<ICreditCardInfo> capability, ICreditCardInfo instance, Direction side, INBT nbt) {
        CompoundNBT compound = (CompoundNBT) nbt;
        instance.setHasOwner(compound.getBoolean(HAS_OWNER_KEY));
        instance.setOwner(LegacyNbt.readUniqueId(compound, OWNER_KEY));
        instance.setOwnerName(compound.getString(OWNER_NAME_KEY));
        instance.setCardNumber(compound.getInt(NUMBER_KEY));
        instance.setFailedAttempts(compound.getInt(FAILED_ATTEMPTS_KEY));
    }
}
