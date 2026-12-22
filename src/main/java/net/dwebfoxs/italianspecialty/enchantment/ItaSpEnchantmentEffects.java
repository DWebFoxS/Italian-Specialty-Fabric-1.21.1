package net.dwebfoxs.italianspecialty.enchantment;

import com.mojang.serialization.MapCodec;
import net.dwebfoxs.italianspecialty.ItaliansSpecialty;
import net.dwebfoxs.italianspecialty.enchantment.custom.StabberEnchantmentEffect;
import net.minecraft.enchantment.effect.EnchantmentEntityEffect;
import net.minecraft.registry.*;
import net.minecraft.util.Identifier;

public class ItaSpEnchantmentEffects {
    public static final MapCodec<? extends EnchantmentEntityEffect> STABBER =
            registerEntityEffect("stabber", StabberEnchantmentEffect.CODEC);

    private static MapCodec<? extends EnchantmentEntityEffect> registerEntityEffect(String name,
                                                                                    MapCodec<? extends EnchantmentEntityEffect> codec) {
        return Registry.register(Registries.ENCHANTMENT_ENTITY_EFFECT_TYPE, Identifier.of(ItaliansSpecialty.MOD_ID, name), codec);
    }

    public static void registerEnchantmentEffects() {
        ItaliansSpecialty.LOGGER.info("Registering Enchantment Effects for " + ItaliansSpecialty.MOD_ID);
    }
}
