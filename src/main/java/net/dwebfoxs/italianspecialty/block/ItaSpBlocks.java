package net.dwebfoxs.italianspecialty.block;

import net.dwebfoxs.italianspecialty.ItaliansSpecialty;
import net.dwebfoxs.italianspecialty.block.custom.*;
import net.dwebfoxs.italianspecialty.world.tree.ItaSpSaplingGenerators;
import net.minecraft.block.*;
import net.minecraft.block.piston.PistonBehavior;
import net.minecraft.item.*;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.util.Identifier;

public class ItaSpBlocks {
    public static final Block SALT_ORE = registerBlock("salt_ore",
            new Block(AbstractBlock.Settings.create().strength(3f).requiresTool().sounds(BlockSoundGroup.STONE)));
    public static final Block SALT_BLOCK = registerBlock("salt_block",
            new Block(AbstractBlock.Settings.create().strength(4f).requiresTool().sounds(BlockSoundGroup.STONE)));
    public static final Block SALT_LANTERN = registerBlock("salt_lantern",
            new SaltLanternBlock(AbstractBlock.Settings.create().strength(4f).requiresTool().sounds(BlockSoundGroup.STONE).luminance(state -> 15)));
    public static final Block SALTED_ABOMASUM = registerBlock("salted_abomasum",
            new SaltedAbomasumBlock(AbstractBlock.Settings.create().nonOpaque().ticksRandomly().strength(0.2f).sounds(BlockSoundGroup.SAND)));
    public static final Block DRIED_ABOMASUM = registerBlock("dried_abomasum",
            new DriedAbomasumBlock(AbstractBlock.Settings.create().nonOpaque().strength(0.2f).sounds(BlockSoundGroup.SAND)));

    public static final Block TOMATO_CROP = registerBlockWithoutItem("tomato_crop",
            new TomatoCropBlock(AbstractBlock.Settings.create().noCollision().ticksRandomly().breakInstantly().sounds(BlockSoundGroup.CROP).pistonBehavior(PistonBehavior.DESTROY)));
    public static final Block CHILLI_PEPPER_CROP = registerBlockWithoutItem("chilli_pepper_crop",
            new ChilliPepperCropBlock(AbstractBlock.Settings.create().noCollision().ticksRandomly().breakInstantly().sounds(BlockSoundGroup.CROP).pistonBehavior(PistonBehavior.DESTROY)));
    public static final Block ONION_CROP = registerBlockWithoutItem("onion_crop",
            new OnionCropBlock(AbstractBlock.Settings.create().noCollision().ticksRandomly().breakInstantly().sounds(BlockSoundGroup.CROP).pistonBehavior(PistonBehavior.DESTROY)));

    public static final Block BASIL_CROP = registerBlockWithoutItem("basil_crop",
            new BasilCropBlock(AbstractBlock.Settings.create().noCollision().ticksRandomly().breakInstantly().sounds(BlockSoundGroup.CROP).pistonBehavior(PistonBehavior.DESTROY)));

    public static final Block WILD_BASIL = registerBlock("wild_basil",
            new WildBasilBlock(AbstractBlock.Settings.copy(Blocks.SHORT_GRASS)));
    public static final Block WILD_TOMATO = registerBlock("wild_tomato",
            new WildTomatoBlock(AbstractBlock.Settings.copy(Blocks.SHORT_GRASS)));

    public static final Block OLIVE_LOG = registerBlock("olive_log",
            new PillarBlock(AbstractBlock.Settings.copy(Blocks.OAK_LOG)));
    public static final Block OLIVE_WOOD = registerBlock("olive_wood",
            new PillarBlock(AbstractBlock.Settings.copy(Blocks.OAK_WOOD)));
    public static final Block STRIPPED_OLIVE_LOG = registerBlock("stripped_olive_log",
            new PillarBlock(AbstractBlock.Settings.copy(Blocks.STRIPPED_OAK_LOG)));
    public static final Block STRIPPED_OLIVE_WOOD = registerBlock("stripped_olive_wood",
            new PillarBlock(AbstractBlock.Settings.copy(Blocks.STRIPPED_OAK_WOOD)));

    public static final Block OLIVE_PLANKS = registerBlock("olive_planks",
            new Block(AbstractBlock.Settings.copy(Blocks.OAK_PLANKS)));
    public static final Block OLIVE_LEAVES = registerBlock("olive_leaves",
            new LeavesBlock(AbstractBlock.Settings.copy(Blocks.OAK_LEAVES)));

