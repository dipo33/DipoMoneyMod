package com.dipo33.moneymod.item;

import com.dipo33.moneymod.container.ContainerHelper;
import com.dipo33.moneymod.container.WalletContainer;
import com.dipo33.moneymod.init.ModContainerTypes;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.entity.player.ServerPlayerEntity;
import net.minecraft.inventory.container.Container;
import net.minecraft.inventory.container.INamedContainerProvider;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.CompoundNBT;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TranslationTextComponent;
import net.minecraft.world.World;
import net.minecraftforge.fml.network.NetworkHooks;
import net.minecraftforge.items.CapabilityItemHandler;

import javax.annotation.Nullable;
import java.util.Objects;

public class WalletItem extends Item {

    private static final String INVENTORY_TAG = "Inventory";

    public WalletItem(Properties properties) {
        super(properties
            .maxStackSize(1)
        );
    }

    @Override
    public ActionResult<ItemStack> onItemRightClick(World world, PlayerEntity player, Hand hand) {
        if (!world.isRemote)
            NetworkHooks.openGui((ServerPlayerEntity) player, new INamedContainerProvider() {
                    @Override
                    public ITextComponent getDisplayName() {
                        return new TranslationTextComponent(ContainerHelper.getUnlocalizedText(ModContainerTypes.WALLET.get()));
                    }

                    @Override
                    public Container createMenu(int windowId, PlayerInventory playerInventory, PlayerEntity player) {
                        return new WalletContainer(windowId, playerInventory, hand);
                    }
                },
                packet -> packet.writeByte(hand.ordinal()));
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
