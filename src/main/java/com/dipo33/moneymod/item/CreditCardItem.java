package com.dipo33.moneymod.item;

import com.dipo33.moneymod.atm.AtmSession;
import com.dipo33.moneymod.capability.provider.CreditCardProvider;
import com.dipo33.moneymod.container.AtmContainerProvider;
import com.dipo33.moneymod.container.ContainerHelper;
import com.dipo33.moneymod.tileentity.AtmTileEntity;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemUseContext;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.util.text.TextFormatting;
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
    public EnumActionResult onItemUse(ItemUseContext context) {
        final World world = context.getWorld();
        final EntityPlayer player = context.getPlayer();
        final TileEntity tileEntity = world.getTileEntity(context.getPos());
        if (!(tileEntity instanceof AtmTileEntity))
            return super.onItemUse(context);

        if (!(player instanceof EntityPlayerMP))
            return EnumActionResult.SUCCESS;

        final AtmTileEntity atm = (AtmTileEntity) tileEntity;
        if (atm.isAvailable())
            openAtm((EntityPlayerMP) player, atm, getHand(player, context.getItem()));
        else
            player.sendMessage(new TextComponentTranslation(ContainerHelper.getTranslationKey("atm_not_available")));
        return EnumActionResult.SUCCESS;
    }

    // The context doesn't say which hand is used in this version
    private static EnumHand getHand(EntityPlayer player, ItemStack card) {
        return player.getHeldItemMainhand() == card ? EnumHand.MAIN_HAND : EnumHand.OFF_HAND;
    }

    private void openAtm(EntityPlayerMP player, AtmTileEntity atm, EnumHand hand) {
        final AtmSession session = new AtmSession(player, player.getHeldItem(hand), atm);
        NetworkHooks.openGui(player, new AtmContainerProvider(atm, hand, session), data -> {
            data.writeBlockPos(atm.getPos());
            data.writeEnumValue(hand);
            data.writeTextComponent(atm.getDisplayName());
        });
    }

    /*
     * The client doesn't receive capability data by default. In creative mode, moving an item makes
     * the client send its copy back to replace the server's, which would lose the data.
     */
    @Override
    public NBTTagCompound getShareTag(ItemStack stack) {
        final NBTTagCompound tag = stack.getTag();
        final NBTTagCompound nbt = tag != null ? tag.copy() : new NBTTagCompound();
        stack.getCapability(CreditCardProvider.CREDIT_CARD_CAPABILITY).ifPresent(
            card -> nbt.setTag(SHARED_CARD_KEY, Objects.requireNonNull(CreditCardProvider.CREDIT_CARD_CAPABILITY.writeNBT(card, null)))
        );
        return nbt;
    }

    @Override
    public void readShareTag(ItemStack stack, @Nullable NBTTagCompound nbt) {
        super.readShareTag(stack, nbt);
        if (nbt != null && nbt.hasKey(SHARED_CARD_KEY)) {
            stack.getCapability(CreditCardProvider.CREDIT_CARD_CAPABILITY).ifPresent(
                card -> CreditCardProvider.CREDIT_CARD_CAPABILITY.readNBT(card, null, nbt.getTag(SHARED_CARD_KEY))
            );
        }
    }

    @Override
    public void addInformation(ItemStack stack, @Nullable World world, List<ITextComponent> tooltip, ITooltipFlag flag) {
        stack.getCapability(CreditCardProvider.CREDIT_CARD_CAPABILITY).ifPresent(card -> {
            if (!card.getOwnerName().isEmpty())
                tooltip.add(new TextComponentTranslation("tooltip.dipomoneymod.credit_card_owner", card.getOwnerName()).applyTextStyle(TextFormatting.GRAY));
        });
    }
}
