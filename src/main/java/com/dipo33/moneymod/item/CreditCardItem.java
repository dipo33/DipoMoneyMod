package com.dipo33.moneymod.item;

import com.dipo33.moneymod.atm.AtmSession;
import com.dipo33.moneymod.capability.provider.CreditCardProvider;
import com.dipo33.moneymod.container.AtmContainer;
import com.dipo33.moneymod.container.ContainerHelper;
import com.dipo33.moneymod.tileentity.AtmTileEntity;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.ServerPlayerEntity;
import net.minecraft.inventory.container.INamedContainerProvider;
import net.minecraft.inventory.container.SimpleNamedContainerProvider;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemUseContext;
import net.minecraft.nbt.CompoundNBT;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.ActionResultType;
import net.minecraft.util.Hand;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.util.text.TranslationTextComponent;
import net.minecraft.world.World;
import net.minecraftforge.fml.network.NetworkHooks;

import javax.annotation.Nullable;
import java.util.List;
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
        final World world = context.getWorld();
        final PlayerEntity player = context.getPlayer();
        final TileEntity tileEntity = world.getTileEntity(context.getPos());
        if (!(tileEntity instanceof AtmTileEntity))
            return super.onItemUse(context);

        if (!(player instanceof ServerPlayerEntity))
            return ActionResultType.SUCCESS;

        final AtmTileEntity atm = (AtmTileEntity) tileEntity;
        if (atm.isAvailable())
            openAtm((ServerPlayerEntity) player, atm, context.getHand());
        else
            player.sendMessage(new TranslationTextComponent(ContainerHelper.getTranslationKey("atm_not_available")), player.getGameProfile().getId());
        return ActionResultType.SUCCESS;
    }

    private void openAtm(ServerPlayerEntity player, AtmTileEntity atm, Hand hand) {
        final INamedContainerProvider provider = new SimpleNamedContainerProvider(
            (windowId, playerInventory, opener) -> new AtmContainer(windowId, playerInventory, atm, hand,
                new AtmSession(player, player.getHeldItem(hand), atm)),
            atm.getDisplayName()
        );
        NetworkHooks.openGui(player, provider, data -> {
            data.writeBlockPos(atm.getPos());
            data.writeEnumValue(hand);
        });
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

    @Override
    public void addInformation(ItemStack stack, @Nullable World world, List<ITextComponent> tooltip, ITooltipFlag flag) {
        stack.getCapability(CreditCardProvider.CREDIT_CARD_CAPABILITY).ifPresent(card -> {
            if (!card.getOwnerName().isEmpty())
                tooltip.add(new TranslationTextComponent("tooltip.dipomoneymod.credit_card_owner", card.getOwnerName()).mergeStyle(TextFormatting.GRAY));
        });
    }
}
