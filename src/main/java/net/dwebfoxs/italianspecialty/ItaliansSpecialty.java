package net.dwebfoxs.italianspecialty;

import net.dwebfoxs.italianspecialty.block.ItaSpBlocks;
import net.dwebfoxs.italianspecialty.block.entity.ItaSpBlockEntities;
import net.dwebfoxs.italianspecialty.item.ItaSpItemGroups;
import net.dwebfoxs.italianspecialty.item.ItaSpItems;
import net.dwebfoxs.italianspecialty.recipe.ItaSpRecipes;
import net.dwebfoxs.italianspecialty.screen.ItaSpScreenHandlers;
import net.dwebfoxs.italianspecialty.util.ItaSpCauldronSalting;
import net.dwebfoxs.italianspecialty.util.ItaSpLootTableModifiers;
import net.dwebfoxs.italianspecialty.world.gen.ItaSpWorldGeneration;
import net.fabricmc.api.ModInitializer;

import net.fabricmc.fabric.api.registry.CompostingChanceRegistry;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ItaliansSpecialty implements ModInitializer {
	public static final String MOD_ID = "italianspecialty";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
        ItaSpItemGroups.registerItalianSpecialtyItemGroups();

        ItaSpItems.registerItalianSpecialtyItems();
        ItaSpBlocks.registerItalianSpecialtyBlocks();

        ItaSpLootTableModifiers.modifyLootTables();
        ItaSpWorldGeneration.generateItaSpWorldGen();

        ItaSpCauldronSalting.registerCauldronSalting();

        ItaSpBlockEntities.registerItaSpBlockEntities();

        ItaSpScreenHandlers.registerScreenHandlers();
        ItaSpRecipes.registerRecipes();

        CompostingChanceRegistry.INSTANCE.add(ItaSpItems.TOMATO, 0.75f);
        CompostingChanceRegistry.INSTANCE.add(ItaSpItems.TOMATO_SEEDS, 0.25f);
        CompostingChanceRegistry.INSTANCE.add(ItaSpItems.CHILLI_PEPPER, 0.75f);
        CompostingChanceRegistry.INSTANCE.add(ItaSpItems.CHILLI_PEPPER_SEEDS, 0.25f);
        CompostingChanceRegistry.INSTANCE.add(ItaSpItems.BASIL_LEAF, 0.30f);
	}
}
