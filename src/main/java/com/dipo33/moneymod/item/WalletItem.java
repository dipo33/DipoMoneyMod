package com.dipo33.moneymod.item;

import com.dipo33.moneymod.container.WalletContainer;
import com.dipo33.moneymod.init.ModItems;
import com.dipo33.moneymod.util.MoneyUtils;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.ServerPlayerEntity;
import net.minecraft.inventory.container.SimpleNamedContainerProvider;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.CompoundNBT;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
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
        return MoneyUtils.isMoney(stack) || stack.getItem() == ModItems.CREDIT_CARD.get();
    }

    /**
     * Wallets pick money up unless it has been turned off.
     */
    public static boolean isAutoPickupEnabled(ItemStack wallet) {
        CompoundNBT tag = wallet.getTag();
        return tag == null || !tag.contains(AUTO_PICKUP_KEY) || tag.getBoolean(AUTO_PICKUP_KEY);
    }

    public static void toggleAutoPickup(ItemStack wallet) {
        wallet.getOrCreateTag().putBoolean(AUTO_PICKUP_KEY, !isAutoPickupEnabled(wallet));
    }

    @Override
    public ActionResult<ItemStack> onItemRightClick(World world, PlayerEntity player, Hand hand) {
        if (!world.isRemote) {
            NetworkHooks.openGui((ServerPlayerEntity) player, new SimpleNamedContainerProvider(
                    (windowId, playerInventory, menuPlayer) -> new WalletContainer(windowId, playerInventory, hand),
                    player.getHeldItem(hand).getDisplayName()
                ),
                packet -> packet.writeEnumValue(hand));
        }
        return ActionResult.resultSuccess(player.getHeldItem(hand));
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
    public CompoundNBT getShareTag(ItemStack stack) {
        final CompoundNBT tag = stack.getTag();
        final CompoundNBT nbt = tag != null ? tag.copy() : new CompoundNBT();
        stack.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY).ifPresent(
            inventory -> nbt.put(INVENTORY_TAG, Objects.requireNonNull(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY.writeNBT(inventory, null)))
        );
        return nbt;
    }

    @Override
    public void readShareTag(ItemStack stack, @Nullable CompoundNBT nbt) {
        super.readShareTag(stack, nbt);
        if (nbt != null && nbt.contains(INVENTORY_TAG)) {
            stack.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY).ifPresent(
                inventory -> CapabilityItemHandler.ITEM_HANDLER_CAPABILITY.readNBT(inventory, null, nbt.get(INVENTORY_TAG))
            );
        }
    }
}
