package com.dipo33.moneymod.item;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.world.World;
import com.dipo33.moneymod.MoneyMod;
import com.dipo33.moneymod.block.MoneyBlocks;
import com.dipo33.moneymod.handler.GuiHandler;
import com.dipo33.moneymod.network.PacketDispatcher;
import com.dipo33.moneymod.network.packet.client.OpenCloseAtmMessage;
import com.dipo33.moneymod.tileentity.TileEntityATM;

public class ItemCreditCard extends MoneyItem {

    public ItemCreditCard(String name) {
        super(name);
        setMaxStackSize(1);
    }

    @Override
    public boolean onItemUse(ItemStack stack, EntityPlayer player, World world, int x, int y, int z, int side,
            float hitX, float hitY, float hitZ) {
        if (world.isRemote)
            return false;
        if (world.getBlock(x, y, z) != MoneyBlocks.atm)
            return false;
        TileEntityATM atm = (TileEntityATM) world.getTileEntity(x, y, z);

        if (!atm.openable) {
            player.addChatMessage(new ChatComponentTranslation("msg.atm.in_use", new Object[0]));
            return true;
        }

        atm.openable = false;
        PacketDispatcher.sendToDimension(new OpenCloseAtmMessage(false, x, y, z), world.provider.dimensionId);
        player.openGui(MoneyMod.instance, GuiHandler.GUI_ATM, world, x, y, z);
        atm.setUser(player);

        return true;
    }
}