package net.dwebfoxs.italianspecialty.world.gen;

import net.dwebfoxs.italianspecialty.world.ItaSpPlacedFeatures;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.minecraft.world.biome.BiomeKeys;
import net.minecraft.world.gen.GenerationStep;

public class ItaSpVegetationGeneration {
    public static void generateVegetation() {
        BiomeModifications.addFeature(BiomeSelectors.includeByKey(BiomeKeys.JUNGLE, BiomeKeys.PLAINS),
                GenerationStep.Feature.VEGETAL_DECORATION, ItaSpPlacedFeatures.WILD_BASIL_PLACED_KEY);

        BiomeModifications.addFeature(BiomeSelectors.includeByKey(BiomeKeys.PLAINS, BiomeKeys.BADLANDS, BiomeKeys.FOREST),
                GenerationStep.Feature.VEGETAL_DECORATION, ItaSpPlacedFeatures.WILD_TOMATO_PLACED_KEY);
    }
}
