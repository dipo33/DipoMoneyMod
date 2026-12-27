package com.dipo33.moneymod.handler;

import cpw.mods.fml.common.network.IGuiHandler;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import com.dipo33.moneymod.container.ContainerATM;
import com.dipo33.moneymod.container.ContainerWallet;
import com.dipo33.moneymod.gui.GuiATM;
import com.dipo33.moneymod.gui.GuiWallet;
import com.dipo33.moneymod.inventory.InventoryWallet;
import com.dipo33.moneymod.tileentity.TileEntityATM;

public class GuiHandler implements IGuiHandler {

    public static final int GUI_WALLET = 0;
    public static final int GUI_ATM = 1;

    @Override
    public Object getServerGuiElement(int ID, EntityPlayer player, World world, int x, int y, int z) {
        switch (ID) {
        case GUI_WALLET:
            return new ContainerWallet(player.inventory, new InventoryWallet(player.getHeldItem()));
        case GUI_ATM:
            TileEntityATM entity = (TileEntityATM) world.getTileEntity(x, y, z);
            return new ContainerATM(player.inventory, entity);
        default:
            return null;
        }
    }

    @Override
    public Object getClientGuiElement(int ID, EntityPlayer player, World world, int x, int y, int z) {
        switch (ID) {
        case GUI_WALLET:
            return new GuiWallet(player.inventory, (InventoryWallet) new InventoryWallet(player.getHeldItem()));
        case GUI_ATM:
            TileEntityATM entity = (TileEntityATM) world.getTileEntity(x, y, z);
            return new GuiATM(player.inventory, entity);
        default:
            return null;
        }
    }
}