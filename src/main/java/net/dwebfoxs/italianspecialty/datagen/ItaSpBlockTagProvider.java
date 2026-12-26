package net.dwebfoxs.italianspecialty.datagen;

import net.dwebfoxs.italianspecialty.block.ItaSpBlocks;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.tag.BlockTags;

import java.util.concurrent.CompletableFuture;

public class ItaSpBlockTagProvider extends FabricTagProvider.BlockTagProvider {
    public ItaSpBlockTagProvider(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected void configure(RegistryWrapper.WrapperLookup lookup) {
        getOrCreateTagBuilder(BlockTags.PICKAXE_MINEABLE)
                .add(ItaSpBlocks.SALT_ORE)
                .add(ItaSpBlocks.SALT_BLOCK)
                .add(ItaSpBlocks.SALT_LANTERN)
                .add(ItaSpBlocks.COOKING_POT)
                .add(ItaSpBlocks.WOOD_FIRED_OVEN)
                .add(ItaSpBlocks.FRYING_PAN);

        getOrCreateTagBuilder(BlockTags.NEEDS_STONE_TOOL)
                .add(ItaSpBlocks.SALT_ORE)
                .add(ItaSpBlocks.SALT_BLOCK)
                .add(ItaSpBlocks.SALT_LANTERN)
                .add(ItaSpBlocks.COOKING_POT)
                .add(ItaSpBlocks.WOOD_FIRED_OVEN)
                .add(ItaSpBlocks.FRYING_PAN);

        getOrCreateTagBuilder(BlockTags.LOGS_THAT_BURN)
                .add(ItaSpBlocks.OLIVE_LOG)
                .add(ItaSpBlocks.OLIVE_WOOD)
                .add(ItaSpBlocks.STRIPPED_OLIVE_LOG)
                .add(ItaSpBlocks.STRIPPED_OLIVE_WOOD);

        getOrCreateTagBuilder(BlockTags.AXE_MINEABLE)
                .add(ItaSpBlocks.CUTTING_BOARD);

        getOrCreateTagBuilder(BlockTags.PLANKS).add(ItaSpBlocks.OLIVE_PLANKS);
        getOrCreateTagBuilder(BlockTags.LEAVES).add(ItaSpBlocks.OLIVE_LEAVES);
        getOrCreateTagBuilder(BlockTags.HOE_MINEABLE).add(ItaSpBlocks.OLIVE_LEAVES);
    }
}
