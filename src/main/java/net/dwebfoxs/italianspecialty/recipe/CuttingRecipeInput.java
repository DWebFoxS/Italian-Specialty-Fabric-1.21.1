package net.dwebfoxs.italianspecialty.recipe;

import net.minecraft.item.ItemStack;
import net.minecraft.recipe.input.RecipeInput;

public record CuttingRecipeInput(ItemStack stack) implements RecipeInput {

    @Override
    public ItemStack getStackInSlot(int slot) {
        return stack;
    }

    @Override
    public int getSize() {
        return 1;
    }
}
