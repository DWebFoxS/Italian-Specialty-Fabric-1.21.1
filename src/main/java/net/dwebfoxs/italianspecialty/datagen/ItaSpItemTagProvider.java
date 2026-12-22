package net.dwebfoxs.italianspecialty.datagen;

import net.dwebfoxs.italianspecialty.block.ItaSpBlocks;
import net.dwebfoxs.italianspecialty.item.ItaSpItems;
import net.dwebfoxs.italianspecialty.util.ItaSpTags;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.tag.ItemTags;

import java.util.concurrent.CompletableFuture;

public class ItaSpItemTagProvider extends FabricTagProvider.ItemTagProvider {
    public ItaSpItemTagProvider(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> completableFuture) {
        super(output, completableFuture);
    }

    @Override
    protected void configure(RegistryWrapper.WrapperLookup lookup) {
        getOrCreateTagBuilder(ItemTags.LOGS_THAT_BURN)
                .add(ItaSpBlocks.OLIVE_LOG.asItem())
                .add(ItaSpBlocks.OLIVE_WOOD.asItem())
                .add(ItaSpBlocks.STRIPPED_OLIVE_LOG.asItem())
                .add(ItaSpBlocks.STRIPPED_OLIVE_WOOD.asItem());

        getOrCreateTagBuilder(ItemTags.PLANKS)
                .add(ItaSpBlocks.OLIVE_PLANKS.asItem());

        getOrCreateTagBuilder(ItaSpTags.Items.TRANSFORMABLE_BLOCKS_TO_PLANKS)
                .add(ItaSpBlocks.OLIVE_LOG.asItem())
                .add(ItaSpBlocks.OLIVE_WOOD.asItem())
                .add(ItaSpBlocks.STRIPPED_OLIVE_LOG.asItem())
                .add(ItaSpBlocks.STRIPPED_OLIVE_WOOD.asItem());

        getOrCreateTagBuilder(ItaSpTags.Items.KNIVES)
                .add(ItaSpItems.IRON_KNIFE)
                .add(ItaSpItems.GOLDEN_KNIFE)
                .add(ItaSpItems.DIAMOND_KNIFE)
                .add(ItaSpItems.NETHERITE_KNIFE);

        getOrCreateTagBuilder(ItemTags.DURABILITY_ENCHANTABLE)
                .addTag(ItaSpTags.Items.KNIVES);
        getOrCreateTagBuilder(ItemTags.FIRE_ASPECT_ENCHANTABLE)
                .addTag(ItaSpTags.Items.KNIVES);
    }
}
