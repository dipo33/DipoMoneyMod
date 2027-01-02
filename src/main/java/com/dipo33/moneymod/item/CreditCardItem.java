package com.dipo33.moneymod.item;

import com.dipo33.moneymod.MoneyMod;
import com.dipo33.moneymod.capability.provider.CreditCardProvider;
import com.dipo33.moneymod.container.ContainerHelper;
import com.dipo33.moneymod.init.ModItemGroups;
import com.dipo33.moneymod.network.GuiHandler;
import com.dipo33.moneymod.tileentity.AtmTileEntity;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

import java.util.List;
import javax.annotation.Nullable;
import java.util.Objects;

public class CreditCardItem extends Item {

    private static final String SHARED_CARD_KEY = "CreditCard";

    public CreditCardItem(String name) {
        setTranslationKey(name);
        setRegistryName(name);
        setCreativeTab(ModItemGroups.MOD_ITEM_GROUP);
        setMaxStackSize(1);
    }

    @Override
    public EnumActionResult onItemUse(EntityPlayer player, World world, BlockPos pos, EnumHand hand, EnumFacing facing, float hitX, float hitY, float hitZ) {
        final TileEntity tileEntity = world.getTileEntity(pos);
        if (!(tileEntity instanceof AtmTileEntity))
            return EnumActionResult.PASS;

        if (!(player instanceof EntityPlayerMP))
            return EnumActionResult.SUCCESS;

        if (((AtmTileEntity) tileEntity).isAvailable())
            openAtm(player, world, pos, hand);
        else
            player.sendMessage(new TextComponentTranslation(ContainerHelper.getTranslationKey("atm_not_available")));
        return EnumActionResult.SUCCESS;
    }

    private void openAtm(EntityPlayer player, World world, BlockPos pos, EnumHand hand) {
        final int guiId = hand == EnumHand.MAIN_HAND ? GuiHandler.GUI_ATM_MAIN : GuiHandler.GUI_ATM_OFF;
        player.openGui(MoneyMod.instance, guiId, world, pos.getX(), pos.getY(), pos.getZ());
    }

    /*
     * The client doesn't receive capability data by default. In creative mode, moving an item makes
     * the client send its copy back to replace the server's, which would lose the data.
     */
    @Override
    @Nullable
    public NBTTagCompound getNBTShareTag(ItemStack stack) {
        if (!stack.hasCapability(CreditCardProvider.CREDIT_CARD_CAPABILITY, null))
            return stack.getTagCompound();

        final NBTTagCompound tag = stack.getTagCompound();
        final NBTTagCompound nbt = tag != null ? tag.copy() : new NBTTagCompound();
        final NBTBase card = CreditCardProvider.CREDIT_CARD_CAPABILITY.writeNBT(CreditCardProvider.get(stack), null);
        nbt.setTag(SHARED_CARD_KEY, Objects.requireNonNull(card));
        return nbt;
    }

    @Override
    public void readNBTShareTag(ItemStack stack, @Nullable NBTTagCompound nbt) {
        super.readNBTShareTag(stack, nbt);
        if (nbt != null && nbt.hasKey(SHARED_CARD_KEY))
            CreditCardProvider.CREDIT_CARD_CAPABILITY.readNBT(CreditCardProvider.get(stack), null, nbt.getCompoundTag(SHARED_CARD_KEY));
    }

    @Override
    @SideOnly(Side.CLIENT)
    public void addInformation(ItemStack stack, @Nullable World world, List<String> tooltip, ITooltipFlag flag) {
        if (!stack.hasCapability(CreditCardProvider.CREDIT_CARD_CAPABILITY, null))
            return;

        final String ownerName = CreditCardProvider.get(stack).getOwnerName();
        if (!ownerName.isEmpty())
            tooltip.add(I18n.format("tooltip.dipomoneymod.credit_card_owner", ownerName));
    }
}
