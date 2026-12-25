package net.dwebfoxs.italianspecialty.recipe;

import net.dwebfoxs.italianspecialty.ItaliansSpecialty;
import net.minecraft.recipe.RecipeSerializer;
import net.minecraft.recipe.RecipeType;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ItaSpRecipes {
    public static final RecipeSerializer<CookingPotRecipe> COOKING_POT_SERIALIZER = Registry.register(
            Registries.RECIPE_SERIALIZER, Identifier.of(ItaliansSpecialty.MOD_ID, "cooking_pot"),
                new CookingPotRecipe.Serializer());
    public static final RecipeType<CookingPotRecipe> COOKING_POT_TYPE = Registry.register(
            Registries.RECIPE_TYPE, Identifier.of(ItaliansSpecialty.MOD_ID, "cooking_pot"), new RecipeType<CookingPotRecipe>() {
                @Override
                public String toString() {
                    return "cooking_pot";
                }
            });

    public static final RecipeSerializer<CuttingRecipe> CUTTING_SERIALIZER = Registry.register(
            Registries.RECIPE_SERIALIZER, Identifier.of(ItaliansSpecialty.MOD_ID, "cutting"),
                new CuttingRecipe.Serializer());
    public static final RecipeType<CuttingRecipe> CUTTING_TYPE = Registry.register(
            Registries.RECIPE_TYPE,
            Identifier.of(ItaliansSpecialty.MOD_ID, "cutting"),
            new RecipeType<>() {
                @Override
                public String toString() {
                    return "cutting";
                }
            });

    public static final RecipeSerializer<WoodFiredOvenRecipe> WOOD_FIRED_OVEN_SERIALIZER = Registry.register(
            Registries.RECIPE_SERIALIZER, Identifier.of(ItaliansSpecialty.MOD_ID, "wood_fired_oven"),
                new WoodFiredOvenRecipe.Serializer());
    public static final RecipeType<WoodFiredOvenRecipe> WOOD_FIRED_OVEN_TYPE = Registry.register(
            Registries.RECIPE_TYPE,
            Identifier.of(ItaliansSpecialty.MOD_ID, "wood_fired_oven"),
            new RecipeType<>() {
                @Override
                public String toString() {
                    return "wood_fired_oven";
                }
            });

    public static final RecipeSerializer<FryingPanRecipe> FRYING_PAN_SERIALIZER = Registry.register(
            Registries.RECIPE_SERIALIZER, Identifier.of(ItaliansSpecialty.MOD_ID, "frying_pan"),
                new FryingPanRecipe.Serializer());
    public static final RecipeType<FryingPanRecipe> FRYING_PAN_TYPE = Registry.register(
            Registries.RECIPE_TYPE,
            Identifier.of(ItaliansSpecialty.MOD_ID, "frying_pan"),
            new RecipeType<>() {
                @Override
                public String toString() {
                    return "frying_pan";
                }
            });

    public static void registerRecipes() {
        ItaliansSpecialty.LOGGER.info("Registering recipes for " + ItaliansSpecialty.MOD_ID);
    }
}
