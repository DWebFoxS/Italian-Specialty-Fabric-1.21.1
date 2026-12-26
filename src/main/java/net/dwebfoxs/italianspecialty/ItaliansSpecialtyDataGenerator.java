package net.dwebfoxs.italianspecialty;

import net.dwebfoxs.italianspecialty.datagen.*;
import net.dwebfoxs.italianspecialty.enchantment.ItaSpEnchantments;
import net.dwebfoxs.italianspecialty.world.ItaSpConfiguredFeatures;
import net.dwebfoxs.italianspecialty.world.ItaSpPlacedFeatures;
import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import net.minecraft.registry.RegistryBuilder;
import net.minecraft.registry.RegistryKeys;

public class ItaliansSpecialtyDataGenerator implements DataGeneratorEntrypoint {
	@Override
	public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator) {
        FabricDataGenerator.Pack pack = fabricDataGenerator.createPack();

        pack.addProvider(ItaSpBlockTagProvider::new);
        pack.addProvider(ItaSpItemTagProvider::new);
        pack.addProvider(ItaSpLootTableProvider::new);
        pack.addProvider(ItaSpModelProvider::new);
        pack.addProvider(ItaSpRecipeProvider::new);
        pack.addProvider(ItaSpRegistryDataGenerator::new);
        pack.addProvider(ItaSpEntityLootTableProvider::new);
	}

    @Override
    public void buildRegistry(RegistryBuilder registryBuilder) {
        registryBuilder.addRegistry(RegistryKeys.CONFIGURED_FEATURE, ItaSpConfiguredFeatures::bootstrap);
        registryBuilder.addRegistry(RegistryKeys.PLACED_FEATURE, ItaSpPlacedFeatures::bootstrap);
        registryBuilder.addRegistry(RegistryKeys.ENCHANTMENT, ItaSpEnchantments::bootstrap);
    }
}
