package com.dipo33.moneymod.item;

import com.dipo33.moneymod.capability.provider.CreditCardProvider;
import com.dipo33.moneymod.container.ContainerHelper;
import com.dipo33.moneymod.init.ModBlocks;
import com.dipo33.moneymod.tileentity.AtmTileEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.ServerPlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemUseContext;
import net.minecraft.nbt.CompoundNBT;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.ActionResultType;
import net.minecraft.util.text.TranslationTextComponent;
import net.minecraftforge.fml.network.NetworkHooks;

import javax.annotation.Nullable;
import java.util.Objects;

public class CreditCardItem extends Item {

    private static final String SHARED_CARD_KEY = "CreditCard";

    public CreditCardItem(Properties properties) {
        super(properties
            .maxStackSize(1)
        );
    }

    @Override
    public ActionResultType onItemUse(ItemUseContext context) {
        if (context.getWorld().isRemote)
            return super.onItemUse(context);
        if (context.getWorld().getBlockState(context.getPos()).getBlock() != ModBlocks.ATM_BLOCK.get())
            return super.onItemUse(context);

        TileEntity tileEntity = context.getWorld().getTileEntity(context.getPos());
        if (tileEntity instanceof AtmTileEntity) {
            AtmTileEntity atmTileEntity = (AtmTileEntity) tileEntity;
            if (!atmTileEntity.isAvailable()) {
                final PlayerEntity player = context.getPlayer();
                if (player == null)
                    return ActionResultType.PASS;
                player.sendMessage(new TranslationTextComponent(ContainerHelper.getUnlocalizedText("atm_not_available")), player.getGameProfile().getId());
                return ActionResultType.SUCCESS;
            }
            atmTileEntity.hand = context.getHand();
            NetworkHooks.openGui((ServerPlayerEntity) Objects.requireNonNull(context.getPlayer()), atmTileEntity, packet -> {
                    packet.writeBlockPos(context.getPos());
                    packet.writeByte(context.getHand().ordinal());
                }
            );
        }

        return ActionResultType.SUCCESS;
    }

    /*
     * The client doesn't receive capability data by default. In creative mode, moving an item makes
     * the client send its copy back to replace the server's, which would lose the data.
     */
    @Override
    public CompoundNBT getShareTag(ItemStack stack) {
        final CompoundNBT tag = stack.getTag();
        final CompoundNBT nbt = tag != null ? tag.copy() : new CompoundNBT();
        stack.getCapability(CreditCardProvider.CREDIT_CARD_CAPABILITY).ifPresent(
            card -> nbt.put(SHARED_CARD_KEY, Objects.requireNonNull(CreditCardProvider.CREDIT_CARD_CAPABILITY.writeNBT(card, null)))
        );
        return nbt;
    }

    @Override
    public void readShareTag(ItemStack stack, @Nullable CompoundNBT nbt) {
        super.readShareTag(stack, nbt);
        if (nbt != null && nbt.contains(SHARED_CARD_KEY)) {
            stack.getCapability(CreditCardProvider.CREDIT_CARD_CAPABILITY).ifPresent(
                card -> CreditCardProvider.CREDIT_CARD_CAPABILITY.readNBT(card, null, nbt.get(SHARED_CARD_KEY))
            );
        }
    }
}
