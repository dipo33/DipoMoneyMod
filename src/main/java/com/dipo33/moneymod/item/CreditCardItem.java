package com.dipo33.moneymod.item;

import com.dipo33.moneymod.MoneyMod;
import com.dipo33.moneymod.capability.provider.CreditCardProvider;
import com.dipo33.moneymod.init.ModBlocks;
import com.dipo33.moneymod.init.ModItemGroups;
import com.dipo33.moneymod.network.GuiHandler;
import com.dipo33.moneymod.network.ModPacketHandler;
import com.dipo33.moneymod.network.message.client.AtmOpenCloseMessage;
import com.dipo33.moneymod.tileentity.AtmTileEntity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.world.World;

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

    /*
     * @Override public boolean onItemUse(ItemStack stack, EntityPlayer player,
     * World world, int x, int y, int z, int side, float hitX, float hitY, float
     * hitZ) { if (world.isRemote) return false; if (world.getBlock(x, y, z) !=
     * ModBlocks.atm) return false; AtmTileEntity atm = (AtmTileEntity)
     * world.getTileEntity(x, y, z);
     *
     * if (!atm.openable) { player.addChatMessage(new
     * ChatComponentTranslation("msg.atm.in_use", new Object[0])); return true; }
     *
     * atm.openable = false; ModPacketHandler.sendToDimension(new
     * AtmOpenCloseMessage(false, x, y, z), world.provider.dimensionId);
     * player.openGui(MoneyMod.instance, GuiHandler.GUI_ATM, world, x, y, z);
     * atm.setUser(player);
     *
     * return true; }
     */

    @Override
    public EnumActionResult onItemUse(EntityPlayer player, World world, BlockPos pos, EnumHand hand, EnumFacing facing, float hitX, float hitY, float hitZ) {
        if (world.isRemote)
            return EnumActionResult.PASS;
        if (world.getBlockState(pos).getBlock() != ModBlocks.atm)
            return EnumActionResult.PASS;

        AtmTileEntity atm = (AtmTileEntity) world.getTileEntity(pos);

        if (!atm.openable) {
            player.sendMessage(new TextComponentTranslation("msg.atm.in_use", new Object[0]));
            return EnumActionResult.SUCCESS;
        }

        atm.openable = false;
        ModPacketHandler.sendToDimension(new AtmOpenCloseMessage(false, pos.getX(), pos.getY(), pos.getZ()), world.provider.getDimension());
        atm.setUser(player, hand);
        player.openGui(MoneyMod.instance, GuiHandler.GUI_ATM, world, pos.getX(), pos.getY(), pos.getZ());

        return EnumActionResult.SUCCESS;
    }

    /*
     * The client doesn't receive capability data by default. In creative mode, moving an item makes
     * the client send its copy back to replace the server's, which would give a blank card.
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
        if (nbt != null && nbt.hasKey(SHARED_CARD_KEY)) {
            CreditCardProvider.CREDIT_CARD_CAPABILITY.readNBT(CreditCardProvider.get(stack), null, nbt.getCompoundTag(SHARED_CARD_KEY));
            nbt.removeTag(SHARED_CARD_KEY);
            if (nbt.isEmpty())
                nbt = null;
        }
        stack.setTagCompound(nbt);
    }
}
