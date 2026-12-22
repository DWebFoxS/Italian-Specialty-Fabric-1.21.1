package net.dwebfoxs.italianspecialty.enchantment.custom;

import com.mojang.serialization.MapCodec;
import net.dwebfoxs.italianspecialty.effect.ItaSpEffects;
import net.minecraft.enchantment.EnchantmentEffectContext;
import net.minecraft.enchantment.effect.EnchantmentEntityEffect;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.item.ItemStack;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.Vec3d;

public record StabberEnchantmentEffect() implements EnchantmentEntityEffect {
    public static final MapCodec<StabberEnchantmentEffect> CODEC = MapCodec.unit(StabberEnchantmentEffect::new);

    @Override
    public void apply(ServerWorld world, int level, EnchantmentEffectContext context, Entity user, Vec3d pos) {
        int duration = level * 100;
        if(user instanceof LivingEntity target) {
            ItemStack chestPiece = target.getEquippedStack(EquipmentSlot.CHEST);
            if(chestPiece.isEmpty()) {
                target.addStatusEffect(new StatusEffectInstance(ItaSpEffects.BLEEDING,  duration, 0));
            }
        }
    }

    @Override
    public MapCodec<? extends EnchantmentEntityEffect> getCodec() {
        return CODEC;
    }
}