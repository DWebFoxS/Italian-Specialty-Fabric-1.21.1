package net.dwebfoxs.italianspecialty.util;

import net.dwebfoxs.italianspecialty.item.ItaSpItems;
import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.minecraft.entity.passive.CowEntity;
import net.minecraft.item.ItemStack;

public class ItaSpLootTableModifiers {
    public static void modifyLootTables() {
        ServerLivingEntityEvents.AFTER_DEATH.register((entity, damageSource) -> {
            if(entity instanceof CowEntity cow && cow.isBaby()) {
                cow.dropStack(new ItemStack(ItaSpItems.ABOMASUM));
            }
        });
    }
}