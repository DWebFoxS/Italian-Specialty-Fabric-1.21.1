package net.dwebfoxs.italianspecialty.screen;

import net.dwebfoxs.italianspecialty.ItaliansSpecialty;
import net.dwebfoxs.italianspecialty.screen.custom.CookingPotScreenHandler;
import net.dwebfoxs.italianspecialty.screen.custom.RawPizzaScreenHandler;
import net.dwebfoxs.italianspecialty.screen.custom.WoodFiredOvenScreenHandler;
import net.fabricmc.fabric.api.screenhandler.v1.ExtendedScreenHandlerType;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.screen.ScreenHandlerType;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;

public class ItaSpScreenHandlers {
    public static final ScreenHandlerType<CookingPotScreenHandler> COOKING_POT_SCREEN_HANDLER =
            Registry.register(Registries.SCREEN_HANDLER, Identifier.of(ItaliansSpecialty.MOD_ID, "cooking_pot_screen_handler"),
                    new ExtendedScreenHandlerType<>(CookingPotScreenHandler::new, BlockPos.PACKET_CODEC));

    public static final ScreenHandlerType<RawPizzaScreenHandler> RAW_PIZZA_SCREEN_HANDLER =
            Registry.register(Registries.SCREEN_HANDLER, Identifier.of(ItaliansSpecialty.MOD_ID, "raw_pizza_screen_handler"),
                    new ExtendedScreenHandlerType<>(RawPizzaScreenHandler::new, BlockPos.PACKET_CODEC));

    public static final ScreenHandlerType<WoodFiredOvenScreenHandler> WOOD_FIRED_OVEN_SCREEN_HANDLER =
            Registry.register(Registries.SCREEN_HANDLER, Identifier.of(ItaliansSpecialty.MOD_ID, "wood_fired_oven_screen_handler"),
                    new ExtendedScreenHandlerType<>(WoodFiredOvenScreenHandler::new, BlockPos.PACKET_CODEC));

    public static void registerScreenHandlers() {
        ItaliansSpecialty.LOGGER.info("Registering Screen Handlers for " + ItaliansSpecialty.MOD_ID);
    }
}
