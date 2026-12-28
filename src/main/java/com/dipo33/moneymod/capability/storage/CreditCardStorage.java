package com.dipo33.moneymod.capability.storage;

import com.dipo33.moneymod.capability.ICreditCardInfo;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.Capability.IStorage;

public class CreditCardStorage implements IStorage<ICreditCardInfo> {

    @Override
    public NBTBase writeNBT(Capability<ICreditCardInfo> capability, ICreditCardInfo instance, EnumFacing side) {
        final NBTTagCompound nbt = new NBTTagCompound();
        nbt.setBoolean("HasOwner", instance.hasOwner());
        nbt.setUniqueId("Owner", instance.getOwner());
        nbt.setInteger("Number", instance.getCardNumber());
        return nbt;
    }

    @Override
    public void readNBT(Capability<ICreditCardInfo> capability, ICreditCardInfo instance, EnumFacing side, NBTBase nbt) {
        final NBTTagCompound compound = (NBTTagCompound) nbt;
        instance.setHasOwner(compound.getBoolean("HasOwner"));
        instance.setOwner(compound.getUniqueId("Owner"));
        instance.setCardNumber(compound.getInteger("Number"));
    }
}
