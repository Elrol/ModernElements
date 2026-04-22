package dev.elrol.arrow.modernelements.api.registries;

import dev.architectury.registry.registries.RegistrySupplier;
import dev.elrol.arrow.modernelements.data.Formula;
import dev.elrol.arrow.modernelements.network.FormulaSyncPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.material.Fluid;
import org.jetbrains.annotations.NotNull;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public interface IFormulaRegistry {

    void init();

    void loadJsonData();

    void register(@NotNull RegistrySupplier<? extends Item> itemSupplier, @NotNull Formula formula);
    void register(@NotNull String id, @NotNull Formula formula);
    void register(@NotNull ResourceLocation id, @NotNull Formula formula);
    void register(@NotNull Item item, @NotNull Formula formula);

    void registerFluid(@NotNull RegistrySupplier<? extends Fluid> fluidSupplier, @NotNull Formula formula);
    void registerFluid(@NotNull String id, @NotNull Formula formula);
    void registerFluid(@NotNull ResourceLocation id, @NotNull Formula formula);
    void registerFluid(@NotNull Fluid fluid, @NotNull Formula formula);

    @NotNull Formula get(Item item);
    @NotNull Formula get(@NotNull String id);
    @NotNull Formula get(@NotNull ResourceLocation id);
    @NotNull Formula get(@NotNull ResourceLocation id, Set<ResourceLocation> visited);

    @NotNull Formula getFluid(@NotNull Fluid fluid);
    @NotNull Formula getFluid(@NotNull String id);
    @NotNull Formula getFluid(@NotNull ResourceLocation id);
    @NotNull Formula getFluid(@NotNull ResourceLocation id, Set<ResourceLocation> visited);

    void syncToPlayer(ServerPlayer player);

    @NotNull HashMap<ResourceLocation, Formula> getChemicalMap();
    @NotNull HashMap<ResourceLocation, Formula> getFluidChemicalMap();

    void loadFormulaPayload(FormulaSyncPayload payload);

    boolean hasItemFormula(String id);
    boolean hasItemFormula(ResourceLocation id);
    boolean hasFluidFormula(String id);
    boolean hasFluidFormula(ResourceLocation id);

    void clear();
}
