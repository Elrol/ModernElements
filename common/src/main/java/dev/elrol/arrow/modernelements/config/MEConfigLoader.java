package dev.elrol.arrow.modernelements.config;

import dev.elrol.arrow.modernelements.data.TempUnit;
import me.shedaniel.clothconfig2.api.ConfigBuilder;
import me.shedaniel.clothconfig2.api.ConfigCategory;
import me.shedaniel.clothconfig2.api.ConfigEntryBuilder;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class MEConfigLoader {

    public static Screen createScreen(Screen parent) {
        ConfigBuilder builder = ConfigBuilder.create()
                .setParentScreen(parent)
                .setTitle(Component.literal("Modern Elements Settings"));

        ConfigCategory general = builder.getOrCreateCategory(Component.literal("General"));
        ConfigEntryBuilder entryBuilder = builder.entryBuilder();

        general.addEntry(entryBuilder.startEnumSelector(
                Component.literal("Temperature Unit"),
                TempUnit.class,
                MEClientConfig.selectedUnit)
                .setDefaultValue(TempUnit.CELSIUS)
                .setSaveConsumer(newValue -> MEClientConfig.selectedUnit = newValue)
                .build());
        builder.setSavingRunnable(MEClientConfig::save);

        return builder.build();
    }

}
