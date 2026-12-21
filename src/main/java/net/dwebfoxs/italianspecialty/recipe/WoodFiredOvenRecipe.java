package net.dwebfoxs.italianspecialty.recipe;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.dwebfoxs.italianspecialty.item.ItaSpItems;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.ContainerComponent;
import net.minecraft.item.Item;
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

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public record WoodFiredOvenRecipe(Optional<Ingredient> inputItem, boolean pizza, boolean requiresSauce, List<Topping> toppings, ItemStack output) implements Recipe<WoodFiredOvenRecipeInput> {

    public record Topping(Ingredient ingredient, int count) {
        public static final Codec<Topping> CODEC = RecordCodecBuilder.create(inst -> inst.group(
                Ingredient.DISALLOW_EMPTY_CODEC.fieldOf("ingredient").forGetter(Topping::ingredient),
                Codec.INT.fieldOf("count").orElse(1).forGetter(Topping::count)
        ).apply(inst, Topping::new));

        public static final PacketCodec<RegistryByteBuf, Topping> PACKET_CODEC = PacketCodec.tuple(
                Ingredient.PACKET_CODEC, Topping::ingredient,
                PacketCodecs.VAR_INT, Topping::count,
                Topping::new
        );
    }

    @Override
    public DefaultedList<Ingredient> getIngredients() {
        DefaultedList<Ingredient> list = DefaultedList.of();
        inputItem.ifPresent(list::add);
        return list;
    }

    // read Recipe JSON files --> new GrowthChamberRecipe

    @Override
    public boolean matches(WoodFiredOvenRecipeInput input, World world) {
        if (world.isClient()) return false;

        ItemStack stack = input.input();
        if (stack.isEmpty()) return false;

        if (!pizza) {
            boolean match = inputItem.isPresent() && inputItem.get().test(stack);
            return match;
        }

        ContainerComponent container = stack.get(DataComponentTypes.CONTAINER);

        if (container == null) return false;

        boolean hasSauce = false;
        Map<Item, Integer> counts = new HashMap<>();

        for (ItemStack s : container.iterateNonEmpty()) {
            if (s.isOf(ItaSpItems.TOMATO_SAUCE)) {
                hasSauce = true;
            } else {
                counts.merge(s.getItem(), s.getCount(), Integer::sum);
            }
        }

        if (requiresSauce != hasSauce) {
            return false;
        }

        for (Topping topping : toppings) {
            boolean found = false;
            for (var entry : counts.entrySet()) {
                ItemStack test = new ItemStack(entry.getKey());
                if (topping.ingredient().test(test) && entry.getValue() >= topping.count()) {
                    found = true;
                    break;
                }
            }
            if (!found) {
                return false;
            }
        }
        return true;
    }

    @Override
    public ItemStack craft(WoodFiredOvenRecipeInput input, RegistryWrapper.WrapperLookup lookup) {
        return output.copy();
    }

    @Override
    public boolean fits(int width, int height) {
        return true;
    }

    @Override
    public ItemStack getResult(RegistryWrapper.WrapperLookup registriesLookup) {
        return output.copy();
    }

    @Override
    public RecipeSerializer<?> getSerializer() {
        return ItaSpRecipes.WOOD_FIRED_OVEN_SERIALIZER;
    }

    @Override
    public RecipeType<?> getType() {
        return ItaSpRecipes.WOOD_FIRED_OVEN_TYPE;
    }

    public static class Serializer implements RecipeSerializer<WoodFiredOvenRecipe> {
        public static final MapCodec<WoodFiredOvenRecipe> CODEC = RecordCodecBuilder.mapCodec(inst -> inst.group(
                Ingredient.DISALLOW_EMPTY_CODEC.optionalFieldOf("ingredient").forGetter(WoodFiredOvenRecipe::inputItem),
                Codec.BOOL.optionalFieldOf("pizza", false).forGetter(WoodFiredOvenRecipe::pizza),
                Codec.BOOL.optionalFieldOf("requires_sauce", true).forGetter(WoodFiredOvenRecipe::requiresSauce),
                Topping.CODEC.listOf().optionalFieldOf("toppings", List.of()).forGetter(WoodFiredOvenRecipe::toppings),
                ItemStack.CODEC.fieldOf("result").forGetter(WoodFiredOvenRecipe::output)
        ).apply(inst, WoodFiredOvenRecipe::new));

        public static final PacketCodec<RegistryByteBuf, WoodFiredOvenRecipe> STREAM_CODEC = PacketCodec.tuple(
                PacketCodecs.optional(Ingredient.PACKET_CODEC), WoodFiredOvenRecipe::inputItem,
                PacketCodecs.BOOL, WoodFiredOvenRecipe::pizza,
                PacketCodecs.BOOL, WoodFiredOvenRecipe::requiresSauce,
                Topping.PACKET_CODEC.collect(PacketCodecs.toList()), WoodFiredOvenRecipe::toppings,
                ItemStack.PACKET_CODEC, WoodFiredOvenRecipe::output,
                WoodFiredOvenRecipe::new
        );

        @Override
        public MapCodec<WoodFiredOvenRecipe> codec() {
            return CODEC;
        }

        @Override
        public PacketCodec<RegistryByteBuf, WoodFiredOvenRecipe> packetCodec() {
            return STREAM_CODEC;
        }
    }
}