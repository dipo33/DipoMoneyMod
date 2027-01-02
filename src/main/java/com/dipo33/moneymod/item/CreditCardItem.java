package com.dipo33.moneymod.item;

import com.dipo33.moneymod.MoneyMod;
import com.dipo33.moneymod.container.ContainerHelper;
import com.dipo33.moneymod.init.ModItemGroups;
import com.dipo33.moneymod.network.GuiHandler;
import com.dipo33.moneymod.tileentity.AtmTileEntity;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.resources.I18n;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.world.World;

import java.util.List;

public class CreditCardItem extends Item {

    public CreditCardItem(String name) {
        setUnlocalizedName(name);
        setTextureName(MoneyMod.MOD_ID + ":" + name);
        setCreativeTab(ModItemGroups.MOD_ITEM_GROUP);
        setMaxStackSize(1);
    }

    /*
     * With no use duration, the server replaces the held card with a copy after a right-click,
     * which closes the ATM as if the card had left its slot.
     */
    @Override
    public int getMaxItemUseDuration(ItemStack stack) {
        return 1;
    }

    @Override
    public boolean onItemUse(ItemStack stack, EntityPlayer player, World world, int x, int y, int z, int side,
                             float hitX, float hitY, float hitZ) {
        final TileEntity tileEntity = world.getTileEntity(x, y, z);
        if (!(tileEntity instanceof AtmTileEntity))
            return false;

        if (!(player instanceof EntityPlayerMP))
            return true;

        if (((AtmTileEntity) tileEntity).isAvailable())
            player.openGui(MoneyMod.instance, GuiHandler.GUI_ATM, world, x, y, z);
        else
            player.addChatMessage(new ChatComponentTranslation(ContainerHelper.getTranslationKey("atm_not_available")));
        return true;
    }

    @Override
    @SideOnly(Side.CLIENT)
    public void addInformation(ItemStack stack, EntityPlayer player, List<String> tooltip, boolean advanced) {
        final String ownerName = CreditCardData.get(stack).getOwnerName();
        if (!ownerName.isEmpty())
            tooltip.add(I18n.format("tooltip.dipomoneymod.credit_card_owner", ownerName));
    }
}
