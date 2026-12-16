package smartsort.client;

import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderers;
import net.minecraft.client.renderer.blockentity.ChestRenderer;
import smartsort.registry.ModBlockEntities;

public class SmartSortClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		// This entrypoint is suitable for setting up client-specific logic, such as rendering.

		BlockEntityRenderers.register(ModBlockEntities.SORTING_CHEST, ChestRenderer::new);
	}
}