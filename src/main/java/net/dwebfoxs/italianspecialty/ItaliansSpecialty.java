package net.dwebfoxs.italianspecialty;

import net.dwebfoxs.italianspecialty.block.ItaSpBlocks;
import net.dwebfoxs.italianspecialty.item.ItaSpItemGroups;
import net.dwebfoxs.italianspecialty.item.ItaSpItems;
import net.dwebfoxs.italianspecialty.util.ItaSpLootTableModifiers;
import net.fabricmc.api.ModInitializer;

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
	}
}
