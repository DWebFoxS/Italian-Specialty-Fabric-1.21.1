package net.dwebfoxs.italianspecialty.effect;

import net.dwebfoxs.italianspecialty.ItaliansSpecialty;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectCategory;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.Identifier;

public class ItaSpEffects {
    public static final RegistryEntry<StatusEffect> BLEEDING = registerStatusEffect("bleeding",
            new BleedingEffect(StatusEffectCategory.HARMFUL, 0x6c1917));


    private static RegistryEntry<StatusEffect> registerStatusEffect(String name, StatusEffect statusEffect) {
        return Registry.registerReference(Registries.STATUS_EFFECT, Identifier.of(ItaliansSpecialty.MOD_ID, name), statusEffect);
    }

    public static void registerEffects() {
        ItaliansSpecialty.LOGGER.info("Registering Effects for " + ItaliansSpecialty.MOD_ID);
    }
}
