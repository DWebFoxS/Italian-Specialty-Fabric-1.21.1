package net.dwebfoxs.italianspecialty.world;

import net.dwebfoxs.italianspecialty.ItaliansSpecialty;
import net.dwebfoxs.italianspecialty.block.ItaSpBlocks;
import net.minecraft.block.Blocks;
import net.minecraft.registry.Registerable;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.structure.rule.RuleTest;
import net.minecraft.structure.rule.TagMatchRuleTest;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.intprovider.ConstantIntProvider;
import net.minecraft.util.math.intprovider.UniformIntProvider;
import net.minecraft.world.gen.feature.*;
import net.minecraft.world.gen.feature.size.TwoLayersFeatureSize;
import net.minecraft.world.gen.foliage.RandomSpreadFoliagePlacer;
import net.minecraft.world.gen.stateprovider.BlockStateProvider;
import net.minecraft.world.gen.trunk.BendingTrunkPlacer;

import java.util.List;

public class ItaSpConfiguredFeatures {
    public static final RegistryKey<ConfiguredFeature<?, ?>> SALT_ORE_KEY = registryKey("salt_ore");

    public static final RegistryKey<ConfiguredFeature<?, ?>> WILD_BASIL_KEY = registryKey("wild_basil");
    public static final RegistryKey<ConfiguredFeature<?, ?>> WILD_TOMATO_KEY = registryKey("wild_tomato");

    public static final RegistryKey<ConfiguredFeature<?, ?>> OLIVE_KEY = registryKey("olive");

    public static void bootstrap(Registerable<ConfiguredFeature<?, ?>> context) {
        RuleTest stoneReplaceables = new TagMatchRuleTest(BlockTags.STONE_ORE_REPLACEABLES);

        List<OreFeatureConfig.Target> overworldSaltOre =
                List.of(OreFeatureConfig.createTarget(stoneReplaceables, ItaSpBlocks.SALT_ORE.getDefaultState()));

        register(context, SALT_ORE_KEY, Feature.ORE, new OreFeatureConfig(overworldSaltOre, 12));

        register(context, WILD_BASIL_KEY, Feature.RANDOM_PATCH,
                ConfiguredFeatures.createRandomPatchFeatureConfig(Feature.SIMPLE_BLOCK,
                        new SimpleBlockFeatureConfig(BlockStateProvider.of(ItaSpBlocks.WILD_BASIL.getDefaultState())),
                        List.of(Blocks.GRASS_BLOCK)));
        register(context, WILD_TOMATO_KEY, Feature.RANDOM_PATCH,
                ConfiguredFeatures.createRandomPatchFeatureConfig(Feature.SIMPLE_BLOCK,
                        new SimpleBlockFeatureConfig(BlockStateProvider.of(ItaSpBlocks.WILD_TOMATO.getDefaultState())),
                        List.of(Blocks.GRASS_BLOCK)));

        register(context, OLIVE_KEY, Feature.TREE, new TreeFeatureConfig.Builder(
                BlockStateProvider.of(ItaSpBlocks.OLIVE_LOG),
                new BendingTrunkPlacer(4, 2, 0, 3, UniformIntProvider.create(1, 2)),

                BlockStateProvider.of(ItaSpBlocks.OLIVE_LEAVES),
                new RandomSpreadFoliagePlacer(ConstantIntProvider.create(3), ConstantIntProvider.create(0), ConstantIntProvider.create(2), 50),

                new TwoLayersFeatureSize(1, 0, 1)).build());
    }

    public static RegistryKey<ConfiguredFeature<?, ?>> registryKey(String name) {
        return RegistryKey.of(RegistryKeys.CONFIGURED_FEATURE, Identifier.of(ItaliansSpecialty.MOD_ID, name));
    }

    private static <FC extends FeatureConfig, F extends Feature<FC>> void register(Registerable<ConfiguredFeature<?, ?>> context,
                                                                                   RegistryKey<ConfiguredFeature<?, ?>> key, F feature, FC configuration) {
        context.register(key, new ConfiguredFeature<>(feature, configuration));
    }
}
