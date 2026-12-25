package net.dwebfoxs.italianspecialty.recipe;

import com.mojang.serialization.Codec;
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
import net.minecraft.world.World;

public record FryingPanRecipe(Ingredient input, ItemStack output, int outputCount) implements Recipe<FryingPanRecipeInput> {


    @Override
    public boolean matches(FryingPanRecipeInput input, World world) {
        return !input.input().isEmpty() && this.input.test(input.input());
    }

    @Override
    public ItemStack craft(FryingPanRecipeInput input, RegistryWrapper.WrapperLookup lookup) {
        return this.output.copyWithCount(this.outputCount);
    }

    @Override
    public boolean fits(int width, int height) {
        return true;
    }

    @Override
    public ItemStack getResult(RegistryWrapper.WrapperLookup registriesLookup) {
        return this.output.copyWithCount(this.outputCount);
    }

    @Override
    public RecipeSerializer<?> getSerializer() {
        return ItaSpRecipes.FRYING_PAN_SERIALIZER;
    }

    @Override
    public RecipeType<?> getType() {
        return ItaSpRecipes.FRYING_PAN_TYPE;
    }

    public static class Serializer implements RecipeSerializer<FryingPanRecipe> {

        public static final MapCodec<FryingPanRecipe> CODEC = RecordCodecBuilder.mapCodec(inst -> inst.group(
                Ingredient.DISALLOW_EMPTY_CODEC.fieldOf("input").forGetter(FryingPanRecipe::input),
                ItemStack.CODEC.fieldOf("output").forGetter(FryingPanRecipe::output),
                Codec.INT.optionalFieldOf("output_count", 1).forGetter(FryingPanRecipe::outputCount)
        ).apply(inst, FryingPanRecipe::new));

        public static final PacketCodec<RegistryByteBuf, FryingPanRecipe> STREAM_CODEC = PacketCodec.tuple(
                Ingredient.PACKET_CODEC, FryingPanRecipe::input,
                ItemStack.PACKET_CODEC, FryingPanRecipe::output,
                PacketCodecs.VAR_INT, FryingPanRecipe::outputCount,
                FryingPanRecipe::new
        );

        @Override
        public MapCodec<FryingPanRecipe> codec() {
            return CODEC;
        }

        @Override
        public PacketCodec<RegistryByteBuf, FryingPanRecipe> packetCodec() {
            return STREAM_CODEC;
        }
    }
}