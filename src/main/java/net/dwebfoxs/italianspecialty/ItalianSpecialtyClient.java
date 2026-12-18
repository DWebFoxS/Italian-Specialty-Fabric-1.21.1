package net.dwebfoxs.italianspecialty;

import net.dwebfoxs.italianspecialty.block.ItaSpBlocks;
import net.dwebfoxs.italianspecialty.block.entity.ItaSpBlockEntities;
import net.dwebfoxs.italianspecialty.block.entity.renderer.CookingPotBlockRenderer;
import net.dwebfoxs.italianspecialty.block.entity.renderer.CuttingBoardBlockRenderer;
import net.dwebfoxs.italianspecialty.screen.ItaSpScreenHandlers;
import net.dwebfoxs.italianspecialty.screen.custom.CookingPotScreen;
import net.dwebfoxs.italianspecialty.screen.custom.RawPizzaBaseScreen;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.blockrenderlayer.v1.BlockRenderLayerMap;
import net.minecraft.client.gui.screen.ingame.HandledScreens;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.block.entity.BlockEntityRendererFactories;

public class ItalianSpecialtyClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        BlockRenderLayerMap.INSTANCE.putBlock(ItaSpBlocks.TOMATO_CROP, RenderLayer.getCutout());
        BlockRenderLayerMap.INSTANCE.putBlock(ItaSpBlocks.CHILLI_PEPPER_CROP, RenderLayer.getCutout());

        BlockRenderLayerMap.INSTANCE.putBlock(ItaSpBlocks.BASIL_CROP, RenderLayer.getCutout());
        BlockRenderLayerMap.INSTANCE.putBlock(ItaSpBlocks.WILD_BASIL, RenderLayer.getCutout());
        BlockRenderLayerMap.INSTANCE.putBlock(ItaSpBlocks.OLIVE_SAPLING, RenderLayer.getCutout());
        BlockRenderLayerMap.INSTANCE.putBlock(ItaSpBlocks.OLIVE_OIL_BOTTLE, RenderLayer.getTranslucent());
        BlockRenderLayerMap.INSTANCE.putBlock(ItaSpBlocks.RAW_PIZZA_DOUGH, RenderLayer.getCutout());
        BlockRenderLayerMap.INSTANCE.putBlock(ItaSpBlocks.RAW_PIZZA_BASE, RenderLayer.getCutout());

        BlockRenderLayerMap.INSTANCE.putBlock(ItaSpBlocks.COOKING_POT, RenderLayer.getCutout());

        HandledScreens.register(ItaSpScreenHandlers.COOKING_POT_SCREEN_HANDLER, CookingPotScreen::new);
        HandledScreens.register(ItaSpScreenHandlers.RAW_PIZZA_BASE_SCREEN_HANDLER, RawPizzaBaseScreen::new);

        BlockEntityRendererFactories.register(ItaSpBlockEntities.COOKING_POT_BE, CookingPotBlockRenderer::new);
        BlockEntityRendererFactories.register(ItaSpBlockEntities.CUTTING_BOARD_BE, CuttingBoardBlockRenderer::new);
    }
}
