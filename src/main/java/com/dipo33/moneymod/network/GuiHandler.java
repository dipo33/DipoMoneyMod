package com.dipo33.moneymod.network;

import com.dipo33.moneymod.atm.AtmSession;
import com.dipo33.moneymod.client.gui.AtmScreen;
import com.dipo33.moneymod.client.gui.WalletScreen;
import com.dipo33.moneymod.container.AtmContainer;
import com.dipo33.moneymod.container.WalletContainer;
import com.dipo33.moneymod.tileentity.AtmTileEntity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.network.IGuiHandler;

import javax.annotation.Nullable;

public class GuiHandler implements IGuiHandler {

    public static final int GUI_WALLET_MAIN = 0;
    public static final int GUI_WALLET_OFF = 1;
    public static final int GUI_ATM_MAIN = 2;
    public static final int GUI_ATM_OFF = 3;

    @Override
    @Nullable
    public Object getServerGuiElement(int ID, EntityPlayer player, World world, int x, int y, int z) {
        switch (ID) {
            case GUI_WALLET_MAIN:
                return new WalletContainer(player.inventory, EnumHand.MAIN_HAND);
            case GUI_WALLET_OFF:
                return new WalletContainer(player.inventory, EnumHand.OFF_HAND);
            case GUI_ATM_MAIN:
                return createAtmContainer(player, getAtm(world, x, y, z), EnumHand.MAIN_HAND);
            case GUI_ATM_OFF:
                return createAtmContainer(player, getAtm(world, x, y, z), EnumHand.OFF_HAND);
            default:
                return null;
        }
    }

    @Override
    @Nullable
    public Object getClientGuiElement(int ID, EntityPlayer player, World world, int x, int y, int z) {
        switch (ID) {
            case GUI_WALLET_MAIN:
                return new WalletScreen(player.inventory, EnumHand.MAIN_HAND);
            case GUI_WALLET_OFF:
                return new WalletScreen(player.inventory, EnumHand.OFF_HAND);
            case GUI_ATM_MAIN:
                return new AtmScreen(player.inventory, new AtmContainer(player.inventory, getAtm(world, x, y, z), EnumHand.MAIN_HAND, null));
            case GUI_ATM_OFF:
                return new AtmScreen(player.inventory, new AtmContainer(player.inventory, getAtm(world, x, y, z), EnumHand.OFF_HAND, null));
            default:
                return null;
        }
    }

    private static AtmTileEntity getAtm(World world, int x, int y, int z) {
        final BlockPos pos = new BlockPos(x, y, z);
        final TileEntity tileEntity = world.getTileEntity(pos);
        if (tileEntity instanceof AtmTileEntity)
            return (AtmTileEntity) tileEntity;
        throw new IllegalStateException("No ATM to open at " + pos);
    }

    private static AtmContainer createAtmContainer(EntityPlayer player, AtmTileEntity atm, EnumHand hand) {
        final AtmSession session = new AtmSession((EntityPlayerMP) player, player.getHeldItem(hand), atm);
        return new AtmContainer(player.inventory, atm, hand, session);
    }
}
