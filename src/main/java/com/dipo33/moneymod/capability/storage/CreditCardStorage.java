package com.dipo33.moneymod.capability.storage;

import com.dipo33.moneymod.capability.ICreditCardInfo;
import net.minecraft.nbt.INBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.Capability.IStorage;

import java.util.Objects;
import javax.annotation.Nullable;

public class CreditCardStorage implements IStorage<ICreditCardInfo> {

    private static final String HAS_OWNER_KEY = "HasOwner";
    private static final String OWNER_KEY = "Owner";
    private static final String OWNER_NAME_KEY = "OwnerName";
    private static final String NUMBER_KEY = "Number";
    private static final String FAILED_ATTEMPTS_KEY = "FailedAttempts";

    @Nullable
    @Override
    public INBTBase writeNBT(Capability<ICreditCardInfo> capability, ICreditCardInfo instance, EnumFacing side) {
        NBTTagCompound nbt = new NBTTagCompound();
        nbt.setBoolean(HAS_OWNER_KEY, instance.hasOwner());
        nbt.setUniqueId(OWNER_KEY, instance.getOwner());
        nbt.setString(OWNER_NAME_KEY, instance.getOwnerName());
        nbt.setInt(NUMBER_KEY, instance.getCardNumber());
        nbt.setInt(FAILED_ATTEMPTS_KEY, instance.getFailedAttempts());
        return nbt;
    }

    @Override
    public void readNBT(Capability<ICreditCardInfo> capability, ICreditCardInfo instance, EnumFacing side, INBTBase nbt) {
        NBTTagCompound compound = (NBTTagCompound) nbt;
        instance.setHasOwner(compound.getBoolean(HAS_OWNER_KEY));
        instance.setOwner(Objects.requireNonNull(compound.getUniqueId(OWNER_KEY)));
        instance.setOwnerName(compound.getString(OWNER_NAME_KEY));
        instance.setCardNumber(compound.getInt(NUMBER_KEY));
        instance.setFailedAttempts(compound.getInt(FAILED_ATTEMPTS_KEY));
    }
}
