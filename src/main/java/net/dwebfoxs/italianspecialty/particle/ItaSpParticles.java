package net.dwebfoxs.italianspecialty.particle;

import net.dwebfoxs.italianspecialty.ItaliansSpecialty;
import net.fabricmc.fabric.api.particle.v1.FabricParticleTypes;
import net.minecraft.particle.SimpleParticleType;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ItaSpParticles {
    public static final SimpleParticleType BLEEDING_PARTICLE =
            registerParticle("bleeding_particle", FabricParticleTypes.simple());

    private static SimpleParticleType registerParticle(String name, SimpleParticleType particleType) {
        return Registry.register(Registries.PARTICLE_TYPE, Identifier.of(ItaliansSpecialty.MOD_ID, name), particleType);
    }

    public static void registerParticles() {
        ItaliansSpecialty.LOGGER.info("Registering Particles for " + ItaliansSpecialty.MOD_ID);
    }
}
