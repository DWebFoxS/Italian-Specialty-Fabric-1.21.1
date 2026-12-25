package net.dwebfoxs.italianspecialty.util;

import net.dwebfoxs.italianspecialty.item.ItaSpItems;
import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.fabricmc.fabric.api.loot.v3.LootTableEvents;
import net.minecraft.entity.passive.CowEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.loot.LootPool;
import net.minecraft.loot.condition.EntityPropertiesLootCondition;
import net.minecraft.loot.condition.RandomChanceLootCondition;
import net.minecraft.loot.context.LootContext;
import net.minecraft.loot.entry.ItemEntry;
import net.minecraft.loot.function.SetCountLootFunction;
import net.minecraft.loot.provider.number.ConstantLootNumberProvider;
import net.minecraft.loot.provider.number.UniformLootNumberProvider;
import net.minecraft.predicate.entity.EntityEquipmentPredicate;
import net.minecraft.predicate.entity.EntityPredicate;
import net.minecraft.predicate.item.ItemPredicate;
import net.minecraft.util.Identifier;

import java.util.List;

public class ItaSpLootTableModifiers {
    private static final Identifier PIG_ID
            = Identifier.of("minecraft", "entities/pig");
    private static final Identifier COW_ID
            = Identifier.of("minecraft", "entities/cow");
    private static final Identifier SHEEP_ID
            = Identifier.of("minecraft", "entities/sheep");
    private static final List<Identifier> ANIMAL_ID
            = List.of(PIG_ID, COW_ID, SHEEP_ID);

    public static void modifyLootTables() {
        LootTableEvents.MODIFY.register((key, tableBuilder, source, registry) -> {
            if(ANIMAL_ID.contains(key.getValue())) {
                LootPool.Builder poolBuilder = LootPool.builder()
                        .rolls(ConstantLootNumberProvider.create(1))
                        .conditionally(RandomChanceLootCondition.builder(0.30f))
                        .with(ItemEntry.builder(ItaSpItems.GUT))
                        .apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(1.0f, 2.0f)).build());
                tableBuilder.pool(poolBuilder.build());
            }
            if(PIG_ID.equals(key.getValue())) {
                LootPool.Builder hamPool = LootPool.builder()
                        .rolls(ConstantLootNumberProvider.create(1))
                        .conditionally(RandomChanceLootCondition.builder(1.0f))
                        .conditionally(EntityPropertiesLootCondition.builder(
                                LootContext.EntityTarget.ATTACKER,
                                EntityPredicate.Builder.create().equipment(EntityEquipmentPredicate.Builder.create().mainhand(ItemPredicate.Builder.create().tag(ItaSpTags.Items.KNIVES)))))
                        .with(ItemEntry.builder(ItaSpItems.RAW_HAM))
                        .apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(1.0f, 1.0f)).build());
                tableBuilder.pool(hamPool.build());
            }
        });
        ServerLivingEntityEvents.AFTER_DEATH.register((entity, damageSource) -> {
            if(entity instanceof CowEntity cow && cow.isBaby()) {
                cow.dropStack(new ItemStack(ItaSpItems.ABOMASUM));
            }
        });
    }
}