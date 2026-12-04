package net.dwebfoxs.italianspecialty.datagen;

import net.dwebfoxs.italianspecialty.block.ItaSpBlocks;
import net.dwebfoxs.italianspecialty.item.ItaSpItems;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.data.server.recipe.RecipeExporter;
import net.minecraft.data.server.recipe.ShapedRecipeJsonBuilder;
import net.minecraft.item.ItemConvertible;
import net.minecraft.recipe.book.RecipeCategory;
import net.minecraft.registry.RegistryWrapper;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public class ItaSpRecipeProvider extends FabricRecipeProvider {
    public ItaSpRecipeProvider(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    public void generate(RecipeExporter exporter) {
        List<ItemConvertible> SALT_SMELTABLE = List.of(ItaSpBlocks.SALT_ORE);

        offerSmelting(exporter, SALT_SMELTABLE, RecipeCategory.MISC, ItaSpItems.SALT, 0.25f, 200, "salt");
        offerBlasting(exporter, SALT_SMELTABLE, RecipeCategory.MISC, ItaSpItems.SALT, 0.25f, 100, "salt");

        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, ItaSpBlocks.SALT_BLOCK)
                .pattern("SSS")
                .pattern("SSS")
                .pattern("SSS")
                .input('S', ItaSpItems.SALT)
                .criterion(hasItem(ItaSpItems.SALT), conditionsFromItem(ItaSpItems.SALT))
                .offerTo(exporter);
    }
}
