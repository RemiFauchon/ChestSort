package smartsort.registry;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder;

import smartsort.SmartSort;
import smartsort.blockentity.SortingChestBlockEntity;

public class ModBlockEntities {

    public static final BlockEntityType<SortingChestBlockEntity> SORTING_CHEST =
            Registry.register(
                    BuiltInRegistries.BLOCK_ENTITY_TYPE,
                    SmartSort.id("sorting_chest"),
                    FabricBlockEntityTypeBuilder.create(
                            SortingChestBlockEntity::new,
                            ModBlocks.SORTING_CHEST
                    ).build()
            );

    public static void register() {
        SmartSort.LOGGER.info("Registering block entities for " + SmartSort.MOD_ID);
    }
}