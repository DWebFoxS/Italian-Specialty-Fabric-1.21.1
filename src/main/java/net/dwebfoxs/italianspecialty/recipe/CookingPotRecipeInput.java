package net.dwebfoxs.italianspecialty.recipe;

import net.minecraft.item.ItemStack;
import net.minecraft.recipe.input.RecipeInput;

import java.util.List;

public record CookingPotRecipeInput(List<ItemStack> ingredients, ItemStack extra) implements RecipeInput {

    @Override
    public ItemStack getStackInSlot(int slot) {
        return slot < ingredients.size() ? ingredients.get(slot) : extra;
    }

    @Override
    public int getSize() {
        return ingredients.size() + 1;
    }
}
