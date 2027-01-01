package com.dipo33.moneymod.block;

import com.dipo33.moneymod.init.ModTileEntityTypes;
import com.dipo33.moneymod.tileentity.AtmTileEntity;
import com.dipo33.moneymod.util.VanillaConstants;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.HorizontalBlock;
import net.minecraft.entity.LivingEntity;
import net.minecraft.inventory.InventoryHelper;
import net.minecraft.item.BlockItemUseContext;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.CompoundNBT;
import net.minecraft.state.StateContainer;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.Direction;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockReader;
import net.minecraft.world.World;
import net.minecraftforge.items.ItemStackHandler;

import javax.annotation.Nullable;

public class AtmBlock extends HorizontalBlock {

    public AtmBlock(Properties properties) {
        super(properties.setLightLevel(state -> 15));
        super.setDefaultState(this.getDefaultState()
            .with(HORIZONTAL_FACING, Direction.NORTH)
        );
    }

    @Override
    public boolean hasTileEntity(BlockState state) {
        return true;
    }

    @Nullable
    @Override
    public TileEntity createTileEntity(BlockState state, IBlockReader world) {
        return ModTileEntityTypes.ATM.get().create();
    }

    @Override
    public void onBlockPlacedBy(World world, BlockPos pos, BlockState state, @Nullable LivingEntity placer, ItemStack stack) {
        final TileEntity tileEntity = world.getTileEntity(pos);
        if (!(tileEntity instanceof AtmTileEntity))
            return;

        final AtmTileEntity atm = (AtmTileEntity) tileEntity;
        if (stack.hasDisplayName())
            atm.setCustomName(stack.getDisplayName());
        final CompoundNBT tag = stack.getTag();
        if (tag != null && tag.contains(VanillaConstants.REPAIR_COST_KEY))
            atm.setRepairCost(stack.getRepairCost());
    }

    @Override
    @SuppressWarnings("deprecation")
    public void onReplaced(BlockState state, World world, BlockPos pos, BlockState newState, boolean isMoving) {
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
    public BlockState getStateForPlacement(BlockItemUseContext context) {
        return this.getDefaultState().with(HORIZONTAL_FACING, context.getPlacementHorizontalFacing().getOpposite());
    }

    @Override
    protected void fillStateContainer(StateContainer.Builder<Block, BlockState> builder) {
        super.fillStateContainer(builder);
        builder.add(HORIZONTAL_FACING);
    }
}
