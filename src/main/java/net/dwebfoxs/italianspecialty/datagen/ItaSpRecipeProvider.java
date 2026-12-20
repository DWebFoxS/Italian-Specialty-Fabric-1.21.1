package net.dwebfoxs.italianspecialty.datagen;

import net.dwebfoxs.italianspecialty.block.ItaSpBlocks;
import net.dwebfoxs.italianspecialty.item.ItaSpItems;
import net.dwebfoxs.italianspecialty.util.ItaSpTags;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.block.Blocks;
import net.minecraft.data.server.recipe.RecipeExporter;
import net.minecraft.data.server.recipe.ShapedRecipeJsonBuilder;
import net.minecraft.data.server.recipe.ShapelessRecipeJsonBuilder;
import net.minecraft.item.ItemConvertible;
import net.minecraft.item.Items;
import net.minecraft.recipe.book.RecipeCategory;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.tag.ItemTags;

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

        offerPlanksRecipe(exporter, ItaSpBlocks.OLIVE_PLANKS, ItaSpTags.Items.TRANSFORMABLE_BLOCKS_TO_PLANKS, 4);
        offerBarkBlockRecipe(exporter, ItaSpBlocks.OLIVE_WOOD, ItaSpBlocks.OLIVE_LOG);
        offerBarkBlockRecipe(exporter, ItaSpBlocks.STRIPPED_OLIVE_WOOD, ItaSpBlocks.STRIPPED_OLIVE_LOG);

        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, ItaSpBlocks.SALT_BLOCK)
                .pattern("SSS")
                .pattern("SSS")
                .pattern("SSS")
                .input('S', ItaSpItems.SALT)
                .criterion(hasItem(ItaSpItems.SALT), conditionsFromItem(ItaSpItems.SALT))
                .offerTo(exporter);

        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, ItaSpBlocks.OLIVE_OIL_BOTTLE)
                .pattern("OO ")
                .pattern("OB ")
                .pattern("   ")
                .input('O', ItaSpItems.OLIVES)
                .input('B', Items.GLASS_BOTTLE)
                .criterion(hasItem(ItaSpItems.OLIVES), conditionsFromItem(ItaSpItems.OLIVES))
                .offerTo(exporter);

        ShapelessRecipeJsonBuilder.create(RecipeCategory.MISC, ItaSpItems.BOTTLED_RENNET, 4)
                .input(ItaSpBlocks.DRIED_ABOMASUM)
                .input(Items.GLASS_BOTTLE, 4)
                .criterion(hasItem(ItaSpBlocks.DRIED_ABOMASUM), conditionsFromItem(ItaSpBlocks.DRIED_ABOMASUM))
                .offerTo(exporter);

        ShapelessRecipeJsonBuilder.create(RecipeCategory.MISC, ItaSpItems.TOMATO_SEEDS, 4)
                .input(ItaSpItems.TOMATO)
                .criterion(hasItem(ItaSpItems.TOMATO), conditionsFromItem(ItaSpItems.TOMATO))
                .offerTo(exporter);

        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, ItaSpItems.ROLLING_PIN)
                .pattern("  S")
                .pattern(" F ")
                .pattern("S  ")
                .input('S', Items.STICK)
                .input('F', Blocks.OAK_FENCE)
                .criterion(hasItem(Items.STICK), conditionsFromItem(Items.STICK))
                .offerTo(exporter);

        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, ItaSpBlocks.RAW_PIZZA_DOUGH)
                .pattern("FFS")
                .pattern("YW ")
                .pattern("   ")
                .input('S', ItaSpItems.SALT)
                .input('F', ItaSpItems.WHEAT_FLOUR)
                .input('Y', ItaSpItems.YEAST_CUBE)
                .input('W', Items.WATER_BUCKET)
                .criterion(hasItem(ItaSpItems.YEAST_CUBE), conditionsFromItem(ItaSpItems.YEAST_CUBE))
                .offerTo(exporter);

        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, ItaSpItems.MOZZARELLA, 4)
                .pattern(" B ")
                .pattern(" C ")
                .pattern("   ")
                .input('B', ItaSpItems.CURD_BUCKET)
                .input('C', Blocks.WHITE_CARPET)
                .criterion(hasItem(ItaSpItems.CURD_BUCKET), conditionsFromItem(ItaSpItems.CURD_BUCKET))
                .offerTo(exporter);

        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, ItaSpBlocks.CUTTING_BOARD)
                .pattern("   ")
                .pattern("PPS")
                .pattern("PP ")
                .input('S', Items.STICK)
                .input('P', ItemTags.PLANKS)
                .criterion(hasItem(Items.STICK), conditionsFromTag(ItemTags.PLANKS))
                .offerTo(exporter);

        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, ItaSpItems.IRON_KNIFE)
                .pattern("   ")
                .pattern(" I ")
                .pattern("S  ")
                .input('S', Items.STICK)
                .input('I', Items.IRON_INGOT)
                .criterion(hasItem(Items.IRON_INGOT), conditionsFromItem(Items.IRON_INGOT))
                .offerTo(exporter);
        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, ItaSpItems.PIZZA_CUTTER)
                .pattern(" II")
                .pattern(" SI")
                .pattern("S  ")
                .input('S', Items.STICK)
                .input('I', Items.IRON_INGOT)
                .criterion(hasItem(Items.IRON_INGOT), conditionsFromItem(Items.IRON_INGOT))
                .offerTo(exporter);

        offer2x2CompactingRecipe(exporter, RecipeCategory.MISC, ItaSpItems.WHEAT_GRAINS, Items.WHEAT);
        offerStonecuttingRecipe(exporter, RecipeCategory.MISC, ItaSpItems.WHEAT_FLOUR, ItaSpItems.WHEAT_GRAINS);
    }
}
