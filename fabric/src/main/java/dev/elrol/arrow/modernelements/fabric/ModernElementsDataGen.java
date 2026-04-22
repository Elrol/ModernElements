package dev.elrol.arrow.modernelements.fabric;

import dev.elrol.arrow.modernelements.fabric.datagen.ModFluidTagProvider;
import dev.elrol.arrow.modernelements.fabric.datagen.ModLanguageProvider;
import dev.elrol.arrow.modernelements.fabric.datagen.ModModelProvider;
import dev.elrol.arrow.modernelements.fabric.datagen.ModRecipeProvider;
import dev.elrol.arrow.modernelements.libs.FormulaProvider;
import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import net.minecraft.data.PackOutput;

public class ModernElementsDataGen implements DataGeneratorEntrypoint {

    @Override
    public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator) {
        FabricDataGenerator.Pack pack = fabricDataGenerator.createPack();

        pack.addProvider(ModModelProvider::new);
        pack.addProvider(ModLanguageProvider::new);
        pack.addProvider(ModFluidTagProvider::new);
        pack.addProvider(ModRecipeProvider::new);

        pack.addProvider((output, registriesFuture) ->
                new FormulaProvider(
                        output.createPathProvider(PackOutput.Target.DATA_PACK, "formulas/item"),
                        output.createPathProvider(PackOutput.Target.DATA_PACK, "formulas/fluid")
        ));
    }
}
