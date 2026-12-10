package net.dwebfoxs.italianspecialty.block;

import net.dwebfoxs.italianspecialty.ItaliansSpecialty;
import net.dwebfoxs.italianspecialty.block.custom.*;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.block.piston.PistonBehavior;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.util.Identifier;

public class ItaSpBlocks {
    public static final Block SALT_ORE = registerBlock("salt_ore",
            new Block(AbstractBlock.Settings.create().strength(3f).requiresTool().sounds(BlockSoundGroup.STONE)));
    public static final Block SALT_BLOCK = registerBlock("salt_block",
            new Block(AbstractBlock.Settings.create().strength(4f).requiresTool().sounds(BlockSoundGroup.STONE)));
    public static final Block SALTED_ABOMASUM = registerBlock("salted_abomasum",
            new SaltedAbomasumBlock(AbstractBlock.Settings.create().nonOpaque().ticksRandomly().strength(0.2f).sounds(BlockSoundGroup.SAND)));
    public static final Block DRIED_ABOMASUM = registerBlock("dried_abomasum",
            new DriedAbomasumBlock(AbstractBlock.Settings.create().nonOpaque().strength(0.2f).sounds(BlockSoundGroup.SAND)));

    public static final Block TOMATO_CROP = registerBlockWithoutItem("tomato_crop",
            new TomatoCropBlock(AbstractBlock.Settings.create().noCollision().ticksRandomly().breakInstantly().sounds(BlockSoundGroup.CROP).pistonBehavior(PistonBehavior.DESTROY)));
    public static final Block CHILLI_PEPPER_CROP = registerBlockWithoutItem("chilli_pepper_crop",
            new ChilliPepperCropBlock(AbstractBlock.Settings.create().noCollision().ticksRandomly().breakInstantly().sounds(BlockSoundGroup.CROP).pistonBehavior(PistonBehavior.DESTROY)));

    public static final Block BASIL_CROP = registerBlockWithoutItem("basil_crop",
            new BasilCropBlock(AbstractBlock.Settings.create().noCollision().ticksRandomly().breakInstantly().sounds(BlockSoundGroup.CROP).pistonBehavior(PistonBehavior.DESTROY)));

    public static final Block COOKING_POT = registerBlock("cooking_pot",
            new CookingPotBlock(AbstractBlock.Settings.create().nonOpaque()));

    private static Block registerBlockWithoutItem(String name, Block block) {
        return Registry.register(Registries.BLOCK, Identifier.of(ItaliansSpecialty.MOD_ID, name), block);
    }

    private static Block registerBlock(String name, Block block) {
        registerBlockItem(name, block);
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
