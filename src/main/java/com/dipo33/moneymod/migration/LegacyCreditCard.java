package com.dipo33.moneymod.migration;

import com.dipo33.moneymod.capability.ICreditCardInfo;
import com.dipo33.moneymod.capability.provider.CreditCardProvider;
import com.dipo33.moneymod.world.AccountWorldSavedData;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.World;

import java.util.UUID;

/**
 * Older versions kept the owner and the PIN in the card's NBT.
 */
public final class LegacyCreditCard {

    private LegacyCreditCard() {
    }

    /**
     * Moves the owner to the card's capability and the PIN to the world data.
     */
    public static void upgrade(ItemStack stack, World world) {
        final NBTTagCompound nbt = stack.getTagCompound();
        if (nbt == null || !nbt.hasKey("OwnerUUID"))
            return;

        final AccountWorldSavedData data = AccountWorldSavedData.get(world);
        final ICreditCardInfo card = CreditCardProvider.get(stack);
        final UUID owner = UUID.fromString(nbt.getString("OwnerUUID"));

        data.createAccount(owner, nbt.getString("OwnerName"));
        card.init(owner, world);
        if (nbt.hasKey("PIN"))
            data.setCardPIN(card.getCardNumber(), nbt.getString("PIN"));

        nbt.removeTag("OwnerUUID");
        nbt.removeTag("OwnerName");
        nbt.removeTag("PIN");
        if (nbt.isEmpty())
            stack.setTagCompound(null);
    }
}
