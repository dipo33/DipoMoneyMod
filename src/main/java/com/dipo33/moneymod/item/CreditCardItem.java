package com.dipo33.moneymod.item;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.world.World;
import com.dipo33.moneymod.MoneyMod;
import com.dipo33.moneymod.init.ModBlocks;
import com.dipo33.moneymod.network.GuiHandler;
import com.dipo33.moneymod.network.ModPacketHandler;
import com.dipo33.moneymod.network.message.client.AtmOpenCloseMessage;
import com.dipo33.moneymod.tileentity.AtmTileEntity;

public class CreditCardItem extends MoneyItem {

    public CreditCardItem(String name) {
        super(name);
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
}