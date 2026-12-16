
package smartsort.registry;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.Registry;
import net.minecraft.sounds.SoundEvents;

import smartsort.SmartSort;
import smartsort.block.SortingChestBlock;

public class ModBlocks {

    private static final ResourceKey<Block> SORTING_CHEST_KEY =
            ResourceKey.create(Registries.BLOCK, SmartSort.id("sorting_chest"));

    public static final Block SORTING_CHEST = Registry.register(
            BuiltInRegistries.BLOCK,
            SORTING_CHEST_KEY,
            new SortingChestBlock(
                    () -> ModBlockEntities.SORTING_CHEST,
                    SoundEvents.CHEST_OPEN,
                    SoundEvents.CHEST_CLOSE,
                    BlockBehaviour.Properties.ofFullCopy(Blocks.CHEST).setId(SORTING_CHEST_KEY)
            )
    );

    public static void register() {
        SmartSort.LOGGER.info("Registering blocks for " + SmartSort.MOD_ID);
    }
}