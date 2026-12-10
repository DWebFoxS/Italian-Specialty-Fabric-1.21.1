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
        blockStateModelGenerator.registerCrop(ItaSpBlocks.BASIL_CROP, BasilCropBlock.AGE, 0, 1, 2, 3, 4, 5);
    }

    @Override
    public void generateItemModels(ItemModelGenerator itemModelGenerator) {
        itemModelGenerator.register(ItaSpItems.SALT, Models.GENERATED);
        itemModelGenerator.register(ItaSpItems.ABOMASUM, Models.GENERATED);
        itemModelGenerator.register(ItaSpItems.TOMATO, Models.GENERATED);
        itemModelGenerator.register(ItaSpItems.CHILLI_PEPPER, Models.GENERATED);
        itemModelGenerator.register(ItaSpItems.TOMATO_PUREE, Models.GENERATED);
        itemModelGenerator.register(ItaSpItems.BOTTLED_RENNET, Models.GENERATED);
        itemModelGenerator.register(ItaSpBlocks.SALTED_ABOMASUM.asItem(), Models.GENERATED);
        itemModelGenerator.register(ItaSpBlocks.DRIED_ABOMASUM.asItem(), Models.GENERATED);
        itemModelGenerator.register(ItaSpItems.RAW_DOUGH.asItem(), Models.GENERATED);
        itemModelGenerator.register(ItaSpItems.WHEAT_FLOUR.asItem(), Models.GENERATED);
    }
}