    public static final Block OLIVE_SAPLING = registerBlock("olive_sapling",
            new SaplingBlock(ItaSpSaplingGenerators.OLIVE, AbstractBlock.Settings.copy(Blocks.OAK_SAPLING)));

    public static final Block OLIVE_OIL_BOTTLE = registerBlock("olive_oil_bottle",
            new OliveOilBottleBlock(AbstractBlock.Settings.create().strength(0.1f).sounds(BlockSoundGroup.GLASS).nonOpaque().pistonBehavior(PistonBehavior.DESTROY)),
            new Item.Settings().recipeRemainder(Items.GLASS_BOTTLE).maxCount(16));
    public static final Block COOKED_HAM = registerBlock("cooked_ham",
            new CookedHamBlock(AbstractBlock.Settings.create().strength(0.5f).sounds(BlockSoundGroup.WOOL).nonOpaque().pistonBehavior(PistonBehavior.DESTROY)),
            new Item.Settings().maxCount(16));

    public static final Block RAW_PIZZA_DOUGH = registerBlock("raw_pizza_dough",
            new RawPizzaDoughBlock(AbstractBlock.Settings.create().nonOpaque().strength(0.1f).sounds(BlockSoundGroup.WOOL)));
    public static final Block RAW_PIZZA = registerBlock("raw_pizza",
            new RawPizzaBlock(AbstractBlock.Settings.create().nonOpaque().strength(0.5f).sounds(BlockSoundGroup.WOOL)),
            new Item.Settings().maxCount(1));
    public static final Block MARGHERITA = registerBlock("margherita",
            new MargheritaBlock(AbstractBlock.Settings.create().nonOpaque().strength(0.5f).sounds(BlockSoundGroup.WOOL)),
            new Item.Settings().maxCount(1));
    public static final Block DIAVOLA = registerBlock("diavola",
            new DiavolaBlock(AbstractBlock.Settings.create().nonOpaque().strength(0.5f).sounds(BlockSoundGroup.WOOL)),
            new Item.Settings().maxCount(1));
    public static final Block COOKED_HAM_MUSHROOMS = registerBlock("cooked_ham_mushrooms",
            new CookedHamMushroomsBlock(AbstractBlock.Settings.create().nonOpaque().strength(0.5f).sounds(BlockSoundGroup.WOOL)),
            new Item.Settings().maxCount(1));
    public static final Block TUNA_AND_ONION = registerBlock("tuna_and_onion",
            new TunaAndOnionBlock(AbstractBlock.Settings.create().nonOpaque().strength(0.5f).sounds(BlockSoundGroup.WOOL)),
            new Item.Settings().maxCount(1));

    public static final Block COOKING_POT = registerBlock("cooking_pot",
            new CookingPotBlock(AbstractBlock.Settings.create().nonOpaque().strength(2.0F, 6.0F)));
    public static final Block CUTTING_BOARD = registerBlock("cutting_board",
            new CuttingBoardBlock(AbstractBlock.Settings.copy(Blocks.DARK_OAK_PLANKS).nonOpaque()));
    public static final Block WOOD_FIRED_OVEN = registerBlock("wood_fired_oven",
            new WoodFiredOvenBlock(AbstractBlock.Settings.copy(Blocks.BRICKS).nonOpaque()));
    public static final Block FRYING_PAN = registerBlock("frying_pan",
            new FryingPanBlock(AbstractBlock.Settings.create().nonOpaque().strength(2.0F, 6.0F)));


    private static Block registerBlockWithoutItem(String name, Block block) {
        return Registry.register(Registries.BLOCK, Identifier.of(ItaliansSpecialty.MOD_ID, name), block);
    }

    private static Block registerBlock(String name, Block block) {
        registerBlockItem(name, block);
        return Registry.register(Registries.BLOCK, Identifier.of(ItaliansSpecialty.MOD_ID, name), block);
    }

    private static Block registerBlock(String name, Block block, Item.Settings itemSettings) {
        Registry.register(Registries.ITEM, Identifier.of(ItaliansSpecialty.MOD_ID, name),
                new BlockItem(block, itemSettings));
        return Registry.register(Registries.BLOCK, Identifier.of(ItaliansSpecialty.MOD_ID, name), block);
    }

    private static void registerBlockItem(String name, Block block) {
        Registry.register(Registries.ITEM, Identifier.of(ItaliansSpecialty.MOD_ID, name),
                new BlockItem(block, new Item.Settings()));
    }

    public static void registerItalianSpecialtyBlocks() {
        ItaliansSpecialty.LOGGER.info("Registering blocks for " + ItaliansSpecialty.MOD_ID);
    }
}
