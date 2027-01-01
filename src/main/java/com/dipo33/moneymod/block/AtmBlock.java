package com.dipo33.moneymod.block;

import com.dipo33.moneymod.tileentity.AtmTileEntity;
import com.dipo33.moneymod.util.VanillaConstants;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;

public class AtmBlock extends MoneyBlock {

    public AtmBlock(String name) {
        super(Material.iron, name);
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
        if (stack.hasDisplayName() && tileEntity instanceof AtmTileEntity)
            ((AtmTileEntity) tileEntity).setCustomName(stack.getDisplayName());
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
    public void registerBlockIcons(IIconRegister icon) {
        this.blockIcon = icon.registerIcon("minecraft:quartz_block_side");// MoneyMod.MOD_ID + ":" + "atm"
    }

    @Override
    public int getRenderType() {
        return -1;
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
