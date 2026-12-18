package net.dwebfoxs.italianspecialty.block.entity;

import net.dwebfoxs.italianspecialty.ItaliansSpecialty;
import net.dwebfoxs.italianspecialty.block.ItaSpBlocks;
import net.dwebfoxs.italianspecialty.block.entity.custom.CookingPotBlockEntity;
import net.dwebfoxs.italianspecialty.block.entity.custom.CuttingBoardBlockEntity;
import net.dwebfoxs.italianspecialty.block.entity.custom.RawPizzaBaseBlockEntity;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ItaSpBlockEntities {
    public static final BlockEntityType<CookingPotBlockEntity> COOKING_POT_BE =
            Registry.register(Registries.BLOCK_ENTITY_TYPE, Identifier.of(ItaliansSpecialty.MOD_ID, "cooking_pot_be"),
                    BlockEntityType.Builder.create(CookingPotBlockEntity::new, ItaSpBlocks.COOKING_POT).build(null));

    public static final BlockEntityType<RawPizzaBaseBlockEntity> RAW_PIZZA_BASE_BE =
            Registry.register(Registries.BLOCK_ENTITY_TYPE, Identifier.of(ItaliansSpecialty.MOD_ID, "raw_pizza_base_be"),
                    BlockEntityType.Builder.create(RawPizzaBaseBlockEntity::new, ItaSpBlocks.RAW_PIZZA_BASE).build(null));

    public static final BlockEntityType<CuttingBoardBlockEntity> CUTTING_BOARD_BE =
            Registry.register(Registries.BLOCK_ENTITY_TYPE, Identifier.of(ItaliansSpecialty.MOD_ID, "cutting_board_be"),
                    BlockEntityType.Builder.create(CuttingBoardBlockEntity::new, ItaSpBlocks.CUTTING_BOARD).build(null));

    public static void registerItaSpBlockEntities() {
        ItaliansSpecialty.LOGGER.info("Registering block entities for " + ItaliansSpecialty.MOD_ID);
    }
}
