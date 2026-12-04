package net.dwebfoxs.italianspecialty.item;

import net.dwebfoxs.italianspecialty.ItaliansSpecialty;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ItaSpItems {
    public static final Item TOMATO = registerItem("tomato", new Item(new Item.Settings()));
    public static final Item TOMATO_SEEDS = registerItem("tomato_seeds", new Item(new Item.Settings()));
    public static final Item SALT = registerItem("salt", new Item(new Item.Settings()));
    public static final Item ABOMASUM = registerItem("abomasum", new Item(new Item.Settings()));
    public static final Item SALTED_ABOMASUM = registerItem("salted_abomasum", new Item(new Item.Settings()));
    public static final Item DRIED_ABOMASUM = registerItem("dried_abomasum", new Item(new Item.Settings()));
    public static final Item BOTTLED_RENNET = registerItem("bottled_rennet", new Item(new Item.Settings()));

    private static Item registerItem(String name, Item item){
        return Registry.register(Registries.ITEM, Identifier.of(ItaliansSpecialty.MOD_ID, name), item);
    }

    public static void registerItalianSpecialtyItems() {
        ItaliansSpecialty.LOGGER.info("Registering the items for " + ItaliansSpecialty.MOD_ID);
    }
}
