package com.dipo33.moneymod.network;

import com.dipo33.moneymod.client.gui.AtmScreen;
import com.dipo33.moneymod.client.gui.WalletScreen;
import com.dipo33.moneymod.container.AtmContainer;
import com.dipo33.moneymod.container.WalletContainer;
import com.dipo33.moneymod.tileentity.AtmTileEntity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.network.IGuiHandler;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.items.IItemHandler;

public class GuiHandler implements IGuiHandler {

    public static final int GUI_WALLET_MAIN = 0;
    public static final int GUI_WALLET_OFF = 1;
    public static final int GUI_ATM = 2;

    @Override
    public Object getServerGuiElement(int ID, EntityPlayer player, World world, int x, int y, int z) {
        IItemHandler cap;
        switch (ID) {
            case GUI_WALLET_MAIN:
                cap = player.getHeldItemMainhand().getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, null);
                return new WalletContainer(player.inventory, cap);
            case GUI_WALLET_OFF:
                cap = player.getHeldItemOffhand().getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, null);
                return new WalletContainer(player.inventory, cap);
            case GUI_ATM:
                AtmTileEntity atm = (AtmTileEntity) world.getTileEntity(new BlockPos(x, y, z));
                return new AtmContainer(player.inventory, atm);
            default:
                return null;
        }
    }

    @Override
    public Object getClientGuiElement(int ID, EntityPlayer player, World world, int x, int y, int z) {
        IItemHandler cap;
        switch (ID) {
            case GUI_WALLET_MAIN:
                cap = player.getHeldItemMainhand().getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, null);
                return new WalletScreen(player.inventory, cap);
            case GUI_WALLET_OFF:
                cap = player.getHeldItemOffhand().getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, null);
                return new WalletScreen(player.inventory, cap);
            case GUI_ATM:
                AtmTileEntity atm = (AtmTileEntity) world.getTileEntity(new BlockPos(x, y, z));
                return new AtmScreen(player.inventory, atm);
            default:
                return null;
        }
    }
}
