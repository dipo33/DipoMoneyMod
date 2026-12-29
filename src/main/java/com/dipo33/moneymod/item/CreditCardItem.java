package com.dipo33.moneymod.item;

import com.dipo33.moneymod.MoneyMod;
import com.dipo33.moneymod.init.ModBlocks;
import com.dipo33.moneymod.init.ModItemGroups;
import com.dipo33.moneymod.network.GuiHandler;
import com.dipo33.moneymod.network.ModPacketHandler;
import com.dipo33.moneymod.network.message.client.AtmOpenCloseMessage;
import com.dipo33.moneymod.tileentity.AtmTileEntity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.world.World;

public class CreditCardItem extends Item {

    public CreditCardItem(String name) {
        setUnlocalizedName(name);
        setTextureName(MoneyMod.MOD_ID + ":" + name);
        setCreativeTab(ModItemGroups.MOD_ITEM_GROUP);
        setMaxStackSize(1);
    }

    @Override
    public boolean onItemUse(ItemStack stack, EntityPlayer player, World world, int x, int y, int z, int side,
                             float hitX, float hitY, float hitZ) {
        if (world.isRemote)
            return false;
        if (world.getBlock(x, y, z) != ModBlocks.atm)
            return false;
        AtmTileEntity atm = (AtmTileEntity) world.getTileEntity(x, y, z);

        if (!atm.openable) {
            player.addChatMessage(new ChatComponentTranslation("msg.atm.in_use", new Object[0]));
            return true;
        }

        atm.openable = false;
        ModPacketHandler.sendToDimension(new AtmOpenCloseMessage(false, x, y, z), world.provider.dimensionId);
        player.openGui(MoneyMod.instance, GuiHandler.GUI_ATM, world, x, y, z);
        atm.setUser(player);

        return true;
    }
}
