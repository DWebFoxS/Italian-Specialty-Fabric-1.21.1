package net.dwebfoxs.italianspecialty.effect;

import net.dwebfoxs.italianspecialty.particle.ItaSpParticles;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectCategory;
import net.minecraft.server.world.ServerWorld;

public class BleedingEffect extends StatusEffect {
    public BleedingEffect(StatusEffectCategory category, int color) {
        super(category, color);
    }

    @Override
    public boolean applyUpdateEffect(LivingEntity entity, int amplifier) {
        entity.damage(entity.getDamageSources().magic(), 1.0F);
        if (entity.getWorld() instanceof ServerWorld serverWorld) {
            serverWorld.spawnParticles(ItaSpParticles.BLEEDING_PARTICLE, entity.getX(), entity.getBodyY(0.5), entity.getZ(), 1, 0.1, 0.0, 0.1, 0.05);
        }
        return true;
    }

    @Override
    public boolean canApplyUpdateEffect(int duration, int amplifier) {
        int interval = 20;
        return duration % interval == 0;
    }
}
