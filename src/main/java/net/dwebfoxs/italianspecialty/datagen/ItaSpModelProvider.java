package net.dwebfoxs.italianspecialty.datagen;

import net.dwebfoxs.italianspecialty.block.ItaSpBlocks;
import net.dwebfoxs.italianspecialty.block.custom.BasilCropBlock;
import net.dwebfoxs.italianspecialty.block.custom.ChilliPepperCropBlock;
import net.dwebfoxs.italianspecialty.block.custom.TomatoCropBlock;
import net.dwebfoxs.italianspecialty.item.ItaSpItems;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricModelProvider;
import net.minecraft.data.client.BlockStateModelGenerator;
import net.minecraft.data.client.ItemModelGenerator;
import net.minecraft.data.client.Models;
import net.minecraft.data.client.TexturedModel;

public class ItaSpModelProvider extends FabricModelProvider {
    public ItaSpModelProvider(FabricDataOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockStateModelGenerator blockStateModelGenerator) {
        blockStateModelGenerator.registerSimpleCubeAll(ItaSpBlocks.SALT_BLOCK);
        blockStateModelGenerator.registerSimpleCubeAll(ItaSpBlocks.SALT_ORE);

        blockStateModelGenerator.registerNorthDefaultHorizontalRotation(ItaSpBlocks.SALTED_ABOMASUM);
        blockStateModelGenerator.registerNorthDefaultHorizontalRotation(ItaSpBlocks.DRIED_ABOMASUM);

        blockStateModelGenerator.registerCrop(ItaSpBlocks.TOMATO_CROP, TomatoCropBlock.AGE, 0, 1, 2, 3, 4, 5, 6);
        blockStateModelGenerator.registerCrop(ItaSpBlocks.CHILLI_PEPPER_CROP, ChilliPepperCropBlock.AGE, 0, 1, 2, 3);
        blockStateModelGenerator.registerTintableCrossBlockStateWithStages(ItaSpBlocks.BASIL_CROP, BlockStateModelGenerator.TintType.NOT_TINTED, BasilCropBlock.AGE, 0, 1, 2, 3, 4, 5);
        blockStateModelGenerator.registerTintableCross(ItaSpBlocks.WILD_BASIL, BlockStateModelGenerator.TintType.NOT_TINTED);

        blockStateModelGenerator.registerLog(ItaSpBlocks.OLIVE_LOG).log(ItaSpBlocks.OLIVE_LOG).wood(ItaSpBlocks.OLIVE_WOOD);
        blockStateModelGenerator.registerLog(ItaSpBlocks.STRIPPED_OLIVE_LOG).log(ItaSpBlocks.STRIPPED_OLIVE_LOG).wood(ItaSpBlocks.STRIPPED_OLIVE_WOOD);

        blockStateModelGenerator.registerSimpleCubeAll(ItaSpBlocks.OLIVE_PLANKS);
        blockStateModelGenerator.registerSingleton(ItaSpBlocks.OLIVE_LEAVES, TexturedModel.LEAVES);
        blockStateModelGenerator.registerTintableCrossBlockState(ItaSpBlocks.OLIVE_SAPLING, BlockStateModelGenerator.TintType.NOT_TINTED);

        blockStateModelGenerator.registerNorthDefaultHorizontalRotation(ItaSpBlocks.OLIVE_OIL_BOTTLE);
        blockStateModelGenerator.registerNorthDefaultHorizontalRotation(ItaSpBlocks.CUTTING_BOARD);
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

        itemModelGenerator.register(ItaSpBlocks.OLIVE_SAPLING.asItem(), Models.GENERATED);
        itemModelGenerator.register(ItaSpItems.OLIVES, Models.GENERATED);
        itemModelGenerator.register(ItaSpBlocks.OLIVE_OIL_BOTTLE.asItem(), Models.GENERATED);
        itemModelGenerator.register(ItaSpBlocks.RAW_PIZZA_DOUGH.asItem(), Models.GENERATED);

        itemModelGenerator.register(ItaSpItems.CURD_BUCKET, Models.GENERATED);
        itemModelGenerator.register(ItaSpItems.MOZZARELLA, Models.GENERATED);
        itemModelGenerator.register(ItaSpItems.MOZZARELLA_SLICE, Models.GENERATED);

        itemModelGenerator.register(ItaSpItems.IRON_KNIFE, Models.HANDHELD);
    }
}
