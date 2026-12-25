package net.dwebfoxs.italianspecialty.datagen;

import net.dwebfoxs.italianspecialty.ItaliansSpecialty;
import net.dwebfoxs.italianspecialty.block.ItaSpBlocks;
import net.dwebfoxs.italianspecialty.block.custom.*;
import net.dwebfoxs.italianspecialty.item.ItaSpItems;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricModelProvider;
import net.minecraft.block.Blocks;
import net.minecraft.data.client.*;
import net.minecraft.state.property.IntProperty;
import net.minecraft.util.Identifier;

public class ItaSpModelProvider extends FabricModelProvider {
    public ItaSpModelProvider(FabricDataOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockStateModelGenerator blockStateModelGenerator) {
        BlockStateVariantMap.SingleProperty<Integer> bitesModels =
                BlockStateVariantMap.create(MargheritaBlock.BITES);
        for (int i = 0; i < MargheritaBlock.MAX_BITES; i++) {
            bitesModels.register(i, BlockStateVariant.create()
                    .put(VariantSettings.MODEL, Identifier.of(ItaliansSpecialty.MOD_ID, "block/margherita_" + i)));
        }

        blockStateModelGenerator.registerSimpleCubeAll(ItaSpBlocks.SALT_BLOCK);
        blockStateModelGenerator.registerSimpleCubeAll(ItaSpBlocks.SALT_ORE);

        blockStateModelGenerator.registerNorthDefaultHorizontalRotation(ItaSpBlocks.SALTED_ABOMASUM);
        blockStateModelGenerator.registerNorthDefaultHorizontalRotation(ItaSpBlocks.DRIED_ABOMASUM);

        blockStateModelGenerator.registerCrop(ItaSpBlocks.TOMATO_CROP, TomatoCropBlock.AGE, 0, 1, 2, 3, 4, 5, 6);
        blockStateModelGenerator.registerCrop(ItaSpBlocks.CHILLI_PEPPER_CROP, ChilliPepperCropBlock.AGE, 0, 1, 2, 3);
        blockStateModelGenerator.registerTintableCrossBlockStateWithStages(ItaSpBlocks.BASIL_CROP, BlockStateModelGenerator.TintType.NOT_TINTED, BasilCropBlock.AGE, 0, 1, 2, 3, 4, 5);

        blockStateModelGenerator.registerTintableCross(ItaSpBlocks.WILD_BASIL, BlockStateModelGenerator.TintType.NOT_TINTED);
        blockStateModelGenerator.registerTintableCross(ItaSpBlocks.WILD_TOMATO, BlockStateModelGenerator.TintType.NOT_TINTED);

        blockStateModelGenerator.registerLog(ItaSpBlocks.OLIVE_LOG).log(ItaSpBlocks.OLIVE_LOG).wood(ItaSpBlocks.OLIVE_WOOD);
        blockStateModelGenerator.registerLog(ItaSpBlocks.STRIPPED_OLIVE_LOG).log(ItaSpBlocks.STRIPPED_OLIVE_LOG).wood(ItaSpBlocks.STRIPPED_OLIVE_WOOD);
        blockStateModelGenerator.registerSimpleCubeAll(ItaSpBlocks.OLIVE_PLANKS);
        blockStateModelGenerator.registerSingleton(ItaSpBlocks.OLIVE_LEAVES, TexturedModel.LEAVES);
        blockStateModelGenerator.registerTintableCrossBlockState(ItaSpBlocks.OLIVE_SAPLING, BlockStateModelGenerator.TintType.NOT_TINTED);
        blockStateModelGenerator.registerNorthDefaultHorizontalRotation(ItaSpBlocks.OLIVE_OIL_BOTTLE);

        blockStateModelGenerator.registerNorthDefaultHorizontalRotation(ItaSpBlocks.CUTTING_BOARD);

        blockStateModelGenerator.blockStateCollector.accept(VariantsBlockStateSupplier.create(ItaSpBlocks.MARGHERITA).coordinate(bitesModels(MargheritaBlock.BITES, MargheritaBlock.MAX_BITES, "margherita")).coordinate(BlockStateModelGenerator.createNorthDefaultHorizontalRotationStates()));
        blockStateModelGenerator.registerParentedItemModel(ItaSpBlocks.MARGHERITA, Identifier.of(ItaliansSpecialty.MOD_ID, "block/margherita/margherita_0"));

        blockStateModelGenerator.blockStateCollector.accept(VariantsBlockStateSupplier.create(ItaSpBlocks.DIAVOLA).coordinate(bitesModels(DiavolaBlock.BITES, DiavolaBlock.MAX_BITES, "diavola")).coordinate(BlockStateModelGenerator.createNorthDefaultHorizontalRotationStates()));
        blockStateModelGenerator.registerParentedItemModel(ItaSpBlocks.DIAVOLA, Identifier.of(ItaliansSpecialty.MOD_ID, "block/diavola/diavola_0"));

        blockStateModelGenerator.registerCooker(ItaSpBlocks.WOOD_FIRED_OVEN, TexturedModel.ORIENTABLE_WITH_BOTTOM);
    }

