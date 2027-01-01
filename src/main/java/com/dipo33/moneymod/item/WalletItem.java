package com.dipo33.moneymod.item;

import com.dipo33.moneymod.container.WalletContainerProvider;
import com.dipo33.moneymod.init.ModItems;
import com.dipo33.moneymod.util.MoneyUtils;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.world.World;
import net.minecraftforge.fml.network.NetworkHooks;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.items.IItemHandler;

import javax.annotation.Nullable;
import java.util.Objects;

public class WalletItem extends Item {

    private static final String INVENTORY_TAG = "Inventory";
    private static final String AUTO_PICKUP_KEY = "AutoPickup";

    public WalletItem(Properties properties) {
        super(properties
            .maxStackSize(1)
        );
    }

    public static IItemHandler getInventory(ItemStack wallet) {
        return wallet.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY)
            .orElseThrow(() -> new IllegalStateException("Wallet without an inventory"));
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
        NBTTagCompound tag = wallet.getTag();
        return tag == null || !tag.hasKey(AUTO_PICKUP_KEY) || tag.getBoolean(AUTO_PICKUP_KEY);
    }

    public static void toggleAutoPickup(ItemStack wallet) {
        wallet.getOrCreateTag().setBoolean(AUTO_PICKUP_KEY, !isAutoPickupEnabled(wallet));
    }

    @Override
    public ActionResult<ItemStack> onItemRightClick(World world, EntityPlayer player, EnumHand hand) {
        if (!world.isRemote) {
            NetworkHooks.openGui((EntityPlayerMP) player, new WalletContainerProvider(player.getHeldItem(hand), hand),
                packet -> packet.writeEnumValue(hand));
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
    public NBTTagCompound getShareTag(ItemStack stack) {
        final NBTTagCompound tag = stack.getTag();
        final NBTTagCompound nbt = tag != null ? tag.copy() : new NBTTagCompound();
        stack.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY).ifPresent(
            inventory -> nbt.setTag(INVENTORY_TAG, Objects.requireNonNull(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY.writeNBT(inventory, null)))
        );
        return nbt;
    }

    @Override
    public void readShareTag(ItemStack stack, @Nullable NBTTagCompound nbt) {
        super.readShareTag(stack, nbt);
        if (nbt != null && nbt.hasKey(INVENTORY_TAG)) {
            stack.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY).ifPresent(
                inventory -> CapabilityItemHandler.ITEM_HANDLER_CAPABILITY.readNBT(inventory, null, nbt.getTag(INVENTORY_TAG))
            );
        }
    }
}
