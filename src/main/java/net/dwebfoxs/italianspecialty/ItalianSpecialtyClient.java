package net.dwebfoxs.italianspecialty;

import net.dwebfoxs.italianspecialty.block.ItaSpBlocks;
import net.dwebfoxs.italianspecialty.screen.ItaSpScreenHandlers;
import net.dwebfoxs.italianspecialty.screen.custom.CookingPotScreen;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.blockrenderlayer.v1.BlockRenderLayerMap;
import net.minecraft.client.gui.screen.ingame.HandledScreens;
import net.minecraft.client.render.RenderLayer;

public class ItalianSpecialtyClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        BlockRenderLayerMap.INSTANCE.putBlock(ItaSpBlocks.TOMATO_CROP, RenderLayer.getCutout());
        BlockRenderLayerMap.INSTANCE.putBlock(ItaSpBlocks.CHILLI_PEPPER_CROP, RenderLayer.getCutout());
        BlockRenderLayerMap.INSTANCE.putBlock(ItaSpBlocks.BASIL_CROP, RenderLayer.getCutout());
        BlockRenderLayerMap.INSTANCE.putBlock(ItaSpBlocks.COOKING_POT, RenderLayer.getCutout());

        HandledScreens.register(ItaSpScreenHandlers.COOKING_POT_SCREEN_HANDLER, CookingPotScreen::new);
    }
}
