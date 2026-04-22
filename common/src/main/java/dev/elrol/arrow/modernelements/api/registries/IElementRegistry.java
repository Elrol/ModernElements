package dev.elrol.arrow.modernelements.api.registries;

import dev.architectury.registry.registries.RegistrySupplier;
import dev.elrol.arrow.modernelements.data.MatterState;
import dev.elrol.arrow.modernelements.data.ModRegistrar;
import dev.elrol.arrow.modernelements.items.ElementItem;
import net.minecraft.world.item.Item;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Map;

public interface IElementRegistry {

    void init(ModRegistrar registrar);

    @Nullable RegistrySupplier<Item> getSupplier(String name);
    @Nullable RegistrySupplier<Item> getSupplier(int atomicNumber);

    @Nullable ElementItem get(String name);
    @Nullable ElementItem get(int atomicNumber);

    @NotNull Map<Integer, RegistrySupplier<Item>> getElements();

    void registerItem(String id, String color, String symbol, int atomicNumber, float molecularWeight, MatterState state, float freezingPoint, float meltingPoint, float boilingPoint, boolean isToxic);
}
