package dev.elrol.arrow.modernelements.libs;

import com.mojang.serialization.JsonOps;
import dev.elrol.arrow.modernelements.ModernElements;
import dev.elrol.arrow.modernelements.data.Formula;
import net.minecraft.data.CachedOutput;
import net.minecraft.data.DataProvider;
import net.minecraft.data.PackOutput;
import org.jetbrains.annotations.NotNull;

import java.util.concurrent.CompletableFuture;
import java.util.stream.Stream;

public class FormulaProvider implements DataProvider {

    private final PackOutput.PathProvider itemPathProvider;
    private final PackOutput.PathProvider fluidPathProvider;

    public FormulaProvider(PackOutput.PathProvider itemPathProvider, PackOutput.PathProvider fluidPathProvider) {
        this.itemPathProvider = itemPathProvider;
        this.fluidPathProvider = fluidPathProvider;
    }

    @Override
    public @NotNull CompletableFuture<?> run(CachedOutput cachedOutput) {
        var itemFutures = ModernElements.getInstance().getFormulaRegistry().getChemicalMap().entrySet()
                .stream()
                .map(entry ->
                        Formula.CODEC.encodeStart(JsonOps.INSTANCE, entry.getValue())
                                .map(json ->
                                        DataProvider.saveStable(cachedOutput, json, itemPathProvider.json(entry.getKey())))
                                .getOrThrow());

        var fluidFutures = ModernElements.getInstance().getFormulaRegistry().getFluidChemicalMap().entrySet()
                .stream()
                .map(entry ->
                        Formula.CODEC.encodeStart(JsonOps.INSTANCE, entry.getValue())
                                .map(json ->
                                        DataProvider.saveStable(cachedOutput, json, fluidPathProvider.json(entry.getKey())))
                                .getOrThrow())
                ;

        return CompletableFuture.allOf(
                Stream.concat(itemFutures, fluidFutures).toArray(CompletableFuture[]::new));
    }

    @Override
    public @NotNull String getName() {
        return "Chemical Formulas";
    }
}
