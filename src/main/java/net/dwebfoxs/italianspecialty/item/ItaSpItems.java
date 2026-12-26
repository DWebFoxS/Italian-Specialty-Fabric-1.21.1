package net.dwebfoxs.italianspecialty.item;

import net.dwebfoxs.italianspecialty.ItaliansSpecialty;
import net.dwebfoxs.italianspecialty.block.ItaSpBlocks;
import net.dwebfoxs.italianspecialty.entity.ItaSpEntities;
import net.dwebfoxs.italianspecialty.item.custom.FryingPanItem;
import net.dwebfoxs.italianspecialty.item.custom.KnifeItem;
import net.dwebfoxs.italianspecialty.item.custom.PizzaCutterItem;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.NbtComponent;
import net.minecraft.fluid.Fluids;
import net.minecraft.item.*;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Identifier;

public class ItaSpItems {
    public static final Item TOMATO = registerItem("tomato", new Item(new Item.Settings().food(ItaSpFoodComponents.TOMATO)));
    public static final Item TOMATO_SAUCE = registerItem("tomato_sauce", new Item(new Item.Settings().maxCount(1)));
    public static final Item TOMATO_SEEDS = registerItem("tomato_seeds",
            new AliasedBlockItem(ItaSpBlocks.TOMATO_CROP, new Item.Settings()));

    public static final Item CHILLI_PEPPER = registerItem("chilli_pepper", new Item(new Item.Settings().food(ItaSpFoodComponents.CHILLY_PEPPER)));
    public static final Item CHILLI_PEPPER_SEEDS = registerItem("chilli_pepper_seeds",
            new AliasedBlockItem(ItaSpBlocks.CHILLI_PEPPER_CROP, new Item.Settings()));
    public static final Item DRIED_CHILLI_PEPPER = registerItem("dried_chilli_pepper", new Item(new Item.Settings()));
    public static final Item CHILLI_POWDER = registerItem("chilli_powder", new Item(new Item.Settings()));

    public static final Item OLIVES = registerItem("olives", new Item(new Item.Settings()));
    public static final Item BASIL_LEAF = registerItem("basil_leaf",
            new AliasedBlockItem(ItaSpBlocks.BASIL_CROP, new Item.Settings()));

    public static final Item SALT = registerItem("salt", new Item(new Item.Settings()));
    public static final Item ABOMASUM = registerItem("abomasum", new Item(new Item.Settings()));
    public static final Item BOTTLED_RENNET = registerItem("bottled_rennet", new Item(new Item.Settings().recipeRemainder(Items.GLASS_BOTTLE)));
    public static final Item WHEAT_GRAINS = registerItem("wheat_grains", new Item(new Item.Settings()));
    public static final Item WHEAT_FLOUR = registerItem("wheat_flour", new Item(new Item.Settings()));
    public static final Item YEAST_CUBE = registerItem("yeast_cube", new Item(new Item.Settings()));

    public static final Item CURD_BUCKET = registerItem("curd_bucket", new Item(new Item.Settings().recipeRemainder(Items.BUCKET)));
    public static final Item MOZZARELLA = registerItem("mozzarella", new Item(new Item.Settings().food(ItaSpFoodComponents.MOZZARELLA)));
    public static final Item MOZZARELLA_SLICE = registerItem("mozzarella_slice", new Item(new Item.Settings().food(ItaSpFoodComponents.MOZZARELLA_SLICE)));

    public static final Item ROLLING_PIN = registerItem("rolling_pin",
            new SwordItem(ItaSpToolMaterials.ROLLING_PIN, new Item.Settings().attributeModifiers(SwordItem.createAttributeModifiers(ItaSpToolMaterials.ROLLING_PIN, 2, -2.4F))));
    public static final Item IRON_KNIFE = registerItem("iron_knife", new KnifeItem(ToolMaterials.IRON, new Item.Settings()));
    public static final Item GOLDEN_KNIFE = registerItem("golden_knife", new KnifeItem(ToolMaterials.GOLD, new Item.Settings()));
    public static final Item DIAMOND_KNIFE = registerItem("diamond_knife", new KnifeItem(ToolMaterials.DIAMOND, new Item.Settings()));
    public static final Item NETHERITE_KNIFE = registerItem("netherite_knife", new KnifeItem(ToolMaterials.NETHERITE, new Item.Settings()));
    public static final Item PIZZA_CUTTER = registerItem("pizza_cutter", new PizzaCutterItem(new Item.Settings().maxCount(1).maxDamage(232)));

