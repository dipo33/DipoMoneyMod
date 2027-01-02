package com.dipo33.moneymod.capability;

import com.dipo33.moneymod.world.AccountWorldSavedData;
import net.minecraft.world.World;

import java.util.UUID;

public class CreditCardInfo implements ICreditCardInfo {

    private UUID owner = UUID.randomUUID();
    private boolean hasOwner = false;
    private String ownerName = "";
    private int cardNumber = -1;
    private int failedAttempts = 0;

    @Override
    public void init(UUID owner, World world) {
        this.owner = owner;
        this.hasOwner = true;
        this.cardNumber = AccountWorldSavedData.get(world).getNextCardID();
        this.failedAttempts = 0;
    }

    @Override
    public boolean hasOwner() {
        return hasOwner;
    }

    @Override
    public void setHasOwner(boolean hasOwner) {
        this.hasOwner = hasOwner;
    }

    @Override
    public UUID getOwner() {
        return this.owner;
    }

    @Override
    public void setOwner(UUID owner) {
        this.owner = owner;
    }

    @Override
    public String getOwnerName() {
        return ownerName;
    }

    @Override
    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }

    @Override
    public int getCardNumber() {
        return this.cardNumber;
    }

    @Override
    public void setCardNumber(int cardNumber) {
        this.cardNumber = cardNumber;
    }

    @Override
    public int getFailedAttempts() {
        return failedAttempts;
    }

    @Override
    public void setFailedAttempts(int failedAttempts) {
        this.failedAttempts = failedAttempts;
    }
}
