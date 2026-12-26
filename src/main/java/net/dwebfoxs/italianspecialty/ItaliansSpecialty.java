package net.dwebfoxs.italianspecialty;

import net.dwebfoxs.italianspecialty.block.ItaSpBlocks;
import net.dwebfoxs.italianspecialty.block.entity.ItaSpBlockEntities;
import net.dwebfoxs.italianspecialty.effect.ItaSpEffects;
import net.dwebfoxs.italianspecialty.enchantment.ItaSpEnchantmentEffects;
import net.dwebfoxs.italianspecialty.entity.ItaSpEntities;
import net.dwebfoxs.italianspecialty.entity.custom.TunaEntity;
import net.dwebfoxs.italianspecialty.item.ItaSpItemGroups;
import net.dwebfoxs.italianspecialty.item.ItaSpItems;
import net.dwebfoxs.italianspecialty.particle.ItaSpParticles;
import net.dwebfoxs.italianspecialty.recipe.ItaSpRecipes;
import net.dwebfoxs.italianspecialty.screen.ItaSpScreenHandlers;
import net.dwebfoxs.italianspecialty.stats.ItaSpStats;
import net.dwebfoxs.italianspecialty.util.ItaSpCauldronSalting;
import net.dwebfoxs.italianspecialty.util.ItaSpLootTableModifiers;
import net.dwebfoxs.italianspecialty.world.gen.ItaSpWorldGeneration;
import net.fabricmc.api.ModInitializer;

import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.fabricmc.fabric.api.object.builder.v1.trade.TradeOfferHelper;
import net.fabricmc.fabric.api.registry.CompostingChanceRegistry;
import net.fabricmc.fabric.api.registry.FlammableBlockRegistry;
import net.fabricmc.fabric.api.registry.StrippableBlockRegistry;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.village.TradeOffer;
import net.minecraft.village.TradedItem;
import net.minecraft.village.VillagerProfession;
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

        ItaSpEffects.registerEffects();
        ItaSpParticles.registerParticles();
        ItaSpEnchantmentEffects.registerEnchantmentEffects();

        ItaSpLootTableModifiers.modifyLootTables();
        ItaSpWorldGeneration.generateItaSpWorldGen();

        ItaSpCauldronSalting.registerCauldronSalting();

        ItaSpBlockEntities.registerItaSpBlockEntities();

        ItaSpScreenHandlers.registerScreenHandlers();
        ItaSpRecipes.registerRecipes();
        ItaSpStats.registerStats();

        ItaSpEntities.registerEntities();

        CompostingChanceRegistry.INSTANCE.add(ItaSpItems.TOMATO, 0.75f);
        CompostingChanceRegistry.INSTANCE.add(ItaSpItems.TOMATO_SEEDS, 0.25f);
        CompostingChanceRegistry.INSTANCE.add(ItaSpItems.CHILLI_PEPPER, 0.75f);
        CompostingChanceRegistry.INSTANCE.add(ItaSpItems.CHILLI_PEPPER_SEEDS, 0.25f);
        CompostingChanceRegistry.INSTANCE.add(ItaSpItems.BASIL_LEAF, 0.30f);
        CompostingChanceRegistry.INSTANCE.add(ItaSpItems.ONION, 0.75f);

        StrippableBlockRegistry.register(ItaSpBlocks.OLIVE_LOG, ItaSpBlocks.STRIPPED_OLIVE_LOG);
        StrippableBlockRegistry.register(ItaSpBlocks.OLIVE_WOOD, ItaSpBlocks.STRIPPED_OLIVE_WOOD);

        FlammableBlockRegistry.getDefaultInstance().add(ItaSpBlocks.OLIVE_LOG, 5, 5);
        FlammableBlockRegistry.getDefaultInstance().add(ItaSpBlocks.OLIVE_WOOD, 5, 5);
        FlammableBlockRegistry.getDefaultInstance().add(ItaSpBlocks.STRIPPED_OLIVE_LOG, 5, 5);
        FlammableBlockRegistry.getDefaultInstance().add(ItaSpBlocks.STRIPPED_OLIVE_WOOD, 5, 5);
        FlammableBlockRegistry.getDefaultInstance().add(ItaSpBlocks.OLIVE_PLANKS, 5, 20);
        FlammableBlockRegistry.getDefaultInstance().add(ItaSpBlocks.OLIVE_LEAVES, 30, 60);

        TradeOfferHelper.registerVillagerOffers(VillagerProfession.BUTCHER, 2, factories -> {
            factories.add((entity, random) -> new TradeOffer(
                    new TradedItem(Items.EMERALD, 2),
                    new ItemStack(ItaSpItems.YEAST_CUBE, 3), 5, 2, 0.04f));

            factories.add((entity, random) -> new TradeOffer(
                    new TradedItem(Items.EMERALD, 9),
                    new ItemStack(ItaSpItems.ABOMASUM, 1), 10, 5, 0.2f));
        });

        FabricDefaultAttributeRegistry.register(ItaSpEntities.TUNA, TunaEntity.createFishAttributes());
	}
}
