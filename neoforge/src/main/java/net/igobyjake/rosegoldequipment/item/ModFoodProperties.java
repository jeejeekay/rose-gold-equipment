package net.igobyjake.rosegoldequipment.item;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;

public class ModFoodProperties {
    public static final FoodProperties ROSE_GILDED_BEETROOT = new FoodProperties.Builder().nutrition(6).saturationModifier(.6f).alwaysEdible()
            .effect(new MobEffectInstance(MobEffects.REGENERATION, 6, 10), 1.0f)
            .effect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, 400, 0), 1.0F)
            .build();

    public static final FoodProperties ROSEY_BEETROOT_STEW = stew();

    private static FoodProperties stew() {
        return new FoodProperties.Builder().nutrition(14).saturationModifier(1.0f).alwaysEdible()
                .effect(new MobEffectInstance(MobEffects.HEAL, 1, 2), 1.0f)
                .effect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, 1200, 1), 1.0F)
                .effect(new MobEffectInstance(MobEffects.DIG_SPEED, 1200, 1), 1.0F)
                .effect(new MobEffectInstance(MobEffects.REGENERATION, 400, 1), 1.0F)
                .build();
    }

    /** Omelette, partial omelette and crumbs: same food (each leaves the next stage, see ModItems). */
    public static final FoodProperties OMELETTE = omelette();

    private static FoodProperties omelette() {
        return new FoodProperties.Builder().nutrition(5).saturationModifier(.4f).alwaysEdible()
                .effect(new MobEffectInstance(MobEffects.REGENERATION, 6, 10), 1.0f)
                .effect(new MobEffectInstance(MobEffects.DIG_SPEED, 800, 1), 1.0F)
                .build();
    }

    public static final FoodProperties JELLY = jelly().build();

    private static FoodProperties.Builder jelly() {
        return new FoodProperties.Builder().nutrition(8).saturationModifier(1.2f).alwaysEdible()
                .effect(new MobEffectInstance(MobEffects.REGENERATION, 6, 10), 1.0f)
                .effect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 800, 1), 1.0F);
    }

    public static final FoodProperties ROSE_GILDED_MUSHROOM = new FoodProperties.Builder().nutrition(2).saturationModifier(.2f).alwaysEdible().fast()
            .effect(new MobEffectInstance(MobEffects.REGENERATION, 2, 10), 1.0f)
            .build();

    public static final FoodProperties ROSE_GILDED_COOKIE = new FoodProperties.Builder().nutrition(2).saturationModifier(.4f).alwaysEdible().fast()
            .effect(new MobEffectInstance(MobEffects.REGENERATION, 2, 10), 1.0f)
            .effect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 300, 0), 1.0F)
            .build();
}
