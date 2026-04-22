package dev.elrol.arrow.modernelements.registries;

import com.google.gson.JsonElement;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.JsonOps;
import dev.architectury.networking.NetworkManager;
import dev.architectury.registry.registries.RegistrySupplier;
import dev.elrol.arrow.modernelements.api.events.FormulaRegistryEvent;
import dev.elrol.arrow.modernelements.api.registries.IFormulaRegistry;
import dev.elrol.arrow.modernelements.data.CompoundDefinition;
import dev.elrol.arrow.modernelements.data.Formula;
import dev.elrol.arrow.modernelements.items.CompoundItem;
import dev.elrol.arrow.modernelements.libs.MEConstants;
import dev.elrol.arrow.modernelements.network.FormulaSyncPayload;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.material.Fluid;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

public class FormulaRegistry implements IFormulaRegistry {
    private final Logger LOGGER = LogUtils.getLogger();

    private final HashMap<ResourceLocation, Formula> CHEMICAL_MAP = new HashMap<>();
    private final HashMap<ResourceLocation, Formula> FLUID_CHEMICAL_MAP = new HashMap<>();
    private final List<Path> jsonFiles = new ArrayList<>();

    private final static ResourceLocation AIR = ResourceLocation.withDefaultNamespace("air");

    public void init() {
        LOGGER.info("ModernElements: Initializing Formula Registry 6516516815");

//        register("minecraft", "iron_nugget", new Formula.Builder().chem("iron", 1).build());
//        register("minecraft", "iron_ingot", new Formula.Builder().chem("iron", 9).build());
//        register("minecraft", "iron_block", new Formula.Builder().chem("iron", 81).build());

        FormulaRegistryEvent.EVENT.invoker().register(this);
    }

    public void loadJsonData() {
        jsonFiles.forEach(jsonFile -> {
            try (InputStream is = Files.newInputStream(jsonFile); Reader reader = new InputStreamReader(is, StandardCharsets.UTF_8)) {
                JsonElement element = MEConstants.GSON.fromJson(reader, JsonElement.class);
                ResourceLocation id = ResourceLocation.fromNamespaceAndPath(jsonFile.getParent().getFileName().toString(), jsonFile.getFileName().toString().replace(".json", ""));
                Formula.CODEC.parse(JsonOps.INSTANCE, element)
                        .ifSuccess(formula -> {

                        })
                        .ifError(e -> LOGGER.error("Codec error in {}: {}", jsonFile.getFileName(), e.message()));
            } catch (IOException e) {
//                LOGGER.error("Failed to read {}: {}", jsonFile.getFileName(), e.getMessage());
            }
        });
    }

    public void register(@NotNull RegistrySupplier<? extends Item> itemSupplier, @NotNull Formula formula) {
        register(itemSupplier.getId(), formula);
    }

    public void register(@NotNull String id, @NotNull Formula formula) {
        register(ResourceLocation.parse(id), formula);
    }

    public void register(@NotNull String namespace, @NotNull String path, @NotNull Formula formula) {
        ResourceLocation id = ResourceLocation.fromNamespaceAndPath(namespace, path);
        System.out.println("ModernElements register Formula: " + id + " | In Map? " + CHEMICAL_MAP.containsKey(id));
        register(id, formula);
    }

    public void register(@NotNull ResourceLocation id, @NotNull Formula formula) {
        if(id.equals(AIR)) return;
        CHEMICAL_MAP.put(id, formula);
    }

    public void register(@NotNull Item item, @NotNull Formula formula) {
        register(BuiltInRegistries.ITEM.getKey(item), formula);
    }

    public void registerFluid(@NotNull RegistrySupplier<? extends Fluid> fluidSupplier, @NotNull Formula formula) {
        registerFluid(fluidSupplier.getId(), formula);
    }

    public void registerFluid(@NotNull String id, @NotNull Formula formula) {
        registerFluid(ResourceLocation.parse(id), formula);
    }

    public void registerFluid(@NotNull ResourceLocation id, @NotNull Formula formula) {
        if(id.equals(AIR)) return;
        FLUID_CHEMICAL_MAP.put(id, formula);
        System.out.println("ModernElements register FluidFormula: " + id + " | In Map? " + FLUID_CHEMICAL_MAP.containsKey(id));
    }

    public void registerFluid(@NotNull Fluid fluid, @NotNull Formula formula) {
        registerFluid(BuiltInRegistries.FLUID.getKey(fluid), formula);
    }

    @NotNull
    public Formula get(@NotNull Item item) {
        return get(BuiltInRegistries.ITEM.getKey(item));
    }

    @NotNull
    public Formula get(@NotNull String id) {
        return get(ResourceLocation.parse(id));
    }

    @NotNull
    public Formula get(@NotNull ResourceLocation id) {
        //System.out.println("ModernElements Lookup: " + id + " | In Map? " + CHEMICAL_MAP.containsKey(id));
        return get(id, new HashSet<>());
    }

    @NotNull
    public Formula get(@NotNull ResourceLocation id, Set<ResourceLocation> visited) {
        if(id.equals(AIR) || visited.contains(id)) return Formula.empty();

        visited.add(id); // Mark as visited right before we retrieve it
        return CHEMICAL_MAP.getOrDefault(id, Formula.empty());
    }

    @NotNull
    public Formula getFluid(@NotNull Fluid fluid) {
        ResourceLocation id = BuiltInRegistries.FLUID.getKey(fluid);
        return getFluid(id);
    }

    @NotNull
    public Formula getFluid(@NotNull String id) {
        return getFluid(ResourceLocation.parse(id));
    }

    @NotNull
    public Formula getFluid(@NotNull ResourceLocation id) {
        //System.out.println("ModernElements Lookup: " + id + " | In Map? " + FLUID_CHEMICAL_MAP.containsKey(id));
        return getFluid(id, new HashSet<>());
    }

    @NotNull
    public Formula getFluid(@NotNull ResourceLocation id, Set<ResourceLocation> visited) {
        if(id.equals(AIR) || visited.contains(id)) return Formula.empty();
        visited.add(id);
        return FLUID_CHEMICAL_MAP.getOrDefault(id, Formula.empty());
    }

    public void syncToPlayer(ServerPlayer player) {
        if(player.connection != null)
            NetworkManager.sendToPlayer(player, new FormulaSyncPayload(CHEMICAL_MAP, FLUID_CHEMICAL_MAP));
    }

    public void loadFormulaPayload(FormulaSyncPayload payload) {
        clear();
        CHEMICAL_MAP.putAll(payload.itemFormulas());
        FLUID_CHEMICAL_MAP.putAll(payload.fluidFormulas());
        //FormulaRegistryEvent.EVENT.invoker().register(this);
    }

    public boolean hasItemFormula(String id) {
        return hasItemFormula(ResourceLocation.parse(id));
    }

    public boolean hasItemFormula(ResourceLocation id) {
        return CHEMICAL_MAP.containsKey(id);
    }

    public boolean hasFluidFormula(String id) {
        return hasFluidFormula(ResourceLocation.parse(id));
    }

    public boolean hasFluidFormula(ResourceLocation id) {
        return FLUID_CHEMICAL_MAP.containsKey(id);
    }

    public void clear() {
        CHEMICAL_MAP.clear();
        FLUID_CHEMICAL_MAP.clear();
    }

    @NotNull
    public HashMap<ResourceLocation, Formula> getChemicalMap() {
        return CHEMICAL_MAP;
    }

    @NotNull
    public HashMap<ResourceLocation, Formula> getFluidChemicalMap() {
        return FLUID_CHEMICAL_MAP;
    }
}
