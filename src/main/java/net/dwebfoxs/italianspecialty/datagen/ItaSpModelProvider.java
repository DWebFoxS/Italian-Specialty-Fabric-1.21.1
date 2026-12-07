package net.dwebfoxs.italianspecialty.datagen;

import net.dwebfoxs.italianspecialty.block.ItaSpBlocks;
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
    }

    @Override
    public void generateItemModels(ItemModelGenerator itemModelGenerator) {
        itemModelGenerator.register(ItaSpItems.SALT, Models.GENERATED);
        itemModelGenerator.register(ItaSpItems.ABOMASUM, Models.GENERATED);
        itemModelGenerator.register(ItaSpItems.TOMATO, Models.GENERATED);
        itemModelGenerator.register(ItaSpItems.BOILED_TOMATO, Models.GENERATED);
        itemModelGenerator.register(ItaSpItems.TOMATO_SOUP, Models.GENERATED);
        itemModelGenerator.register(ItaSpItems.BOTTLED_RENNET, Models.GENERATED);
        itemModelGenerator.register(ItaSpBlocks.SALTED_ABOMASUM.asItem(), Models.GENERATED);
        itemModelGenerator.register(ItaSpBlocks.DRIED_ABOMASUM.asItem(), Models.GENERATED);
    }
}
