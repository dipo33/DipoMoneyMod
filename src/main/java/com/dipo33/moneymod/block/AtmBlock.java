package com.dipo33.moneymod.block;

import com.dipo33.moneymod.tileentity.AtmTileEntity;
import com.dipo33.moneymod.util.VanillaConstants;
import net.minecraft.block.BlockHorizontal;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyDirection;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.NonNullList;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.InventoryHelper;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.Mirror;
import net.minecraft.util.Rotation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.items.ItemStackHandler;

import javax.annotation.Nullable;

public class AtmBlock extends MoneyBlock {

    public static final PropertyDirection FACING = BlockHorizontal.FACING;

    public AtmBlock(String name) {
        super(Material.IRON, name);
        setHardness(2F);
        setLightLevel(1F);
        setResistance(VanillaConstants.INDESTRUCTIBLE_RESISTANCE);
        setHarvestLevel(VanillaConstants.PICKAXE_TOOL_CLASS, VanillaConstants.WOOD_HARVEST_LEVEL);
        setDefaultState(this.blockState.getBaseState().withProperty(FACING, EnumFacing.NORTH));
    }

    @Override
    public boolean hasTileEntity(IBlockState state) {
        return true;
    }

    @Nullable
    @Override
    public TileEntity createTileEntity(World world, IBlockState state) {
        return new AtmTileEntity();
    }

    @Override
    public void onBlockPlacedBy(World world, BlockPos pos, IBlockState state, EntityLivingBase placer, ItemStack stack) {
        final TileEntity tileEntity = world.getTileEntity(pos);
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
    public void breakBlock(World world, BlockPos pos, IBlockState state) {
        final TileEntity tileEntity = world.getTileEntity(pos);
        if (tileEntity instanceof AtmTileEntity) {
            final ItemStackHandler inventory = ((AtmTileEntity) tileEntity).inventory;
            for (int slot = 0; slot < inventory.getSlots(); ++slot)
                InventoryHelper.spawnItemStack(world, pos.getX(), pos.getY(), pos.getZ(), inventory.getStackInSlot(slot));
        }
        super.breakBlock(world, pos, state);
    }

    @Override
    public void getDrops(NonNullList<ItemStack> drops, IBlockAccess world, BlockPos pos, IBlockState state, int fortune) {
        super.getDrops(drops, world, pos, state, fortune);

        final TileEntity tileEntity = world.getTileEntity(pos);
        if (tileEntity instanceof AtmTileEntity) {
            final AtmTileEntity atm = (AtmTileEntity) tileEntity;
            for (ItemStack drop : drops) {
                if (atm.hasCustomName())
                    drop.setStackDisplayName(atm.getName());
                if (atm.getRepairCost() != null)
                    drop.setRepairCost(atm.getRepairCost());
            }
        }
    }

    /*
     * Keeps the tile entity until the drops are made, so that they can take the ATM's name and repair cost.
     */
    @Override
    public boolean removedByPlayer(IBlockState state, World world, BlockPos pos, EntityPlayer player, boolean willHarvest) {
        return willHarvest || super.removedByPlayer(state, world, pos, player, false);
    }

    @Override
    public void harvestBlock(World world, EntityPlayer player, BlockPos pos, IBlockState state, @Nullable TileEntity tileEntity, ItemStack tool) {
        super.harvestBlock(world, player, pos, state, tileEntity, tool);
        world.setBlockToAir(pos);
    }

    @Override
    public IBlockState getStateForPlacement(World world, BlockPos pos, EnumFacing facing, float hitX, float hitY, float hitZ,
                                            int meta, EntityLivingBase placer, EnumHand hand) {
        return getDefaultState().withProperty(FACING, placer.getHorizontalFacing().getOpposite());
    }

    @Override
    @SuppressWarnings("deprecation")
    public boolean isOpaqueCube(IBlockState state) {
        return false;
    }

    @Override
    @SuppressWarnings("deprecation")
    public boolean isFullCube(IBlockState state) {
        return false;
    }

    @Override
    @SuppressWarnings("deprecation")
    public IBlockState getStateFromMeta(int meta) {
        final EnumFacing facing = EnumFacing.byIndex(meta);
        return getDefaultState().withProperty(FACING, facing.getAxis() == EnumFacing.Axis.Y ? EnumFacing.NORTH : facing);
    }

    @Override
    public int getMetaFromState(IBlockState state) {
        return state.getValue(FACING).getIndex();
    }

    @Override
    @SuppressWarnings("deprecation")
    public IBlockState withRotation(IBlockState state, Rotation rotation) {
        return state.withProperty(FACING, rotation.rotate(state.getValue(FACING)));
    }

    @Override
    @SuppressWarnings("deprecation")
    public IBlockState withMirror(IBlockState state, Mirror mirror) {
        return state.withRotation(mirror.toRotation(state.getValue(FACING)));
    }

    @Override
    protected BlockStateContainer createBlockState() {
        return new BlockStateContainer(this, FACING);
    }
}
