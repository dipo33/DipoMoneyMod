package com.dipo33.moneymod.block;

import com.dipo33.moneymod.init.ModTileEntityTypes;
import com.dipo33.moneymod.tileentity.AtmTileEntity;
import com.dipo33.moneymod.util.VanillaConstants;
import net.minecraft.block.Block;
import net.minecraft.block.BlockHorizontal;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.fluid.IFluidState;
import net.minecraft.inventory.InventoryHelper;
import net.minecraft.item.BlockItemUseContext;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.state.StateContainer;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.NonNullList;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockReader;
import net.minecraft.world.World;
import net.minecraftforge.common.ToolType;
import net.minecraftforge.items.ItemStackHandler;

import javax.annotation.Nullable;

public class AtmBlock extends BlockHorizontal {

    public AtmBlock(Properties properties) {
        super(properties.lightValue(15));
        super.setDefaultState(this.getDefaultState()
            .with(HORIZONTAL_FACING, EnumFacing.NORTH)
        );
    }

    @Override
    public boolean hasTileEntity(IBlockState state) {
        return true;
    }

    @Nullable
    @Override
    public TileEntity createTileEntity(IBlockState state, IBlockReader world) {
        return ModTileEntityTypes.ATM.create();
    }

    @Override
    public ToolType getHarvestTool(IBlockState state) {
        return ToolType.PICKAXE;
    }

    @Override
    public int getHarvestLevel(IBlockState state) {
        return VanillaConstants.WOOD_HARVEST_LEVEL;
    }

    @Override
    public void onBlockPlacedBy(World world, BlockPos pos, IBlockState state, @Nullable EntityLivingBase placer, ItemStack stack) {
        final TileEntity tileEntity = world.getTileEntity(pos);
        if (!(tileEntity instanceof AtmTileEntity))
            return;

        final AtmTileEntity atm = (AtmTileEntity) tileEntity;
        if (stack.hasDisplayName())
            atm.setCustomName(stack.getDisplayName());
        final NBTTagCompound tag = stack.getTag();
        if (tag != null && tag.hasKey(VanillaConstants.REPAIR_COST_KEY))
            atm.setRepairCost(stack.getRepairCost());
    }

    @Override
    @SuppressWarnings("deprecation")
    public void onReplaced(IBlockState state, World world, BlockPos pos, IBlockState newState, boolean isMoving) {
        if (state.getBlock() != newState.getBlock()) {
            final TileEntity tileEntity = world.getTileEntity(pos);
            if (tileEntity instanceof AtmTileEntity) {
                final ItemStackHandler inventory = ((AtmTileEntity) tileEntity).inventory;
                for (int slot = 0; slot < inventory.getSlots(); ++slot)
                    InventoryHelper.spawnItemStack(world, pos.getX(), pos.getY(), pos.getZ(), inventory.getStackInSlot(slot));
            }
        }
        super.onReplaced(state, world, pos, newState, isMoving);
    }

    @Override
    public void getDrops(IBlockState state, NonNullList<ItemStack> drops, World world, BlockPos pos, int fortune) {
        super.getDrops(state, drops, world, pos, fortune);

        final TileEntity tileEntity = world.getTileEntity(pos);
        if (tileEntity instanceof AtmTileEntity) {
            final AtmTileEntity atm = (AtmTileEntity) tileEntity;
            for (ItemStack drop : drops) {
                if (atm.hasCustomName())
                    drop.setDisplayName(atm.getName());
                if (atm.getRepairCost() != null)
                    drop.setRepairCost(atm.getRepairCost());
            }
        }
    }

    /*
     * Keeps the tile entity until the drops are made, so that they can take the ATM's name and repair cost.
     */
    @Override
    public boolean removedByPlayer(IBlockState state, World world, BlockPos pos, EntityPlayer player, boolean willHarvest, IFluidState fluid) {
        return willHarvest || super.removedByPlayer(state, world, pos, player, false, fluid);
    }

    @Override
    public void harvestBlock(World world, EntityPlayer player, BlockPos pos, IBlockState state, @Nullable TileEntity tileEntity, ItemStack tool) {
        super.harvestBlock(world, player, pos, state, tileEntity, tool);
        world.removeBlock(pos);
    }

    @Override
    public IBlockState getStateForPlacement(BlockItemUseContext context) {
        return this.getDefaultState().with(HORIZONTAL_FACING, context.getPlacementHorizontalFacing().getOpposite());
    }

    @Override
    protected void fillStateContainer(StateContainer.Builder<Block, IBlockState> builder) {
        super.fillStateContainer(builder);
        builder.add(HORIZONTAL_FACING);
    }
}
