package net.dwebfoxs.italianspecialty.datagen;

import net.dwebfoxs.italianspecialty.block.ItaSpBlocks;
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
    }

    @Override
    public void generateItemModels(ItemModelGenerator itemModelGenerator) {
        itemModelGenerator.register(ItaSpItems.SALT, Models.GENERATED);
        itemModelGenerator.register(ItaSpItems.ABOMASUM, Models.GENERATED);
        itemModelGenerator.register(ItaSpItems.SALTED_ABOMASUM, Models.GENERATED);
        itemModelGenerator.register(ItaSpItems.DRIED_ABOMASUM, Models.GENERATED);
        itemModelGenerator.register(ItaSpItems.TOMATO, Models.GENERATED);
        itemModelGenerator.register(ItaSpItems.TOMATO_SEEDS, Models.GENERATED);
        itemModelGenerator.register(ItaSpItems.BOTTLED_RENNET, Models.GENERATED);
    }
}
