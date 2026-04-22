package dev.elrol.arrow.modernelements.config;

import dev.elrol.arrow.modernelements.data.TempUnit;
import dev.elrol.arrow.modernelements.libs.MEConstants;

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;

public class MEClientConfig {

    private static Path configPath;

    public static TempUnit selectedUnit = TempUnit.CELSIUS;
    public static boolean colorfulChemicals;
    public static boolean advancedTooltip;

    public static void init(Path path) {
        configPath = path.resolve("modern-elements.client.json");
        load();
    }

    public static void load() {
        if(!Files.exists(configPath)) {
            save();
            return;
        }

        try (Reader reader = Files.newBufferedReader(configPath)) {
            ConfigData data = MEConstants.GSON.fromJson(reader, ConfigData.class);
            if(data != null) {
                selectedUnit = data.selectedUnit;
                colorfulChemicals = data.colorfulChemicals;
                advancedTooltip = data.advancedTooltip;
            }
        } catch(IOException e) {
            e.printStackTrace();
        }
    }

    public static void save() {
        if(configPath == null) return;

        try {
            Files.createDirectories(configPath.getParent());
            try (Writer writer = Files.newBufferedWriter(configPath)) {
                ConfigData data = new ConfigData();
                data.selectedUnit = selectedUnit;
                data.colorfulChemicals = colorfulChemicals;
                data.advancedTooltip = advancedTooltip;

                MEConstants.GSON.toJson(data, writer);
            } catch (IOException e) {
                e.printStackTrace();
            }
        } catch(IOException e) {
            e.printStackTrace();
        }
    }

    private static class ConfigData {
        TempUnit selectedUnit = TempUnit.CELSIUS;
        boolean colorfulChemicals = true;
        boolean advancedTooltip = false;
    }

}
