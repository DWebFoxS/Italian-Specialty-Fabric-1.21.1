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

public record CuttingRecipe(Ingredient input, ItemStack output, int outputCount) implements Recipe<CuttingRecipeInput> {

    @Override
    public boolean matches(CuttingRecipeInput input, World world) {
        return !input.stack().isEmpty() && this.input.test(input.stack());
    }

    @Override
    public ItemStack craft(CuttingRecipeInput input, RegistryWrapper.WrapperLookup lookup) {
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
        return ItaSpRecipes.CUTTING_SERIALIZER;
    }

    @Override
    public RecipeType<?> getType() {
        return ItaSpRecipes.CUTTING_TYPE;
    }

    public static class Serializer implements RecipeSerializer<CuttingRecipe> {

        public static final MapCodec<CuttingRecipe> CODEC = RecordCodecBuilder.mapCodec(inst -> inst.group(
                Ingredient.DISALLOW_EMPTY_CODEC.fieldOf("input").forGetter(CuttingRecipe::input),
                ItemStack.CODEC.fieldOf("output").forGetter(CuttingRecipe::output),
                Codec.INT.optionalFieldOf("output_count", 1).forGetter(CuttingRecipe::outputCount)
        ).apply(inst, CuttingRecipe::new));

        public static final PacketCodec<RegistryByteBuf, CuttingRecipe> STREAM_CODEC = PacketCodec.tuple(
                Ingredient.PACKET_CODEC, CuttingRecipe::input,
                ItemStack.PACKET_CODEC, CuttingRecipe::output,
                PacketCodecs.VAR_INT, CuttingRecipe::outputCount,
                CuttingRecipe::new
        );

        @Override
        public MapCodec<CuttingRecipe> codec() {
            return CODEC;
        }

        @Override
        public PacketCodec<RegistryByteBuf, CuttingRecipe> packetCodec() {
            return STREAM_CODEC;
        }
    }
}