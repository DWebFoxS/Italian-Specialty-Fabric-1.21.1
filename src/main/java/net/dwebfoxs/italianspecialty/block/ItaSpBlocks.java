package net.dwebfoxs.italianspecialty.block;

import net.dwebfoxs.italianspecialty.ItaliansSpecialty;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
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
