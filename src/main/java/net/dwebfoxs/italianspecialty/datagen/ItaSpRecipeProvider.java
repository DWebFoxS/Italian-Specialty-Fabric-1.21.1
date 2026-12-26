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
import net.minecraft.recipe.RecipeSerializer;
import net.minecraft.recipe.SmokingRecipe;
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
        List<ItemConvertible> CHILLI_COOKABLE = List.of(ItaSpItems.CHILLI_PEPPER);
        List<ItemConvertible> HAM_COOKABLE = List.of(ItaSpItems.RAW_HAM);

        offerSmelting(exporter, SALT_SMELTABLE, RecipeCategory.MISC, ItaSpItems.SALT, 0.25f, 200, "salt");
        offerBlasting(exporter, SALT_SMELTABLE, RecipeCategory.MISC, ItaSpItems.SALT, 0.25f, 100, "salt");

        offerSmoking(exporter, CHILLI_COOKABLE, RecipeCategory.FOOD, ItaSpItems.DRIED_CHILLI_PEPPER, 0.25f, 200, "chilli_pepper");
        offerSmoking(exporter, HAM_COOKABLE, RecipeCategory.FOOD, ItaSpBlocks.COOKED_HAM, 0.50f, 200, "cooked_ham");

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
        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, ItaSpBlocks.SALT_LANTERN)
                .pattern(" S ")
                .pattern("SLS")
                .pattern(" B ")
                .input('S', ItaSpItems.SALT)
                .input('L', Blocks.GLOWSTONE)
                .input('B', Blocks.BIRCH_SLAB)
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

        ShapedRecipeJsonBuilder.create(RecipeCategory.TOOLS, ItaSpItems.ROLLING_PIN)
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
        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, ItaSpBlocks.COOKING_POT)
                .pattern("GGG")
                .pattern("IWI")
                .pattern("III")
                .input('I', Items.IRON_INGOT)
                .input('W', Items.WATER_BUCKET)
                .input('G', Blocks.GLASS)
                .criterion(hasItem(Items.IRON_INGOT), conditionsFromItem(Items.IRON_INGOT))
                .offerTo(exporter);
        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, ItaSpBlocks.WOOD_FIRED_OVEN)
                .pattern("BBB")
                .pattern("BLB")
                .pattern("BBB")
                .input('B', Blocks.BRICKS)
                .input('L', ItemTags.LOGS)
                .criterion(hasItem(Items.IRON_INGOT), conditionsFromItem(Items.IRON_INGOT))
                .offerTo(exporter);
        ShapedRecipeJsonBuilder.create(RecipeCategory.TOOLS, ItaSpItems.PIZZA_CUTTER)
                .pattern(" II")
                .pattern(" SI")
                .pattern("S  ")
                .input('S', Items.STICK)
                .input('I', Items.IRON_INGOT)
                .criterion(hasItem(Items.IRON_INGOT), conditionsFromItem(Items.IRON_INGOT))
                .offerTo(exporter);

        ShapedRecipeJsonBuilder.create(RecipeCategory.FOOD, ItaSpItems.SPICY_SALAMI)
                .pattern("SCP")
                .pattern(" G ")
                .pattern("   ")
                .input('S', ItaSpItems.SALT)
                .input('C', ItaSpItems.CHILLI_POWDER)
                .input('P', Items.PORKCHOP)
                .input('G', ItaSpItems.GUT)
                .criterion(hasItem(ItaSpItems.GUT), conditionsFromItem(ItaSpItems.GUT))
                .offerTo(exporter);

        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, ItaSpBlocks.FRYING_PAN)
                .pattern(" II")
                .pattern("CII")
                .pattern("SC ")
                .input('S', Items.STICK)
                .input('C', Items.COPPER_INGOT)
                .input('I', Items.IRON_INGOT)
                .criterion(hasItem(Items.IRON_INGOT), conditionsFromItem(Items.IRON_INGOT))
                .offerTo(exporter);

        ShapelessRecipeJsonBuilder.create(RecipeCategory.FOOD, ItaSpItems.TUNA_CAN)
                .input(Items.IRON_INGOT)
                .input(ItaSpItems.SALT)
                .input(ItaSpItems.RAW_TUNA_FILLET)
                .input(ItaSpBlocks.OLIVE_OIL_BOTTLE)
                .criterion(hasItem(ItaSpItems.RAW_TUNA_FILLET), conditionsFromItem(ItaSpItems.RAW_TUNA_FILLET))
                .offerTo(exporter);

        createKnifeRecipe(exporter, RecipeCategory.TOOLS, ItaSpItems.IRON_KNIFE, Items.IRON_INGOT);
        createKnifeRecipe(exporter, RecipeCategory.TOOLS, ItaSpItems.DIAMOND_KNIFE, Items.DIAMOND);
        createKnifeRecipe(exporter, RecipeCategory.TOOLS, ItaSpItems.GOLDEN_KNIFE, Items.GOLD_INGOT);
        offerNetheriteUpgradeRecipe(exporter, ItaSpItems.DIAMOND_KNIFE, RecipeCategory.TOOLS, ItaSpItems.NETHERITE_KNIFE);

        offer2x2CompactingRecipe(exporter, RecipeCategory.MISC, ItaSpItems.WHEAT_GRAINS, Items.WHEAT);
        offerStonecuttingRecipe(exporter, RecipeCategory.MISC, ItaSpItems.WHEAT_FLOUR, ItaSpItems.WHEAT_GRAINS);
    }

    public static void createKnifeRecipe(RecipeExporter exporter, RecipeCategory category, ItemConvertible output, ItemConvertible input) {
        ShapedRecipeJsonBuilder.create(category, output, 1)
                .input('#', Items.STICK)
                .input('M', input)
                .pattern(" M ")
                .pattern("#  ")
                .criterion(hasItem(input), conditionsFromItem(input))
                .offerTo(exporter);
    }

    public static void offerSmoking(RecipeExporter exporter, List<ItemConvertible> inputs, RecipeCategory category, ItemConvertible output, float experience, int cookingTime, String group) {
        offerMultipleOptions(exporter, RecipeSerializer.SMOKING, SmokingRecipe::new, inputs, category, output, experience, cookingTime, group, "_from_smoking");
    }
}
