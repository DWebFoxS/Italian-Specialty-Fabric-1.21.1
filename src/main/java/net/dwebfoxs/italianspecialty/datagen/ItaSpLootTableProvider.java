package net.dwebfoxs.italianspecialty.datagen;

import net.dwebfoxs.italianspecialty.block.ItaSpBlocks;
import net.dwebfoxs.italianspecialty.block.custom.BasilCropBlock;
import net.dwebfoxs.italianspecialty.block.custom.ChilliPepperCropBlock;
import net.dwebfoxs.italianspecialty.block.custom.OnionCropBlock;
import net.dwebfoxs.italianspecialty.block.custom.TomatoCropBlock;
import net.dwebfoxs.italianspecialty.item.ItaSpItems;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootTableProvider;
import net.minecraft.block.Block;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.entity.EntityType;
import net.minecraft.item.Item;
import net.minecraft.loot.LootPool;
import net.minecraft.loot.LootTable;
import net.minecraft.loot.condition.BlockStatePropertyLootCondition;
import net.minecraft.loot.condition.TableBonusLootCondition;
import net.minecraft.loot.entry.ItemEntry;
import net.minecraft.loot.entry.LeafEntry;
import net.minecraft.loot.function.ApplyBonusLootFunction;
import net.minecraft.loot.function.CopyComponentsLootFunction;
import net.minecraft.loot.function.SetCountLootFunction;
import net.minecraft.loot.provider.number.ConstantLootNumberProvider;
import net.minecraft.loot.provider.number.UniformLootNumberProvider;
import net.minecraft.predicate.StatePredicate;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.RegistryWrapper;

import java.util.concurrent.CompletableFuture;

public class ItaSpLootTableProvider extends FabricBlockLootTableProvider {
    public ItaSpLootTableProvider(FabricDataOutput dataOutput, CompletableFuture<RegistryWrapper.WrapperLookup> registryLookup) {
        super(dataOutput, registryLookup);
    }

