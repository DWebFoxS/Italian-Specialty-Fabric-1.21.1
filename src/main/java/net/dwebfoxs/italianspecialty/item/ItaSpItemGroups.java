package net.dwebfoxs.italianspecialty.item;

import net.dwebfoxs.italianspecialty.ItaliansSpecialty;
import net.dwebfoxs.italianspecialty.block.ItaSpBlocks;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class ItaSpItemGroups {
    public static final ItemGroup ITALIAN_SPECIALTY_ITEMS_GROUP = Registry.register(Registries.ITEM_GROUP,
            Identifier.of(ItaliansSpecialty.MOD_ID, "italian_specialty_items"),
            FabricItemGroup.builder().icon(() -> new ItemStack(ItaSpBlocks.RAW_PIZZA_DOUGH))
                    .displayName(Text.translatable("itemgroup.italianspecialty.italian_specialty_items"))
                    .entries((displayContext, entries) -> {
                        entries.add(ItaSpItems.TOMATO);
                        entries.add(ItaSpItems.TOMATO_SEEDS);
                        entries.add(ItaSpItems.TOMATO_SAUCE);
                        entries.add(ItaSpItems.CHILLI_PEPPER);
                        entries.add(ItaSpItems.DRIED_CHILLI_PEPPER);
                        entries.add(ItaSpItems.CHILLI_PEPPER_SEEDS);
                        entries.add(ItaSpItems.CHILLI_POWDER);
                        entries.add(ItaSpItems.SALT);
                        entries.add(ItaSpItems.ABOMASUM);
                        entries.add(ItaSpBlocks.SALTED_ABOMASUM);
                        entries.add(ItaSpBlocks.DRIED_ABOMASUM);
                        entries.add(ItaSpItems.BOTTLED_RENNET);
                        entries.add(ItaSpItems.WHEAT_GRAINS);
                        entries.add(ItaSpItems.WHEAT_FLOUR);
                        entries.add(ItaSpBlocks.RAW_PIZZA_DOUGH);
                        entries.add(ItaSpItems.BASIL_LEAF);
                        entries.add(ItaSpItems.ROLLING_PIN);
                        entries.add(ItaSpItems.OLIVES);
                        entries.add(ItaSpBlocks.OLIVE_OIL_BOTTLE);
                        entries.add(ItaSpItems.YEAST_CUBE);
                        entries.add(ItaSpItems.CURD_BUCKET);
                        entries.add(ItaSpItems.MOZZARELLA);
                        entries.add(ItaSpItems.MOZZARELLA_SLICE);
                        entries.add(ItaSpItems.PIZZA_CUTTER);
                        entries.add(ItaSpItems.IRON_KNIFE);
                        entries.add(ItaSpItems.GOLDEN_KNIFE);
                        entries.add(ItaSpItems.DIAMOND_KNIFE);
                        entries.add(ItaSpItems.NETHERITE_KNIFE);
                        entries.add(ItaSpItems.GUT);
                        entries.add(ItaSpItems.SPICY_SALAMI);
                        entries.add(ItaSpItems.SPICY_SALAMI_SLICE);
                        entries.add(ItaSpItems.SAUTEED_MUSHROOM);
                        entries.add(ItaSpItems.RAW_HAM);
                        entries.add(ItaSpBlocks.COOKED_HAM);
                        entries.add(ItaSpItems.COOKED_HAM_SLICE);
                        entries.add(ItaSpItems.TUNA_SPAWN_EGG);
                        entries.add(ItaSpItems.RAW_TUNA);
                        entries.add(ItaSpItems.TUNA_BUCKET);
                        entries.add(ItaSpItems.RAW_TUNA_FILLET);
                        entries.add(ItaSpItems.TUNA_CAN);
                        entries.add(ItaSpItems.ONION);
                        entries.add(ItaSpItems.ONION_RINGS);
                        entries.add(ItaSpItems.MARGHERITA_SLICE);
                        entries.add(ItaSpItems.DIAVOLA_SLICE);
                        entries.add(ItaSpItems.COOKED_HAM_MUSHROOMS_SLICE);
                        entries.add(ItaSpItems.TUNA_AND_ONION_SLICE);
                    }).build());

    public static final ItemGroup ITALIAN_SPECIALTY_BLOCKS_GROUP = Registry.register(Registries.ITEM_GROUP,
            Identifier.of(ItaliansSpecialty.MOD_ID, "italian_specialty_blocks"),
            FabricItemGroup.builder().icon(() -> new ItemStack(ItaSpBlocks.COOKING_POT))
                    .displayName(Text.translatable("itemgroup.italianspecialty.italian_specialty_blocks"))
                    .entries((displayContext, entries) -> {
                        entries.add(ItaSpBlocks.SALT_ORE);
                        entries.add(ItaSpBlocks.SALT_BLOCK);
                        entries.add(ItaSpBlocks.SALT_LANTERN);
                        entries.add(ItaSpBlocks.COOKING_POT);
                        entries.add(ItaSpBlocks.WILD_BASIL);
                        entries.add(ItaSpBlocks.WILD_TOMATO);
                        entries.add(ItaSpBlocks.OLIVE_LOG);
                        entries.add(ItaSpBlocks.OLIVE_WOOD);
                        entries.add(ItaSpBlocks.STRIPPED_OLIVE_LOG);
                        entries.add(ItaSpBlocks.STRIPPED_OLIVE_WOOD);
                        entries.add(ItaSpBlocks.OLIVE_PLANKS);
                        entries.add(ItaSpBlocks.OLIVE_LEAVES);
                        entries.add(ItaSpBlocks.OLIVE_SAPLING);
                        entries.add(ItaSpBlocks.CUTTING_BOARD);
                        entries.add(ItaSpBlocks.FRYING_PAN);
                        entries.add(ItaSpBlocks.RAW_PIZZA);
                        entries.add(ItaSpBlocks.WOOD_FIRED_OVEN);
                        entries.add(ItaSpBlocks.MARGHERITA);
                        entries.add(ItaSpBlocks.DIAVOLA);
                        entries.add(ItaSpBlocks.COOKED_HAM_MUSHROOMS);
                        entries.add(ItaSpBlocks.TUNA_AND_ONION);
                    }).build());

    public static void registerItalianSpecialtyItemGroups() {
        ItaliansSpecialty.LOGGER.info("Registering the item groups for " + ItaliansSpecialty.MOD_ID);
    }
}
