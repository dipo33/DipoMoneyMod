package com.dipo33.moneymod.block;

import com.dipo33.moneymod.tileentity.AtmTileEntity;
import com.dipo33.moneymod.util.VanillaConstants;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;

import java.util.ArrayList;

public class AtmBlock extends MoneyBlock {

    public AtmBlock(String name) {
        super(Material.iron, name);
        setBlockTextureName(VanillaConstants.QUARTZ_BLOCK_TEXTURE);
        setHardness(2F);
        setLightLevel(1F);
        setResistance(VanillaConstants.INDESTRUCTIBLE_RESISTANCE);
        setHarvestLevel(VanillaConstants.PICKAXE_TOOL_CLASS, VanillaConstants.WOOD_HARVEST_LEVEL);
    }

    @Override
    public boolean hasTileEntity(int metadata) {
        return true;
    }

    @Override
    public TileEntity createTileEntity(World world, int metadata) {
        return new AtmTileEntity();
    }

    @Override
    public void onBlockPlacedBy(World world, int x, int y, int z, EntityLivingBase placer, ItemStack stack) {
        final int direction = MathHelper.floor_double((double) (placer.rotationYaw * 4.0F / 360.0F) + 0.5D) & 3;
        world.setBlockMetadataWithNotify(x, y, z, direction, 2);

        final TileEntity tileEntity = world.getTileEntity(x, y, z);
        if (!(tileEntity instanceof AtmTileEntity))
            return;

        final AtmTileEntity atm = (AtmTileEntity) tileEntity;
        if (stack.hasDisplayName())
            atm.setCustomName(stack.getDisplayName());
        final NBTTagCompound tag = stack.getTagCompound();
        if (tag != null && tag.hasKey(VanillaConstants.REPAIR_COST_KEY))
            atm.setRepairCost(stack.getRepairCost());
    }

    @Override
    public void breakBlock(World world, int x, int y, int z, Block block, int meta) {
        TileEntity tileEntity = world.getTileEntity(x, y, z);
        if (tileEntity instanceof AtmTileEntity) {
            AtmTileEntity atm = (AtmTileEntity) tileEntity;
            for (int slot = 0; slot < atm.getSizeInventory(); ++slot) {
                ItemStack stack = atm.getStackInSlot(slot);
                if (stack != null) {
                    world.spawnEntityInWorld(new EntityItem(world, x + 0.5, y + 0.5, z + 0.5, stack));
                }
            }
        }

        super.breakBlock(world, x, y, z, block, meta);
    }

    @Override
    public ArrayList<ItemStack> getDrops(World world, int x, int y, int z, int metadata, int fortune) {
        final ArrayList<ItemStack> drops = super.getDrops(world, x, y, z, metadata, fortune);

        final TileEntity tileEntity = world.getTileEntity(x, y, z);
        if (tileEntity instanceof AtmTileEntity) {
            final AtmTileEntity atm = (AtmTileEntity) tileEntity;
            for (ItemStack drop : drops) {
                if (atm.hasCustomInventoryName())
                    drop.setStackDisplayName(atm.getInventoryName());
                if (atm.getRepairCost() != null)
                    drop.setRepairCost(atm.getRepairCost());
            }
        }
        return drops;
    }

    /*
     * Keeps the tile entity until the drops are made, so that they can take the ATM's name and repair cost.
     */
    @Override
    public boolean removedByPlayer(World world, EntityPlayer player, int x, int y, int z, boolean willHarvest) {
        return willHarvest || super.removedByPlayer(world, player, x, y, z, false);
    }

    @Override
    public void harvestBlock(World world, EntityPlayer player, int x, int y, int z, int metadata) {
        super.harvestBlock(world, player, x, y, z, metadata);
        world.setBlockToAir(x, y, z);
    }

    @Override
    public int getRenderType() {
        return VanillaConstants.NO_RENDER_TYPE;
    }

    @Override
    public boolean isOpaqueCube() {
        return false;
    }

    @Override
    public boolean renderAsNormalBlock() {
        return false;
    }
}
