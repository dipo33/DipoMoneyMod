package com.dipo33.moneymod.util;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;

public final class ItemUtils {

    private ItemUtils() {
    }

    /**
     * Puts the stack in the player's inventory and drops at the player whatever doesn't fit.
     */
    public static void giveItemToPlayer(EntityPlayer player, ItemStack stack) {
        if (!player.inventory.addItemStackToInventory(stack))
            player.dropPlayerItemWithRandomChoice(stack, false);
    }
}
