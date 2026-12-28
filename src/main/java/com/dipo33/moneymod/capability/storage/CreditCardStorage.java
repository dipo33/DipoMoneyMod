package com.dipo33.moneymod.capability.storage;

import net.minecraft.nbt.CompoundNBT;
import net.minecraft.nbt.INBT;
import net.minecraft.util.Direction;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.Capability.IStorage;
import com.dipo33.moneymod.capability.ICreditCardInfo;

import javax.annotation.Nullable;

public class CreditCardStorage implements IStorage<ICreditCardInfo> {

    @Nullable
    @Override
    public INBT writeNBT(Capability<ICreditCardInfo> capability, ICreditCardInfo instance, Direction side) {
        CompoundNBT nbt = new CompoundNBT();
        nbt.putBoolean("HasOwner", instance.hasOwner());
        nbt.putUniqueId("Owner", instance.getOwner());
        nbt.putInt("Number", instance.getCardNumber());
        return nbt;
    }

    @Override
    public void readNBT(Capability<ICreditCardInfo> capability, ICreditCardInfo instance, Direction side, INBT nbt) {
        CompoundNBT compound = (CompoundNBT) nbt;
        instance.setHasOwner(compound.getBoolean("HasOwner"));
        instance.setOwner(compound.getUniqueId("Owner"));
        instance.setCardNumber(compound.getInt("Number"));
    }
}