    private static BlockStateVariantMap.SingleProperty<Integer> bitesModels(IntProperty property, int maxBites, String name) {
        BlockStateVariantMap.SingleProperty<Integer> map = BlockStateVariantMap.create(property);
        for (int i = 0; i < maxBites; i++) {
            map.register(i, BlockStateVariant.create()
                    .put(VariantSettings.MODEL, Identifier.of(ItaliansSpecialty.MOD_ID, "block/" + name + "/" + name + "_" + i)));
        }
        return map;
    }

    @Override
    public void generateItemModels(ItemModelGenerator itemModelGenerator) {
        itemModelGenerator.register(ItaSpItems.SALT, Models.GENERATED);
        itemModelGenerator.register(ItaSpItems.ABOMASUM, Models.GENERATED);
        itemModelGenerator.register(ItaSpItems.TOMATO, Models.GENERATED);
        itemModelGenerator.register(ItaSpItems.CHILLI_PEPPER, Models.GENERATED);
        itemModelGenerator.register(ItaSpItems.TOMATO_SAUCE, Models.GENERATED);
        itemModelGenerator.register(ItaSpItems.BOTTLED_RENNET, Models.GENERATED);
        itemModelGenerator.register(ItaSpBlocks.SALTED_ABOMASUM.asItem(), Models.GENERATED);
        itemModelGenerator.register(ItaSpBlocks.DRIED_ABOMASUM.asItem(), Models.GENERATED);
        itemModelGenerator.register(ItaSpItems.WHEAT_GRAINS, Models.GENERATED);
        itemModelGenerator.register(ItaSpItems.WHEAT_FLOUR, Models.GENERATED);
        itemModelGenerator.register(ItaSpItems.YEAST_CUBE, Models.GENERATED);
        itemModelGenerator.register(ItaSpItems.DRIED_CHILLI_PEPPER, Models.GENERATED);
        itemModelGenerator.register(ItaSpItems.GUT, Models.GENERATED);
        itemModelGenerator.register(ItaSpItems.CHILLI_POWDER, Models.GENERATED);
        itemModelGenerator.register(ItaSpItems.SPICY_SALAMI, Models.GENERATED);
        itemModelGenerator.register(ItaSpItems.SPICY_SALAMI_SLICE, Models.GENERATED);
        itemModelGenerator.register(ItaSpItems.SAUTEED_MUSHROOM, Models.GENERATED);
        itemModelGenerator.register(ItaSpItems.RAW_HAM, Models.HANDHELD);

        itemModelGenerator.register(ItaSpBlocks.OLIVE_SAPLING.asItem(), Models.GENERATED);
        itemModelGenerator.register(ItaSpItems.OLIVES, Models.GENERATED);
        itemModelGenerator.register(ItaSpBlocks.OLIVE_OIL_BOTTLE.asItem(), Models.GENERATED);
        itemModelGenerator.register(ItaSpBlocks.RAW_PIZZA_DOUGH.asItem(), Models.GENERATED);

        itemModelGenerator.register(ItaSpItems.CURD_BUCKET, Models.GENERATED);
        itemModelGenerator.register(ItaSpItems.MOZZARELLA, Models.GENERATED);
        itemModelGenerator.register(ItaSpItems.MOZZARELLA_SLICE, Models.GENERATED);
        itemModelGenerator.register(ItaSpItems.MARGHERITA_SLICE, Models.GENERATED);
        itemModelGenerator.register(ItaSpItems.DIAVOLA_SLICE, Models.GENERATED);

        itemModelGenerator.register(ItaSpItems.IRON_KNIFE, Models.HANDHELD);
        itemModelGenerator.register(ItaSpItems.DIAMOND_KNIFE, Models.HANDHELD);
        itemModelGenerator.register(ItaSpItems.GOLDEN_KNIFE, Models.HANDHELD);
        itemModelGenerator.register(ItaSpItems.NETHERITE_KNIFE, Models.HANDHELD);
        itemModelGenerator.register(ItaSpItems.PIZZA_CUTTER, Models.HANDHELD);
    }
}
