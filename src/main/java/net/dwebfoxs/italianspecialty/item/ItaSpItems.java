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
    public static final Item TOMATO_PUREE = registerItem("tomato_puree", new Item(new Item.Settings().maxCount(1)));
    public static final Item TOMATO_SEEDS = registerItem("tomato_seeds",
            new AliasedBlockItem(ItaSpBlocks.TOMATO_CROP, new Item.Settings()));

    public static final Item CHILLI_PEPPER = registerItem("chilli_pepper", new Item(new Item.Settings().food(ItaSpFoodComponents.CHILLY_PEPPER)));
    public static final Item CHILLI_PEPPER_SEEDS = registerItem("chilli_pepper_seeds",
            new AliasedBlockItem(ItaSpBlocks.CHILLI_PEPPER_CROP, new Item.Settings()));

    public static final Item BASIL_LEAF = registerItem("basil_leaf",
            new AliasedBlockItem(ItaSpBlocks.BASIL_CROP, new Item.Settings()));

    public static final Item SALT = registerItem("salt", new Item(new Item.Settings()));
    public static final Item ABOMASUM = registerItem("abomasum", new Item(new Item.Settings()));
    public static final Item BOTTLED_RENNET = registerItem("bottled_rennet", new Item(new Item.Settings()));
    public static final Item RAW_DOUGH = registerItem("raw_dough", new Item(new Item.Settings()));
    public static final Item WHEAT_FLOUR = registerItem("wheat_flour", new Item(new Item.Settings()));

    private static Item registerItem(String name, Item item){
        return Registry.register(Registries.ITEM, Identifier.of(ItaliansSpecialty.MOD_ID, name), item);
    }

    public static void registerItalianSpecialtyItems() {
        ItaliansSpecialty.LOGGER.info("Registering the items for " + ItaliansSpecialty.MOD_ID);
    }
}
