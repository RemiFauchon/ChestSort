package smartsort.registry;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;

import smartsort.SmartSort;

public class ModItems {

    private static final ResourceKey<Item> SORTING_CHEST_KEY =
            ResourceKey.create(Registries.ITEM, SmartSort.id("sorting_chest"));

    public static final Item SORTING_CHEST = Registry.register(
            BuiltInRegistries.ITEM,
            SORTING_CHEST_KEY,
            new BlockItem(
                    ModBlocks.SORTING_CHEST,
                    new Item.Properties().setId(SORTING_CHEST_KEY).useBlockDescriptionPrefix()
            )
    );

    private static final ResourceKey<Item> SORTING_PIPE_KEY =
            ResourceKey.create(Registries.ITEM, SmartSort.id("sorting_pipe"));

    public static final Item SORTING_PIPE = Registry.register(
            BuiltInRegistries.ITEM,
            SORTING_PIPE_KEY,
            new BlockItem(
                    ModBlocks.SORTING_PIPE,
                    new Item.Properties().setId(SORTING_PIPE_KEY).useBlockDescriptionPrefix()
            )
    );

    public static void register() {
        SmartSort.LOGGER.info("Registering items for " + SmartSort.MOD_ID);
    }
}