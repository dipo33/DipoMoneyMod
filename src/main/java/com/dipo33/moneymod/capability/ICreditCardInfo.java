package com.dipo33.moneymod.capability;

import net.minecraft.world.World;

import java.util.UUID;

public interface ICreditCardInfo {

    void init(UUID owner, World world);

    boolean hasOwner();

    void setHasOwner(boolean hasOwner);

    UUID getOwner();

    void setOwner(UUID owner);

    String getOwnerName();

    void setOwnerName(String ownerName);

    int getCardNumber();

    void setCardNumber(int number);

    int getFailedAttempts();

    void setFailedAttempts(int failedAttempts);
}
