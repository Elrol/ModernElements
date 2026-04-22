package dev.elrol.arrow.modernelements.fabric.datagen;

import dev.architectury.registry.registries.RegistrySupplier;
import dev.elrol.arrow.modernelements.libs.MEConstants;
import dev.elrol.arrow.modernelements.registries.SolidsRegistry;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.data.recipes.ShapelessRecipeBuilder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;

import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends FabricRecipeProvider {

    public ModRecipeProvider(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    public void buildRecipes(RecipeOutput exporter) {
        SolidsRegistry.getAllNuggets().keySet().forEach((name) -> {
            generateRecipe(name, exporter);
        });
    }

    private void generateRecipe(String id, RecipeOutput exporter) {
        RegistrySupplier<Item> nugget = SolidsRegistry.getNugget(id);
        RegistrySupplier<Item> ingot = SolidsRegistry.getIngot(id);
        RegistrySupplier<Item> block = SolidsRegistry.getBlock(id);

        compressItems(nugget, ingot, exporter);
        compressItems(ingot, block, exporter);
        uncompressItems(ingot, nugget, exporter);
        uncompressItems(block, ingot, exporter);
    }

    private void compressItems(RegistrySupplier<Item> in, RegistrySupplier<Item> out, RecipeOutput exporter) {
        String name = in.getId().getPath();
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, out.get())
                .pattern("###")
                .pattern("###")
                .pattern("###")
                .define('#', in.get())
                .unlockedBy("has_" + name, has(in.get()))
                .save(exporter, ResourceLocation.fromNamespaceAndPath(MEConstants.MOD_ID, "compress_" + name));
    }

    private void uncompressItems(RegistrySupplier<Item> in, RegistrySupplier<Item> out, RecipeOutput exporter) {
        String name = in.getId().getPath();
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, out.get(), 9)
                .requires(in.get())
                .unlockedBy("has_" + name, has(in.get()))
                .save(exporter, MEConstants.makeID("uncompress_" + name));
    }
}
