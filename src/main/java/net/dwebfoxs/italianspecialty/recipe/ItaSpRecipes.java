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

    public static void registerRecipes() {
        ItaliansSpecialty.LOGGER.info("Registering recipes for " + ItaliansSpecialty.MOD_ID);
    }
}
