package dev.elrol.arrow.modernelements.fabric.datagen;

import dev.elrol.arrow.modernelements.registries.GasesRegistry;
import dev.elrol.arrow.modernelements.registries.LiquidsRegistry;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.FluidTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.material.Fluid;

import java.util.concurrent.CompletableFuture;

public class ModFluidTagProvider extends FabricTagProvider.FluidTagProvider {

    private static final TagKey<Fluid> C_FLUIDS = TagKey.create(Registries.FLUID, ResourceLocation.fromNamespaceAndPath("c", "fluids"));
    private static final TagKey<Fluid> FORGE_FLUIDS = TagKey.create(Registries.FLUID, ResourceLocation.fromNamespaceAndPath("forge", "fluids"));

    public ModFluidTagProvider(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> completableFuture) {
        super(output, completableFuture);
    }

    @Override
    protected void addTags(HolderLookup.Provider wrapperLookup) {
        var cFluids = getOrCreateTagBuilder(C_FLUIDS);
        var forgeFluids = getOrCreateTagBuilder(FORGE_FLUIDS);

        LiquidsRegistry.getFluids().values().forEach((supplier) -> {
            cFluids.add(supplier.get());
            forgeFluids.add(supplier.get());
        });
        LiquidsRegistry.getFlowingFluids().values().forEach((supplier) -> {
            cFluids.add(supplier.get());
            forgeFluids.add(supplier.get());
        });

        GasesRegistry.getGases().values().forEach((supplier) -> {
            cFluids.add(supplier.get());
            forgeFluids.add(supplier.get());
        });
        GasesRegistry.getFlowingGases().values().forEach((supplier) -> {
            cFluids.add(supplier.get());
            forgeFluids.add(supplier.get());
        });
    }
}
