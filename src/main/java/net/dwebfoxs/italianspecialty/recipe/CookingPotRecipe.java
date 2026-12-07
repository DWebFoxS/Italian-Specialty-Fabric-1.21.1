package net.dwebfoxs.italianspecialty.recipe;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.item.ItemStack;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.recipe.Ingredient;
import net.minecraft.recipe.Recipe;
import net.minecraft.recipe.RecipeSerializer;
import net.minecraft.recipe.RecipeType;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.util.collection.DefaultedList;
import net.minecraft.world.World;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public record CookingPotRecipe(List<Ingredient> ingredients, Optional<Ingredient> container, ItemStack output)
        implements Recipe<CookingPotRecipeInput> {

    @Override
    public DefaultedList<Ingredient> getIngredients() {
        DefaultedList<Ingredient> list = DefaultedList.of();
        list.addAll(ingredients);
        container.ifPresent(list::add);
        return list;
    }

    @Override
    public boolean matches(CookingPotRecipeInput input, World world) {
        if (world.isClient()) return false;

        if (container.isPresent() && !container.get().test(input.extra())) return false;

        List<ItemStack> available = new ArrayList<>();
        for (ItemStack stack : input.ingredients()) {
            if (!stack.isEmpty()) available.add(stack);
        }
        if (available.size() != ingredients.size()) return false;

        boolean[] used = new boolean[available.size()];
        for (Ingredient ingredient : ingredients) {
            boolean found = false;
            for (int i = 0; i < available.size(); i++) {
                if (!used[i] && ingredient.test(available.get(i))) {
                    used[i] = true;
                    found = true;
                    break;
                }
            }
            if (!found) return false;
        }
        return true;
    }

    @Override
    public ItemStack craft(CookingPotRecipeInput input, RegistryWrapper.WrapperLookup lookup) {
        return output.copy();
    }

    @Override
    public boolean fits(int width, int height) {
        return true;
    }

    @Override
    public ItemStack getResult(RegistryWrapper.WrapperLookup registriesLookup) {
        return output;
    }

    @Override
    public RecipeSerializer<?> getSerializer() {
        return ItaSpRecipes.COOKING_POT_SERIALIZER;
    }

    @Override
    public RecipeType<?> getType() {
        return ItaSpRecipes.COOKING_POT_TYPE;
    }

    public static class Serializer implements RecipeSerializer<CookingPotRecipe> {
        public static final MapCodec<CookingPotRecipe> CODEC = RecordCodecBuilder.mapCodec(inst -> inst.group(
                Ingredient.DISALLOW_EMPTY_CODEC.listOf().fieldOf("ingredients").forGetter(CookingPotRecipe::ingredients),
                Ingredient.DISALLOW_EMPTY_CODEC.optionalFieldOf("container").forGetter(CookingPotRecipe::container),
                ItemStack.CODEC.fieldOf("result").forGetter(CookingPotRecipe::output)
        ).apply(inst, CookingPotRecipe::new));

        public static final PacketCodec<RegistryByteBuf, CookingPotRecipe> STREAM_CODEC = PacketCodec.tuple(
                Ingredient.PACKET_CODEC.collect(PacketCodecs.toList()), CookingPotRecipe::ingredients,
                PacketCodecs.optional(Ingredient.PACKET_CODEC), CookingPotRecipe::container,
                ItemStack.PACKET_CODEC, CookingPotRecipe::output,
                CookingPotRecipe::new);

        @Override
        public MapCodec<CookingPotRecipe> codec() { return CODEC; }

        @Override
        public PacketCodec<RegistryByteBuf, CookingPotRecipe> packetCodec() { return STREAM_CODEC; }
    }
}
