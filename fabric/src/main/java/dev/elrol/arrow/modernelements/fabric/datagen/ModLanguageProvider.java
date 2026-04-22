package dev.elrol.arrow.modernelements.fabric.datagen;

import dev.architectury.registry.registries.RegistrySupplier;
import dev.elrol.arrow.modernelements.ModernElements;
import dev.elrol.arrow.modernelements.libs.MEConstants;
import dev.elrol.arrow.modernelements.registries.GasesRegistry;
import dev.elrol.arrow.modernelements.registries.LiquidsRegistry;
import dev.elrol.arrow.modernelements.registries.SolidsRegistry;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.material.Fluid;

import java.util.concurrent.CompletableFuture;

public class ModLanguageProvider extends FabricLanguageProvider {

    public ModLanguageProvider(FabricDataOutput dataOutput, CompletableFuture<HolderLookup.Provider> registryLookup) {
        super(dataOutput, registryLookup);
    }

    @Override
    public void generateTranslations(HolderLookup.Provider provider, TranslationBuilder translationBuilder) {
        ModernElements.getInstance().getElementRegistry().getElements().values().forEach(supplier -> translateItem(supplier, translationBuilder));
        ModernElements.getInstance().getCompoundRegistry().getCompounds().values().forEach(list -> list.forEach(supplier -> translateItem(supplier, translationBuilder)));
        SolidsRegistry.getAllItems().forEach(supplier -> translateSolids(supplier, translationBuilder));
        //SolidsRegistry.getAllBlocks().forEach(supplier -> translateBlock(supplier, translationBuilder));

        LiquidsRegistry.getItems().values().forEach(supplier -> translateItem(supplier, translationBuilder));
        LiquidsRegistry.getFluids().values().forEach(supplier -> translateFluid(supplier, translationBuilder));
        GasesRegistry.getItems().values().forEach(supplier -> translateItem(supplier, translationBuilder));
        GasesRegistry.getGases().values().forEach(supplier -> translateGas(supplier, translationBuilder));


        translationBuilder.add("item.modernelements.dust_jar_empty",                "Dust Jar");
        translationBuilder.add("item.modernelements.fluid_vial_empty",              "Fluid Vial");
        translationBuilder.add("item.modernelements.gas_cylinder_empty",            "Gas Cylinder");
        translationBuilder.add("item.modernelements.radioactive_cask_empty",        "Radioactive Cask");

        translationBuilder.add("item.modernelements.erlenmeyer_flask_empty",        "Erlenmeyer Flask");
        translationBuilder.add("item.modernelements.crucible_empty",                "Crucible");
        translationBuilder.add("item.modernelements.beaker_empty",                  "Beaker");
        translationBuilder.add("item.modernelements.amber_bottle_empty",            "Amber Bottle");
        translationBuilder.add("item.modernelements.round_bottom_flask_empty",      "Round Bottom Flask");
        translationBuilder.add("item.modernelements.petri_dish_empty",              "Petri Dish");
        translationBuilder.add("item.modernelements.test_tube_empty",               "Test Tube");
        translationBuilder.add("item.modernelements.canister_empty" ,               "Canister");

        // Groups
        translationBuilder.add("itemGroup.modernelements.elements",     "ME - Elements");
        translationBuilder.add("itemGroup.modernelements.items",        "ME - Items");

        translationBuilder.add("itemGroup.modernelements.acid_compounds",       "ME - Acid Compounds");
        translationBuilder.add("itemGroup.modernelements.alloy_compounds",      "ME - Alloy Compounds");
        translationBuilder.add("itemGroup.modernelements.base_compounds",       "ME - Base Compounds");
        translationBuilder.add("itemGroup.modernelements.halide_compounds",     "ME - Halide Compounds");
        translationBuilder.add("itemGroup.modernelements.ion_compounds",        "ME - Ion Compounds");
        translationBuilder.add("itemGroup.modernelements.organic_compounds",    "ME - Organic Compounds");
        translationBuilder.add("itemGroup.modernelements.oxide_compounds",      "ME - Oxide Compounds");
        translationBuilder.add("itemGroup.modernelements.salt_compounds",       "ME - Salt Compounds");

        translationBuilder.add("itemGroup.modernelements.solids",               "MC - Solid Chemicals");
        translationBuilder.add("itemGroup.modernelements.liquids",              "MC - Liquid Chemicals");
        translationBuilder.add("itemGroup.modernelements.gases",                "MC - Gas Chemicals");

        translationBuilder.add("tooltip.modernelements.symbol", "Symbol: %s");
        translationBuilder.add("tooltip.modernelements.atomicNumber", "Atomic Number: %s");
    }

