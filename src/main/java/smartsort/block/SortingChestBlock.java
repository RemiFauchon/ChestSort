package smartsort.block;

import net.minecraft.world.level.block.ChestBlock;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.entity.ChestBlockEntity;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntityTicker;

import smartsort.registry.ModBlockEntities;
import smartsort.blockentity.SortingChestBlockEntity;

import java.util.function.Supplier;

public class SortingChestBlock extends ChestBlock {

    public SortingChestBlock(
            Supplier<BlockEntityType<? extends ChestBlockEntity>> blockEntityType,
            SoundEvent openSound,
            SoundEvent closeSound,
            Properties properties
    ) {
        super(blockEntityType, openSound, closeSound, properties);
    }

    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new SortingChestBlockEntity(pos, state);
    }

    @Override
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> type) {
        if (level.isClientSide()) {
            return super.getTicker(level, state, type);
        }
        return createTickerHelper(type, ModBlockEntities.SORTING_CHEST, SortingChestBlockEntity::serverTick);
    }
}