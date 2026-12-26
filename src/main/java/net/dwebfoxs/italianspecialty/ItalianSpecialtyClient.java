package net.dwebfoxs.italianspecialty;

import net.dwebfoxs.italianspecialty.block.ItaSpBlocks;
import net.dwebfoxs.italianspecialty.block.entity.ItaSpBlockEntities;
import net.dwebfoxs.italianspecialty.block.entity.renderer.CookingPotBlockRenderer;
import net.dwebfoxs.italianspecialty.block.entity.renderer.CuttingBoardBlockRenderer;
import net.dwebfoxs.italianspecialty.block.entity.renderer.FryingPanBlockRenderer;
import net.dwebfoxs.italianspecialty.block.entity.renderer.RawPizzaBlockRenderer;
import net.dwebfoxs.italianspecialty.entity.ItaSpEntities;
import net.dwebfoxs.italianspecialty.entity.client.TunaModel;
import net.dwebfoxs.italianspecialty.entity.client.TunaRenderer;
import net.dwebfoxs.italianspecialty.item.ItaSpItems;
import net.dwebfoxs.italianspecialty.particle.BleedingParticle;
import net.dwebfoxs.italianspecialty.particle.ItaSpParticles;
import net.dwebfoxs.italianspecialty.screen.ItaSpScreenHandlers;
import net.dwebfoxs.italianspecialty.screen.custom.CookingPotScreen;
import net.dwebfoxs.italianspecialty.screen.custom.RawPizzaScreen;
import net.dwebfoxs.italianspecialty.screen.custom.WoodFiredOvenScreen;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.blockrenderlayer.v1.BlockRenderLayerMap;
import net.fabricmc.fabric.api.client.particle.v1.ParticleFactoryRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.minecraft.client.gui.screen.ingame.HandledScreens;
import net.minecraft.client.item.ModelPredicateProviderRegistry;
import net.minecraft.client.particle.ParticleFactory;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.block.entity.BlockEntityRendererFactories;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.ContainerComponent;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Identifier;

public class ItalianSpecialtyClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        BlockRenderLayerMap.INSTANCE.putBlock(ItaSpBlocks.TOMATO_CROP, RenderLayer.getCutout());
        BlockRenderLayerMap.INSTANCE.putBlock(ItaSpBlocks.CHILLI_PEPPER_CROP, RenderLayer.getCutout());
        BlockRenderLayerMap.INSTANCE.putBlock(ItaSpBlocks.BASIL_CROP, RenderLayer.getCutout());
        BlockRenderLayerMap.INSTANCE.putBlock(ItaSpBlocks.ONION_CROP, RenderLayer.getCutout());

        BlockRenderLayerMap.INSTANCE.putBlock(ItaSpBlocks.WILD_BASIL, RenderLayer.getCutout());
        BlockRenderLayerMap.INSTANCE.putBlock(ItaSpBlocks.WILD_TOMATO, RenderLayer.getCutout());
        BlockRenderLayerMap.INSTANCE.putBlock(ItaSpBlocks.OLIVE_SAPLING, RenderLayer.getCutout());
        BlockRenderLayerMap.INSTANCE.putBlock(ItaSpBlocks.OLIVE_OIL_BOTTLE, RenderLayer.getTranslucent());
        BlockRenderLayerMap.INSTANCE.putBlock(ItaSpBlocks.RAW_PIZZA_DOUGH, RenderLayer.getCutout());
        BlockRenderLayerMap.INSTANCE.putBlock(ItaSpBlocks.RAW_PIZZA, RenderLayer.getCutout());
        BlockRenderLayerMap.INSTANCE.putBlock(ItaSpBlocks.MARGHERITA, RenderLayer.getCutout());
        BlockRenderLayerMap.INSTANCE.putBlock(ItaSpBlocks.DIAVOLA, RenderLayer.getCutout());
        BlockRenderLayerMap.INSTANCE.putBlock(ItaSpBlocks.COOKED_HAM_MUSHROOMS, RenderLayer.getCutout());
        BlockRenderLayerMap.INSTANCE.putBlock(ItaSpBlocks.TUNA_AND_ONION, RenderLayer.getCutout());

        BlockRenderLayerMap.INSTANCE.putBlock(ItaSpBlocks.COOKING_POT, RenderLayer.getCutout());
        BlockRenderLayerMap.INSTANCE.putBlock(ItaSpBlocks.FRYING_PAN, RenderLayer.getCutout());

        HandledScreens.register(ItaSpScreenHandlers.COOKING_POT_SCREEN_HANDLER, CookingPotScreen::new);
        HandledScreens.register(ItaSpScreenHandlers.RAW_PIZZA_SCREEN_HANDLER, RawPizzaScreen::new);
        HandledScreens.register(ItaSpScreenHandlers.WOOD_FIRED_OVEN_SCREEN_HANDLER, WoodFiredOvenScreen::new);

        BlockEntityRendererFactories.register(ItaSpBlockEntities.COOKING_POT_BE, CookingPotBlockRenderer::new);
        BlockEntityRendererFactories.register(ItaSpBlockEntities.CUTTING_BOARD_BE, CuttingBoardBlockRenderer::new);
        BlockEntityRendererFactories.register(ItaSpBlockEntities.RAW_PIZZA_BE, RawPizzaBlockRenderer::new);
        BlockEntityRendererFactories.register(ItaSpBlockEntities.FRYING_PAN_BE, FryingPanBlockRenderer::new);

        ModelPredicateProviderRegistry.register(ItaSpBlocks.RAW_PIZZA.asItem(),
                Identifier.of(ItaliansSpecialty.MOD_ID, "sauce"),
                (stack, world, entity, seed) -> {
                    ContainerComponent container = stack.getOrDefault(DataComponentTypes.CONTAINER, ContainerComponent.DEFAULT);
                    for (ItemStack content : container.iterateNonEmpty()) {
                        if (content.isOf(ItaSpItems.TOMATO_SAUCE)) return 1f;
                    }
                    return 0f;
                });

        ParticleFactoryRegistry.getInstance().register(ItaSpParticles.BLEEDING_PARTICLE, BleedingParticle.Factory::new);

        EntityModelLayerRegistry.registerModelLayer(TunaModel.TUNA, TunaModel::getTexturedModelData);
        EntityRendererRegistry.register(ItaSpEntities.TUNA, TunaRenderer::new);
    }
}
