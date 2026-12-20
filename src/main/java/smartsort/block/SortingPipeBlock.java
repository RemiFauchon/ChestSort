package smartsort.block;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.*;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.ChestBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

public class SortingPipeBlock extends Block {
    public SortingPipeBlock(
            Properties properties
    ) {
        super(properties);
        registerDefaultState(stateDefinition.any()
                .setValue(NORTH, false)
                .setValue(EAST, false)
                .setValue(SOUTH, false)
                .setValue(WEST, false)
                .setValue(UP, false)
                .setValue(DOWN, false));
    }

    private static final VoxelShape CORE  = Block.box(5, 5, 5, 11, 11, 11);
    private static final VoxelShape ARM_NORTH = Block.box(5, 5, 0, 11, 11, 5);
    private static final VoxelShape ARM_SOUTH = Block.box(5, 5, 11, 11, 11, 16);
    private static final VoxelShape ARM_WEST  = Block.box(0, 5, 5, 5, 11, 11);
    private static final VoxelShape ARM_EAST  = Block.box(11, 5, 5, 16, 11, 11);
    private static final VoxelShape ARM_DOWN  = Block.box(5, 0, 5, 11, 5, 11);
    private static final VoxelShape ARM_UP    = Block.box(5, 11, 5, 11, 16, 11);

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        VoxelShape shape = CORE;

        if(state.getValue(NORTH)) shape = Shapes.or(shape, ARM_NORTH);
        if(state.getValue(EAST)) shape = Shapes.or(shape, ARM_EAST);
        if(state.getValue(SOUTH)) shape = Shapes.or(shape, ARM_SOUTH);
        if(state.getValue(WEST)) shape = Shapes.or(shape, ARM_WEST);
        if(state.getValue(UP)) shape = Shapes.or(shape, ARM_UP);
        if(state.getValue(DOWN)) shape = Shapes.or(shape, ARM_DOWN);

        return shape;
    }

    public static final BooleanProperty NORTH = BooleanProperty.create("north");
    public static final BooleanProperty EAST = BooleanProperty.create("east");
    public static final BooleanProperty SOUTH = BooleanProperty.create("south");
    public static final BooleanProperty WEST = BooleanProperty.create("west");
    public static final BooleanProperty UP = BooleanProperty.create("up");
    public static final BooleanProperty DOWN = BooleanProperty.create("down");

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder){
        builder.add(NORTH, EAST , SOUTH, WEST, UP, DOWN);
    }

    private boolean canConnectTo(BlockGetter level, BlockPos neighborPos){
        return level.getBlockState(neighborPos).getBlock() instanceof SortingPipeBlock
                || level.getBlockEntity(neighborPos) instanceof ChestBlockEntity;
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context){
        Level level = context.getLevel();
        BlockPos pos = context.getClickedPos();

        return defaultBlockState()
                .setValue(NORTH, canConnectTo(level, pos.north()))
                .setValue(EAST, canConnectTo(level, pos.east()))
                .setValue(SOUTH, canConnectTo(level, pos.south()))
                .setValue(WEST, canConnectTo(level, pos.west()))
                .setValue(UP, canConnectTo(level, pos.above()))
                .setValue(DOWN, canConnectTo(level, pos.below()));

    }

    private static BooleanProperty propertyFor(Direction direction){
        return switch (direction){
            case NORTH -> NORTH;
            case EAST -> EAST;
            case SOUTH -> SOUTH;
            case WEST -> WEST;
            case UP -> UP;
            case DOWN -> DOWN;
        };
    }

    @Override
    protected BlockState updateShape(BlockState state, LevelReader level, ScheduledTickAccess ticks, BlockPos pos, Direction directionToNeighbour, BlockPos neighbourPos, BlockState neighbourState, RandomSource random) {
        return state.setValue(propertyFor(directionToNeighbour), canConnectTo(level, neighbourPos));
    }
}