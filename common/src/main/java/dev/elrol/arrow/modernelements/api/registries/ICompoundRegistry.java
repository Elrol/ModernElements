package dev.elrol.arrow.modernelements.api.registries;

import dev.architectury.registry.registries.RegistrySupplier;
import dev.elrol.arrow.modernelements.data.CompoundDefinition;
import dev.elrol.arrow.modernelements.data.CompoundType;
import dev.elrol.arrow.modernelements.data.ModRegistrar;
import dev.elrol.arrow.modernelements.items.CompoundItem;
import net.minecraft.world.item.Item;
import org.jetbrains.annotations.Nullable;

import java.util.EnumMap;
import java.util.List;

public interface ICompoundRegistry {

    void init(ModRegistrar registrar);

    @Nullable RegistrySupplier<Item> getSupplier(String name);
    @Nullable CompoundItem get(String name);

    List<RegistrySupplier<Item>> getCompoundsOfType(CompoundType type);
    EnumMap<CompoundType, List<RegistrySupplier<Item>>> getCompounds();

    RegistrySupplier<Item> register(CompoundDefinition definition);

}
