package dev.cleanvillage.fabric;

import dev.cleanvillage.registry.ModContent;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.blockrenderlayer.v1.BlockRenderLayerMap;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.world.level.block.Block;

/**
 * Client entry point: Minecraft 1.21.1 picks a block's render layer from code, not from its textures.
 * Dirt overlays, grime, mold and cobwebs have see-through pixels (cutout); the fogged pane is translucent.
 */
public final class CleanVillageFabricClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        BlockRenderLayerMap map = BlockRenderLayerMap.INSTANCE;
        map.putBlocks(RenderType.cutout(), ModContent.GRIME, ModContent.MOLD, ModContent.DUSTY_COBWEB, ModContent.FAMILY_PORTRAIT);
        for (Block dirty : ModContent.DIRTY_BY_NAME.values()) {
            map.putBlock(dirty, dirty == ModContent.DIRTY_OF.get(net.minecraft.world.level.block.Blocks.GLASS_PANE)
                    ? RenderType.translucent() : RenderType.cutout());
        }
    }
}
