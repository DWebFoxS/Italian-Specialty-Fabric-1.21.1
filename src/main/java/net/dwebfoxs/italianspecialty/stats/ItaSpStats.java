package net.dwebfoxs.italianspecialty.stats;

import net.dwebfoxs.italianspecialty.ItaliansSpecialty;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.stat.StatFormatter;
import net.minecraft.stat.Stats;
import net.minecraft.util.Identifier;

public class ItaSpStats {
    public static final Identifier EAT_PIZZA_SLICE = register("eat_pizza_slice", StatFormatter.DEFAULT);

    private static Identifier register(String name, StatFormatter formatter) {
        Identifier id = Identifier.of(ItaliansSpecialty.MOD_ID, name);
        Registry.register(Registries.CUSTOM_STAT, id, id);
        Stats.CUSTOM.getOrCreateStat(id, formatter);
        return id;
    }

    public static void registerStats() {
        ItaliansSpecialty.LOGGER.info("Registering Stats for " + ItaliansSpecialty.MOD_ID);
    }
}
