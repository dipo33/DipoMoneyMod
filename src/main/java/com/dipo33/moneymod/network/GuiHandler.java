package com.dipo33.moneymod.network;

import com.dipo33.moneymod.client.gui.AtmScreen;
import com.dipo33.moneymod.client.gui.WalletScreen;
import com.dipo33.moneymod.container.AtmContainer;
import com.dipo33.moneymod.container.WalletContainer;
import com.dipo33.moneymod.inventory.WalletInventory;
import com.dipo33.moneymod.tileentity.AtmTileEntity;
import cpw.mods.fml.common.network.IGuiHandler;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;

public class GuiHandler implements IGuiHandler {

    public static final int GUI_WALLET = 0;
    public static final int GUI_ATM = 1;

    @Override
    public Object getServerGuiElement(int ID, EntityPlayer player, World world, int x, int y, int z) {
        switch (ID) {
            case GUI_WALLET:
                return new WalletContainer(player.inventory, new WalletInventory(player.getHeldItem()));
            case GUI_ATM:
                AtmTileEntity entity = (AtmTileEntity) world.getTileEntity(x, y, z);
                return new AtmContainer(player.inventory, entity);
            default:
                return null;
        }
    }

    @Override
    public Object getClientGuiElement(int ID, EntityPlayer player, World world, int x, int y, int z) {
        switch (ID) {
            case GUI_WALLET:
                return new WalletScreen(player.inventory, (WalletInventory) new WalletInventory(player.getHeldItem()));
            case GUI_ATM:
                AtmTileEntity entity = (AtmTileEntity) world.getTileEntity(x, y, z);
                return new AtmScreen(player.inventory, entity);
            default:
                return null;
        }
    }
}
