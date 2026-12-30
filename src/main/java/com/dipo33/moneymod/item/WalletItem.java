package com.dipo33.moneymod.item;

import com.dipo33.moneymod.MoneyMod;
import com.dipo33.moneymod.init.ModItemGroups;
import com.dipo33.moneymod.init.ModItems;
import com.dipo33.moneymod.network.GuiHandler;
import com.dipo33.moneymod.util.MoneyUtils;
import com.dipo33.moneymod.util.NbtUtils;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.world.World;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.items.IItemHandler;

import javax.annotation.Nullable;
import java.util.Objects;

public class WalletItem extends Item {

    private static final String INVENTORY_TAG = "Inventory";
    private static final String AUTO_PICKUP_KEY = "AutoPickup";

    public WalletItem(String name) {
        setTranslationKey(name);
        setRegistryName(name);
        setCreativeTab(ModItemGroups.MOD_ITEM_GROUP);
        setMaxStackSize(1);
    }

    public static IItemHandler getInventory(ItemStack wallet) {
        IItemHandler inventory = wallet.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, null);
        if (inventory == null)
            throw new IllegalStateException("Wallet without an inventory");
        return inventory;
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
        NbtUtils.getOrCreateTag(wallet).setBoolean(AUTO_PICKUP_KEY, !isAutoPickupEnabled(wallet));
    }

    @Override
    public ActionResult<ItemStack> onItemRightClick(World world, EntityPlayer player, EnumHand hand) {
        if (!world.isRemote) {
            int guiId = hand == EnumHand.MAIN_HAND ? GuiHandler.GUI_WALLET_MAIN : GuiHandler.GUI_WALLET_OFF;
            player.openGui(MoneyMod.instance, guiId, world, 0, 0, 0);
        }
        return new ActionResult<>(EnumActionResult.SUCCESS, player.getHeldItem(hand));
    }

    @Override
    public boolean shouldCauseReequipAnimation(ItemStack oldStack, ItemStack newStack, boolean slotChanged) {
        return slotChanged || oldStack.getItem() != newStack.getItem();
    }

    /*
     * The client doesn't receive capability data by default. In creative mode, moving an item makes
     * the client send its copy back to replace the server's, which would lose the data.
     */
    @Override
    @Nullable
    public NBTTagCompound getNBTShareTag(ItemStack stack) {
        final NBTTagCompound tag = stack.getTagCompound();
        final NBTTagCompound nbt = tag != null ? tag.copy() : new NBTTagCompound();
        final IItemHandler inventory = stack.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, null);
        if (inventory != null)
            nbt.setTag(INVENTORY_TAG, Objects.requireNonNull(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY.writeNBT(inventory, null)));
        return nbt;
    }

    @Override
    public void readNBTShareTag(ItemStack stack, @Nullable NBTTagCompound nbt) {
        super.readNBTShareTag(stack, nbt);
        if (nbt != null && nbt.hasKey(INVENTORY_TAG)) {
            final IItemHandler inventory = stack.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, null);
            if (inventory != null)
                CapabilityItemHandler.ITEM_HANDLER_CAPABILITY.readNBT(inventory, null, nbt.getTag(INVENTORY_TAG));
        }
    }
}
