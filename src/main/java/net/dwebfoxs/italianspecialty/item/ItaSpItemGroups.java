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
            FabricItemGroup.builder().icon(() -> new ItemStack(ItaSpItems.ABOMASUM))
                    .displayName(Text.translatable("itemgroup.italianspecialty.italian_specialty_items"))
                    .entries((displayContext, entries) -> {
                        entries.add(ItaSpItems.TOMATO);
                        entries.add(ItaSpItems.CHILLI_PEPPER);
                        entries.add(ItaSpItems.TOMATO_PUREE);
                        entries.add(ItaSpItems.TOMATO_SEEDS);
                        entries.add(ItaSpItems.CHILLI_PEPPER_SEEDS);
                        entries.add(ItaSpItems.SALT);
                        entries.add(ItaSpItems.ABOMASUM);
                        entries.add(ItaSpBlocks.SALTED_ABOMASUM);
                        entries.add(ItaSpBlocks.DRIED_ABOMASUM);
                        entries.add(ItaSpItems.BOTTLED_RENNET);
                        entries.add(ItaSpItems.WHEAT_FLOUR);
                        entries.add(ItaSpItems.RAW_DOUGH);
                        entries.add(ItaSpItems.BASIL_LEAF);
                    }).build());

    public static final ItemGroup ITALIAN_SPECIALTY_BLOCKS_GROUP = Registry.register(Registries.ITEM_GROUP,
            Identifier.of(ItaliansSpecialty.MOD_ID, "italian_specialty_blocks"),
            FabricItemGroup.builder().icon(() -> new ItemStack(ItaSpBlocks.SALT_ORE))
                    .displayName(Text.translatable("itemgroup.italianspecialty.italian_specialty_blocks"))
                    .entries((displayContext, entries) -> {
                        entries.add(ItaSpBlocks.SALT_ORE);
                        entries.add(ItaSpBlocks.SALT_BLOCK);
                        entries.add(ItaSpBlocks.COOKING_POT);
                    }).build());

    public static void registerItalianSpecialtyItemGroups() {
        ItaliansSpecialty.LOGGER.info("Registering the item groups for " + ItaliansSpecialty.MOD_ID);
    }
}
