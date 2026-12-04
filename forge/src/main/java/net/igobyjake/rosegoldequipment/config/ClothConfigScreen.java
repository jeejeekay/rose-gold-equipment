package net.igobyjake.rosegoldequipment.config;

import me.shedaniel.clothconfig2.api.ConfigBuilder;
import me.shedaniel.clothconfig2.api.ConfigCategory;
import me.shedaniel.clothconfig2.api.ConfigEntryBuilder;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

/** The in-game settings screen, drawn by Cloth Config (same as on Fabric). Only loaded when Cloth Config is installed. */
public final class ClothConfigScreen {
    private ClothConfigScreen() {}

    public static Screen create(Screen parent) {
        ConfigBuilder builder = ConfigBuilder.create()
                .setParentScreen(parent)
                .setTitle(Component.translatable("rosegoldequipment.configuration.title"))
                .setSavingRunnable(ModConfigs::save);
        ConfigEntryBuilder entries = builder.entryBuilder();
        ConfigCategory general = builder.getOrCreateCategory(Component.translatable("rosegoldequipment.configuration.section.general"));

        general.addEntry(entries.startDoubleField(Component.translatable("rosegoldequipment.configuration.bonus_attack_damage"), RgeConfig.bonusAttackDamage)
                .setDefaultValue(RgeConfig.DEFAULT_BONUS_ATTACK_DAMAGE)
                .setMin(RgeConfig.MIN_BONUS_ATTACK_DAMAGE).setMax(RgeConfig.MAX_BONUS_ATTACK_DAMAGE)
                .setTooltip(Component.translatable("rosegoldequipment.configuration.bonus_attack_damage.tooltip"))
                .setSaveConsumer(value -> RgeConfig.bonusAttackDamage = value)
                .requireRestart()
                .build());
        general.addEntry(entries.startBooleanToggle(Component.translatable("rosegoldequipment.configuration.not_hungry"), RgeConfig.notHungry)
                .setDefaultValue(false)
                .setTooltip(Component.translatable("rosegoldequipment.configuration.not_hungry.tooltip"))
                .setSaveConsumer(value -> RgeConfig.notHungry = value)
                .requireRestart()
                .build());
        general.addEntry(entries.startBooleanToggle(Component.translatable("rosegoldequipment.configuration.rose_diamonds"), RgeConfig.roseDiamonds)
                .setDefaultValue(false)
                .setTooltip(Component.translatable("rosegoldequipment.configuration.rose_diamonds.tooltip"))
                .setSaveConsumer(value -> RgeConfig.roseDiamonds = value)
                .requireRestart()
                .build());
        return builder.build();
    }
}
