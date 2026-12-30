package com.dipo33.moneymod.item;

import com.dipo33.moneymod.MoneyMod;
import com.dipo33.moneymod.init.ModItemGroups;
import com.dipo33.moneymod.init.ModItems;
import com.dipo33.moneymod.network.GuiHandler;
import com.dipo33.moneymod.util.MoneyUtils;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.World;

public class WalletItem extends Item {

    private static final String AUTO_PICKUP_KEY = "AutoPickup";

    public WalletItem(String name) {
        setUnlocalizedName(name);
        setTextureName(MoneyMod.MOD_ID + ":" + name);
        setCreativeTab(ModItemGroups.MOD_ITEM_GROUP);
        setMaxStackSize(1);
    }

    /**
     * Whether the stack can be kept in a wallet.
     */
    public static boolean canHold(ItemStack stack) {
        return MoneyUtils.isMoney(stack) || stack.getItem() == ModItems.CREDIT_CARD;
    }

    /**
     * Wallets pick money up unless it has been turned off.
     */
    public static boolean isAutoPickupEnabled(ItemStack wallet) {
        NBTTagCompound tag = wallet.getTagCompound();
        return tag == null || !tag.hasKey(AUTO_PICKUP_KEY) || tag.getBoolean(AUTO_PICKUP_KEY);
    }

    public static void toggleAutoPickup(ItemStack wallet) {
        boolean enabled = isAutoPickupEnabled(wallet);
        NBTTagCompound tag = wallet.getTagCompound();
        if (tag == null) {
            tag = new NBTTagCompound();
            wallet.setTagCompound(tag);
        }
        tag.setBoolean(AUTO_PICKUP_KEY, !enabled);
    }

    /*
     * With no use duration, the server replaces the held wallet with a copy after a right-click,
     * which leaves the opened screen working on a stack that is no longer in the inventory.
     */
    @Override
    public int getMaxItemUseDuration(ItemStack stack) {
        return 1;
    }

    @Override
    public ItemStack onItemRightClick(ItemStack stack, World world, EntityPlayer player) {
        if (!world.isRemote) {
            player.openGui(MoneyMod.instance, GuiHandler.GUI_WALLET, world, 0, 0, 0);
        }

        return stack;
    }
}
