package com.dipo33.moneymod.network;

import com.dipo33.moneymod.atm.AtmSession;
import com.dipo33.moneymod.client.gui.AtmScreen;
import com.dipo33.moneymod.client.gui.WalletScreen;
import com.dipo33.moneymod.container.AtmContainer;
import com.dipo33.moneymod.container.WalletContainer;
import com.dipo33.moneymod.inventory.WalletInventory;
import com.dipo33.moneymod.tileentity.AtmTileEntity;
import cpw.mods.fml.common.network.IGuiHandler;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.tileentity.TileEntity;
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
                return createAtmContainer(player, getAtm(world, x, y, z));
            default:
                return null;
        }
    }

    @Override
    public Object getClientGuiElement(int ID, EntityPlayer player, World world, int x, int y, int z) {
        switch (ID) {
            case GUI_WALLET:
                return new WalletScreen(player.inventory, new WalletInventory(player.getHeldItem()));
            case GUI_ATM:
                return new AtmScreen(player.inventory, new AtmContainer(player.inventory, getAtm(world, x, y, z), null));
            default:
                return null;
        }
    }

    private static AtmTileEntity getAtm(World world, int x, int y, int z) {
        final TileEntity tileEntity = world.getTileEntity(x, y, z);
        if (tileEntity instanceof AtmTileEntity)
            return (AtmTileEntity) tileEntity;
        throw new IllegalStateException("No ATM to open at " + x + ", " + y + ", " + z);
    }

    private static AtmContainer createAtmContainer(EntityPlayer player, AtmTileEntity atm) {
        final AtmSession session = new AtmSession((EntityPlayerMP) player, player.getHeldItem(), atm);
        return new AtmContainer(player.inventory, atm, session);
    }
}
