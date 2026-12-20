package smartsort.blockentity;

import java.util.*;

import net.minecraft.core.Direction;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.ChestBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.entity.ChestBlockEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.Container;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.properties.ChestType;
import smartsort.SmartSort;
import smartsort.block.SortingChestBlock;
import smartsort.block.SortingPipeBlock;
import smartsort.registry.ModBlockEntities;

public class SortingChestBlockEntity extends ChestBlockEntity {

    public SortingChestBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.SORTING_CHEST, pos, state);
    }

    private final int sortInterval = 10;

    public static void serverTick(Level level, BlockPos pos, BlockState state, SortingChestBlockEntity be) {
        if (level.getGameTime() % be.sortInterval != 0) return;

        be.trySort(level, pos);
    }

    private void exploreNeighbors(Level level, BlockPos pos, Queue<BlockPos> queue, Set<BlockPos> visited, List<Container> result ) {
        for (Direction dir : Direction.values()) {
            BlockPos neighborPos = pos.relative(dir);

            if(!visited.add(neighborPos)) continue;

            if (level.getBlockState(neighborPos).getBlock() instanceof SortingPipeBlock) {
                queue.add(neighborPos);
            }
            else {
                BlockState state = level.getBlockState(neighborPos);

                if (state.getBlock() instanceof ChestBlock chestBlock
                        && !(state.getBlock() instanceof SortingChestBlock)) {

                    if (state.getValue(ChestBlock.TYPE) != ChestType.SINGLE) {
                        BlockPos otherPos = neighborPos.relative(ChestBlock.getConnectedDirection(state));
                        if (level.getBlockState(otherPos).getBlock() instanceof SortingChestBlock) {
                            continue;
                        }
                    }

                    Container container = ChestBlock.getContainer(chestBlock, state, level, neighborPos, true);
                    if (container != null) result.add(container);
                }
            }
        }
    }

    private List<Container> findNetworkChests(Level level, BlockPos start) {
        List<Container> result = new ArrayList<>();
        Queue<BlockPos> queue = new ArrayDeque<>();
        Set<BlockPos> visited = new HashSet<>();

        visited.add(start);
        exploreNeighbors(level, start, queue, visited, result);

        while(!queue.isEmpty()) {
            BlockPos current = queue.poll();
            exploreNeighbors(level, current, queue, visited, result);
        }

        return result;
    }

    private boolean containsItem(Container container, ItemStack stack) {
        for (int i = 0; i < container.getContainerSize(); i++) {
            if (ItemStack.isSameItemSameComponents(container.getItem(i), stack)) {
                return true;
            }
        }
        return false;
    }

    private ItemStack insertInto(Container target, ItemStack stack) {
        // 1. compléter les stacks existants du même item
        for (int i = 0; i < target.getContainerSize() && !stack.isEmpty(); i++) {
            ItemStack existing = target.getItem(i);
            if (ItemStack.isSameItemSameComponents(existing, stack)) {
                int space = existing.getMaxStackSize() - existing.getCount();
                int moved = Math.min(space, stack.getCount());
                if (moved > 0) {
                    existing.grow(moved);
                    stack.shrink(moved);
                }
            }
        }
        // 2. utiliser les slots vides
        for (int i = 0; i < target.getContainerSize() && !stack.isEmpty(); i++) {
            if (target.getItem(i).isEmpty()) {
                target.setItem(i, stack.copy());
                stack.setCount(0);
            }
        }
        return stack;
    }

    private void trySort(Level level, BlockPos pos) {
        List<Container> chests = findNetworkChests(level, pos);

        for (int slot = 0; slot < getContainerSize(); slot++) {
            ItemStack stack = getItem(slot);
            if (stack.isEmpty()) continue;

            for (Container chest : chests) {
                if (containsItem(chest, stack)) {
                    insertInto(chest, stack);
                    chest.setChanged();
                    if (stack.isEmpty()) break;
                }
            }
        }
        setChanged();
    }
}