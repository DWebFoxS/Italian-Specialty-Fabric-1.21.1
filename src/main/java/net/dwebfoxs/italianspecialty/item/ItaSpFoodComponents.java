package net.dwebfoxs.italianspecialty.item;

import net.minecraft.component.type.FoodComponent;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;

public class ItaSpFoodComponents {
    public static final FoodComponent TOMATO = new FoodComponent.Builder().nutrition(3).saturationModifier(0.6f).build();
    public static final FoodComponent ONION = new FoodComponent.Builder().nutrition(3).saturationModifier(0.4f).build();
    public static final FoodComponent CHILLY_PEPPER = new FoodComponent.Builder().nutrition(2).saturationModifier(0.3f)
            .statusEffect(new StatusEffectInstance(StatusEffects.SPEED, 60), 0.50f).build();
    public static final FoodComponent MOZZARELLA = new FoodComponent.Builder().nutrition(5).saturationModifier(0.5f).build();
    public static final FoodComponent MOZZARELLA_SLICE = new FoodComponent.Builder().nutrition(2).saturationModifier(0.3f).build();
    public static final FoodComponent SPICY_SALAMI_SLICE = new FoodComponent.Builder().nutrition(1).saturationModifier(0.2f).build();
    public static final FoodComponent SAUTEED_MUSHROOM = new FoodComponent.Builder().nutrition(2).saturationModifier(0.3f).build();
    public static final FoodComponent RAW_HAM = new FoodComponent.Builder().nutrition(2).saturationModifier(0.5f).build();
    public static final FoodComponent COOKED_HAM_SLICE = new FoodComponent.Builder().nutrition(3).saturationModifier(0.6f).build();
    public static final FoodComponent RAW_TUNA = new FoodComponent.Builder().nutrition(2).saturationModifier(0.25f).build();
    public static final FoodComponent RAW_TUNA_FILLET = new FoodComponent.Builder().nutrition(1).saturationModifier(0.2f).build();

    public static final FoodComponent MARGHERITA_SLICE = new FoodComponent.Builder().nutrition(6).saturationModifier(0.8f).build();
    public static final FoodComponent DIAVOLA_SLICE = new FoodComponent.Builder().nutrition(6).saturationModifier(0.8f).build();
    public static final FoodComponent COOKED_HAM_MUSHROOMS_SLICE = new FoodComponent.Builder().nutrition(6).saturationModifier(0.8f).build();
    public static final FoodComponent TUNA_AND_ONION_SLICE = new FoodComponent.Builder().nutrition(6).saturationModifier(0.8f).build();
}