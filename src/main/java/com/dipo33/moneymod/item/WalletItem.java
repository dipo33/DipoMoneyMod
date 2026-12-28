package com.dipo33.moneymod.item;

import com.dipo33.moneymod.MoneyMod;
import com.dipo33.moneymod.network.GuiHandler;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;

public class WalletItem extends MoneyItem {

    public WalletItem(String name) {
        super(name);
        setMaxStackSize(1);
    }

    @Override
    public int getMaxItemUseDuration(ItemStack stack) {
        return 1;
    }

    @Override
    public ItemStack onItemRightClick(ItemStack stack, World world, EntityPlayer player) {
        if (!world.isRemote) {
            player.openGui(MoneyMod.instance, GuiHandler.GUI_WALLET, world, 0, 0, 0);
        }

        return stack;
    }
}
