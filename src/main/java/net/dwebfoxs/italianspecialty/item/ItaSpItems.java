package net.dwebfoxs.italianspecialty.item;

import net.dwebfoxs.italianspecialty.ItaliansSpecialty;
import net.dwebfoxs.italianspecialty.block.ItaSpBlocks;
import net.minecraft.item.AliasedBlockItem;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ItaSpItems {
    public static final Item TOMATO = registerItem("tomato", new Item(new Item.Settings().food(ItaSpFoodComponents.TOMATO)));
    public static final Item BOILED_TOMATO = registerItem("boiled_tomato", new Item(new Item.Settings()));
    public static final Item TOMATO_SOUP = registerItem("tomato_soup", new Item(new Item.Settings().maxCount(1)));
    public static final Item TOMATO_SEEDS = registerItem("tomato_seeds",
            new AliasedBlockItem(ItaSpBlocks.TOMATO_CROP, new Item.Settings()));
    public static final Item SALT = registerItem("salt", new Item(new Item.Settings()));
    public static final Item ABOMASUM = registerItem("abomasum", new Item(new Item.Settings()));
    public static final Item BOTTLED_RENNET = registerItem("bottled_rennet", new Item(new Item.Settings()));

    private static Item registerItem(String name, Item item){
        return Registry.register(Registries.ITEM, Identifier.of(ItaliansSpecialty.MOD_ID, name), item);
    }

    public static void registerItalianSpecialtyItems() {
        ItaliansSpecialty.LOGGER.info("Registering the items for " + ItaliansSpecialty.MOD_ID);
    }
}
