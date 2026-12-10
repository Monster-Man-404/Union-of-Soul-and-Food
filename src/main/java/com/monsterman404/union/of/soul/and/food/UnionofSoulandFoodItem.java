package com.monsterman404.union.of.soul.and.food;

import net.minecraft.core.component.DataComponents;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class UnionofSoulandFoodItem {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(UnionofSoulandFood.MOD_ID);

    public static final FoodProperties SOUL_FOOD = new FoodProperties.Builder()
            .nutrition(-8)
            .alwaysEdible()
            .build();
    public static final FoodProperties PURIFIED_FOOD_SOUL = new FoodProperties.Builder()
            .nutrition(4)
            .effect(new MobEffectInstance(MobEffects.REGENERATION, 600, 0), 0.45f)
            .alwaysEdible()
            .build();
    public static final FoodProperties SOUL_FOOD_SOUP = new FoodProperties.Builder()
            .nutrition(8)
            .effect(new MobEffectInstance(MobEffects.ABSORPTION, 2400, 1), 1.0f)
            .effect(new MobEffectInstance(MobEffects.REGENERATION, 600, 0), 0.75f)
            .effect(new MobEffectInstance(MobEffects.DIG_SPEED, 450, 0), 0.99f)
            .alwaysEdible()
            .saturationModifier(0.4F)
            .build();
    public static final FoodProperties ENCHANTED_SOUL_FOOD_SOUP = new FoodProperties.Builder()
            .nutrition(12)
            .effect(new MobEffectInstance(MobEffects.ABSORPTION, 4800, 3), 1.0f)
            .effect(new MobEffectInstance(MobEffects.REGENERATION, 600, 1), 0.75f)
            .effect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 1000, 2), 1.0f)
            .effect(new MobEffectInstance(MobEffects.JUMP, 1000, 1), 2)
            .effect(new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 1200, 0), 1.0f)
            .alwaysEdible()
            .saturationModifier(0.6F)
            .build();
    public static final FoodProperties LCE_OF_THE_SOUL_FOOD = new FoodProperties.Builder()
            .nutrition(5)
            .alwaysEdible()
            .saturationModifier(0.3F)
            .build();

    public static final Supplier<Item> SOUL = ITEMS.registerItem(
            "soul",
            Item::new,
            new Item.Properties().food(SOUL_FOOD)
    );
    public static final Supplier<Item> PURIFIED_SOUL = ITEMS.registerItem(
            "purified_soul",
            Item::new,
            new Item.Properties().food(PURIFIED_FOOD_SOUL)
    );
    public static final Supplier<Item> SOUL_SOUP = ITEMS.registerItem(
            "soul_soup",
            Item::new,
            new Item.Properties().food(SOUL_FOOD_SOUP)
                    .rarity(Rarity.RARE)
    );
    public static final Supplier<Item> ENCHANTED_SOUL_SOUP = ITEMS.registerItem(
            "enchanted_soul_soup",
            Item::new,
            new Item.Properties().food(ENCHANTED_SOUL_FOOD_SOUP)
                    .component(DataComponents.ENCHANTMENT_GLINT_OVERRIDE, true)
                    .rarity(Rarity.EPIC)
    );
    public static final Supplier<Item> LCE_OF_THE_SOUL = ITEMS.registerItem(
            "lce_of_the_soul",
            properties -> new Freezesduetoice(properties, 300),
            new Item.Properties().food(LCE_OF_THE_SOUL_FOOD)
    );
}