    public static final Item MARGHERITA_SLICE = registerItem("margherita_slice", new Item(new Item.Settings().food(ItaSpFoodComponents.MARGHERITA_SLICE)));
    public static final Item DIAVOLA_SLICE = registerItem("diavola_slice", new Item(new Item.Settings().food(ItaSpFoodComponents.DIAVOLA_SLICE)));
    public static final Item COOKED_HAM_MUSHROOMS_SLICE = registerItem("cooked_ham_mushrooms_slice", new Item(new Item.Settings().food(ItaSpFoodComponents.COOKED_HAM_MUSHROOMS_SLICE)));
    public static final Item TUNA_AND_ONION_SLICE = registerItem("tuna_and_onion_slice", new Item(new Item.Settings().food(ItaSpFoodComponents.TUNA_AND_ONION_SLICE)));

    public static final Item GUT = registerItem("gut", new Item(new Item.Settings()));
    public static final Item SPICY_SALAMI = registerItem("spicy_salami", new Item(new Item.Settings()));
    public static final Item SPICY_SALAMI_SLICE = registerItem("spicy_salami_slice", new Item(new Item.Settings().food(ItaSpFoodComponents.SPICY_SALAMI_SLICE)));
    public static final Item SAUTEED_MUSHROOM = registerItem("sauteed_mushroom", new Item(new Item.Settings().food(ItaSpFoodComponents.SAUTEED_MUSHROOM)));
    public static final Item RAW_HAM = registerItem("raw_ham", new Item(new Item.Settings().food(ItaSpFoodComponents.RAW_HAM).maxCount(16)));
    public static final Item COOKED_HAM_SLICE = registerItem("cooked_ham_slice", new Item(new Item.Settings().food(ItaSpFoodComponents.COOKED_HAM_SLICE).maxCount(16)));

    public static final Item FRYING_PAN = registerItem("frying_pan",
            new FryingPanItem(ItaSpBlocks.FRYING_PAN, new Item.Settings().maxDamage(256).attributeModifiers(SwordItem.createAttributeModifiers(ToolMaterials.IRON, 3, -3.0f))));

    public static final Item TUNA_BUCKET = registerItem("tuna_bucket", new EntityBucketItem(ItaSpEntities.TUNA, Fluids.WATER, SoundEvents.ITEM_BUCKET_EMPTY_FISH, new Item.Settings().maxCount(1).component(DataComponentTypes.BUCKET_ENTITY_DATA, NbtComponent.DEFAULT)));
    public static final Item TUNA_SPAWN_EGG = registerItem("tuna_spawn_egg", new SpawnEggItem(ItaSpEntities.TUNA, 0x222432, 0xfefefe, new Item.Settings()));
    public static final Item RAW_TUNA = registerItem("raw_tuna", new Item(new Item.Settings().food(ItaSpFoodComponents.RAW_TUNA)));
    public static final Item RAW_TUNA_FILLET = registerItem("raw_tuna_fillet", new Item(new Item.Settings().food(ItaSpFoodComponents.RAW_TUNA_FILLET)));
    public static final Item TUNA_CAN = registerItem("tuna_can", new Item(new Item.Settings().maxCount(1)));

    public static final Item ONION = registerItem("onion", new AliasedBlockItem(ItaSpBlocks.ONION_CROP, new Item.Settings().food(ItaSpFoodComponents.ONION)));
    public static final Item ONION_RINGS = registerItem("onion_rings", new Item(new Item.Settings()));

    private static Item registerItem(String name, Item item){
        return Registry.register(Registries.ITEM, Identifier.of(ItaliansSpecialty.MOD_ID, name), item);
    }

    public static void registerItalianSpecialtyItems() {
        ItaliansSpecialty.LOGGER.info("Registering the items for " + ItaliansSpecialty.MOD_ID);
    }
}