    @Override
    public void generate() {
        addDrop(ItaSpBlocks.SALT_ORE, multipleOreDrops(ItaSpBlocks.SALT_ORE, ItaSpItems.SALT, 3, 5));
        addDrop(ItaSpBlocks.SALT_BLOCK);
        addDrop(ItaSpBlocks.SALT_LANTERN);
        addDrop(ItaSpBlocks.SALTED_ABOMASUM);
        addDrop(ItaSpBlocks.DRIED_ABOMASUM);

        BlockStatePropertyLootCondition.Builder builder2 = BlockStatePropertyLootCondition.builder(ItaSpBlocks.TOMATO_CROP)
                .properties(StatePredicate.Builder.create().exactMatch(TomatoCropBlock.AGE, TomatoCropBlock.MAX_AGE));
        addDrop(ItaSpBlocks.TOMATO_CROP, applyExplosionDecay(ItaSpBlocks.TOMATO_CROP, LootTable.builder()
                .pool(LootPool.builder().with(ItemEntry.builder(ItaSpItems.TOMATO).conditionally(builder2)
                                .apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(3.0f, 5.0f)))
                                .alternatively(ItemEntry.builder(ItaSpItems.TOMATO_SEEDS))))));

        BlockStatePropertyLootCondition.Builder basilCrop = BlockStatePropertyLootCondition.builder(ItaSpBlocks.BASIL_CROP)
                .properties(StatePredicate.Builder.create().exactMatch(BasilCropBlock.AGE, BasilCropBlock.MAX_AGE));
        addDrop(ItaSpBlocks.BASIL_CROP, applyExplosionDecay(ItaSpBlocks.BASIL_CROP, LootTable.builder()
                .pool(LootPool.builder().with(ItemEntry.builder(ItaSpItems.BASIL_LEAF).conditionally(basilCrop)
                                .apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(2.0f, 6.0f)))
                                .alternatively(ItemEntry.builder(ItaSpItems.BASIL_LEAF))))));

        BlockStatePropertyLootCondition.Builder onionCrop = BlockStatePropertyLootCondition.builder(ItaSpBlocks.ONION_CROP)
                .properties(StatePredicate.Builder.create().exactMatch(OnionCropBlock.AGE, OnionCropBlock.MAX_AGE));
        addDrop(ItaSpBlocks.ONION_CROP, applyExplosionDecay(ItaSpBlocks.ONION_CROP, LootTable.builder()
                .pool(LootPool.builder().with(ItemEntry.builder(ItaSpItems.ONION).conditionally(onionCrop)
                                .apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(2.0f, 3.0f)))
                                .alternatively(ItemEntry.builder(ItaSpItems.ONION))))));

        BlockStatePropertyLootCondition.Builder chilliCrop = BlockStatePropertyLootCondition.builder(ItaSpBlocks.CHILLI_PEPPER_CROP)
                .properties(StatePredicate.Builder.create().exactMatch(ChilliPepperCropBlock.AGE, ChilliPepperCropBlock.MAX_AGE));
        this.addDrop(ItaSpBlocks.CHILLI_PEPPER_CROP, this.cropDrops(ItaSpBlocks.CHILLI_PEPPER_CROP, ItaSpItems.CHILLI_PEPPER, ItaSpItems.CHILLI_PEPPER_SEEDS, chilliCrop));

        this.addDrop(ItaSpBlocks.WILD_BASIL, block -> this.applyExplosionDecay(block, LootTable.builder().pool(LootPool.builder()
                .with(ItemEntry.builder(ItaSpItems.BASIL_LEAF))
                .apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(2.0F, 6.0F))))));
        this.addDrop(ItaSpBlocks.WILD_TOMATO, block -> this.applyExplosionDecay(block, LootTable.builder().pool(LootPool.builder()
                .with(ItemEntry.builder(ItaSpItems.TOMATO))
                .apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(1.0F, 4.0F))))));

        addDrop(ItaSpBlocks.OLIVE_LOG);
        addDrop(ItaSpBlocks.OLIVE_WOOD);
        addDrop(ItaSpBlocks.STRIPPED_OLIVE_LOG);
        addDrop(ItaSpBlocks.STRIPPED_OLIVE_WOOD);
        addDrop(ItaSpBlocks.OLIVE_PLANKS);
        addDrop(ItaSpBlocks.OLIVE_SAPLING);
        addDrop(ItaSpBlocks.OLIVE_LEAVES, oliveLeavesDrops(ItaSpBlocks.OLIVE_LEAVES, ItaSpBlocks.OLIVE_SAPLING, 1, 3, 0.05f, 0.0625f, 0.083333336f, 0.1f));

        addDrop(ItaSpBlocks.OLIVE_OIL_BOTTLE);
        addDrop(ItaSpBlocks.RAW_PIZZA_DOUGH);
        addDrop(ItaSpBlocks.RAW_PIZZA, shulkerBoxDrops(ItaSpBlocks.RAW_PIZZA));

        addDrop(ItaSpBlocks.COOKING_POT);
        addDrop(ItaSpBlocks.WOOD_FIRED_OVEN);
        addDrop(ItaSpBlocks.CUTTING_BOARD);
        addDrop(ItaSpBlocks.FRYING_PAN, LootTable.builder()
                .pool(addSurvivesExplosionCondition(ItaSpBlocks.FRYING_PAN, LootPool.builder()
                        .rolls(ConstantLootNumberProvider.create(1.0f))
                        .with(ItemEntry.builder(ItaSpBlocks.FRYING_PAN)
                                .apply(CopyComponentsLootFunction.builder(CopyComponentsLootFunction.Source.BLOCK_ENTITY)
                                        .include(DataComponentTypes.DAMAGE))))));
    }

    public LootTable.Builder multipleOreDrops(Block drop, Item item, float minDrops, float maxDrops) {
        RegistryWrapper.Impl<Enchantment> impl = this.registryLookup.getWrapperOrThrow(RegistryKeys.ENCHANTMENT);
        return this.dropsWithSilkTouch(drop, this.applyExplosionDecay(drop, ((LeafEntry.Builder<?>)
                ItemEntry.builder(item).apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(minDrops, maxDrops))))
                .apply(ApplyBonusLootFunction.oreDrops(impl.getOrThrow(Enchantments.FORTUNE)))));
    }

    public LootTable.Builder oliveLeavesDrops(Block leaves, Block sapling, float minDrops, float maxDrops, float... saplingChance) {
        RegistryWrapper.Impl<Enchantment> impl = this.registryLookup.getWrapperOrThrow(RegistryKeys.ENCHANTMENT);
        return this.leavesDrops(leaves, sapling, saplingChance)
                .pool(LootPool.builder()
                        .rolls(ConstantLootNumberProvider.create(1.0F))
                        .conditionally(this.createWithoutShearsOrSilkTouchCondition())
                        .with(((LeafEntry.Builder<?>) this.addSurvivesExplosionCondition(leaves,
                                ItemEntry.builder(ItaSpItems.OLIVES).apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(minDrops, maxDrops)))))
                                .conditionally(TableBonusLootCondition.builder(impl.getOrThrow(Enchantments.FORTUNE), 0.05F, 0.0625F, 0.08333334F, 0.1F))));
    }
}
