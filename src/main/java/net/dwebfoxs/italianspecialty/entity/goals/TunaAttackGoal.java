package net.dwebfoxs.italianspecialty.entity.goals;

import net.dwebfoxs.italianspecialty.entity.custom.TunaEntity;
import net.minecraft.entity.ai.goal.MeleeAttackGoal;

public class TunaAttackGoal extends MeleeAttackGoal {
    private final TunaEntity tuna;
    private int ticks;

    public TunaAttackGoal(TunaEntity tuna, double speed, boolean pauseWhenMobIdle) {
        super(tuna, speed, pauseWhenMobIdle);
        this.tuna = tuna;
    }

    @Override
    public void start() {
        super.start();
        this.ticks = 0;
    }

    @Override
    public void stop() {
        super.stop();
        this.tuna.setAttacking(false);
    }

    @Override
    public void tick() {
        super.tick();
        this.ticks++;
        if (this.ticks >= 5 && this.getCooldown() < this.getMaxCooldown() / 2) {
            this.tuna.setAttacking(true);
        } else {
            this.tuna.setAttacking(false);
        }
    }
}