    private static void translateFluid(RegistrySupplier<Fluid> supplier, TranslationBuilder translationBuilder) {
        Fluid fluid = supplier.get();
        String name = supplier.getId().getPath().replace("_fluid", "");

        String[] split = name.split("_");
        StringBuilder builder = new StringBuilder();
        for (String s : split) {
            if(s.isEmpty()) continue;
            if(!builder.isEmpty()) builder.append(' ');
            builder.append(s.substring(0, 1).toUpperCase())
                    .append(s.substring(1).toLowerCase());
        }
        builder.append(" (Liquid)");

        name = MEConstants.MOD_ID + ".fluid." + name;
        System.out.println("Translating Fluid name: " + name + " into translation: " + builder);

        translationBuilder.add(name, builder.toString());
    }

    private static void translateGas(RegistrySupplier<Fluid> supplier, TranslationBuilder translationBuilder) {
        Fluid gas = supplier.get();
        String name = supplier.getId().getPath().replace("_gas", "");

        String[] split = name.split("_");
        StringBuilder builder = new StringBuilder();
        for (String s : split) {
            if(s.isEmpty()) continue;
            if(!builder.isEmpty()) builder.append(' ');
            builder.append(s.substring(0, 1).toUpperCase())
                    .append(s.substring(1).toLowerCase());
        }
        builder.append(" (Gas)");

        name = MEConstants.MOD_ID + ".gas." + name;
        System.out.println("Translating Fluid name: " + name + " into translation: " + builder);

        translationBuilder.add(name, builder.toString());
    }

    private static void translateBlock(RegistrySupplier<Block> supplier, TranslationBuilder translationBuilder) {
        String name = supplier.getId().getPath();
        String[] split = name.split("_");
        StringBuilder builder = new StringBuilder();
        for (String s : split) {
            if(s.isEmpty()) continue;
            if(!builder.isEmpty()) builder.append(" ");
            builder.append(s.substring(0, 1).toUpperCase()).append(s.substring(1));
        }
        translationBuilder.add(supplier.get(), builder.toString());
    }

    private static void translateSolids(RegistrySupplier<Item> supplier, TranslationBuilder translationBuilder) {
        String name = supplier.getId().getPath();
        String[] split = name.split("_");
        StringBuilder builder = new StringBuilder();
        for (String s : split) {
            if(s.isEmpty()) continue;
            if(!builder.isEmpty()) builder.append(" ");
            builder.append(s.substring(0, 1).toUpperCase())
                    .append(s.substring(1));
        }
        builder.append(" (Solid)");
        translationBuilder.add(supplier.get(), builder.toString());
    }

    private static void translateItem(RegistrySupplier<Item> supplier, TranslationBuilder translationBuilder) {
        String name = supplier.getId().getPath();
        String[] split = name.split("_");
        StringBuilder builder = new StringBuilder();
        for (String s : split) {
            if(s.isEmpty()) continue;
            if(!builder.isEmpty()) builder.append(" ");
            builder.append(s.substring(0, 1).toUpperCase()).append(s.substring(1));
        }
        translationBuilder.add(supplier.get(), builder.toString());
    }
}
