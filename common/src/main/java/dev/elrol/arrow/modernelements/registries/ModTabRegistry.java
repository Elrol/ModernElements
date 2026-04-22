package dev.elrol.arrow.modernelements.registries;

import dev.architectury.registry.CreativeTabRegistry;
import dev.architectury.registry.registries.DeferredRegister;
import dev.architectury.registry.registries.DeferredSupplier;
import dev.architectury.registry.registries.RegistrySupplier;
import dev.elrol.arrow.modernelements.ModernElements;
import dev.elrol.arrow.modernelements.api.registries.ICompoundRegistry;
import dev.elrol.arrow.modernelements.data.CompoundType;
import dev.elrol.arrow.modernelements.libs.MEConstants;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.stream.Stream;

public class ModTabRegistry {

    public static final DeferredRegister<CreativeModeTab> TABS = DeferredRegister.create(MEConstants.MOD_ID, Registries.CREATIVE_MODE_TAB);

    public static final RegistrySupplier<CreativeModeTab> ITEMS_TAB     = register("items", ModItemRegistry.GAS_CYLINDER);
    public static final RegistrySupplier<CreativeModeTab> ELEMENT_TAB   = register("elements", "hydrogen");

    public static final RegistrySupplier<CreativeModeTab> C_ACID_TAB    = register("acid_compounds",        ModItemRegistry.ERLENMEYER_FLASK);
    public static final RegistrySupplier<CreativeModeTab> C_ALLOY_TAB   = register("alloy_compounds",       ModItemRegistry.CRUCIBLE);
    public static final RegistrySupplier<CreativeModeTab> C_BASE_TAB    = register("base_compounds",        ModItemRegistry.BEAKER);
    public static final RegistrySupplier<CreativeModeTab> C_HALIDE_TAB  = register("halide_compounds",      ModItemRegistry.AMBER_BOTTLE);
    public static final RegistrySupplier<CreativeModeTab> C_ION_TAB     = register("ion_compounds",         ModItemRegistry.CANISTER);
    public static final RegistrySupplier<CreativeModeTab> C_ORGANIC_TAB = register("organic_compounds",     ModItemRegistry.ROUND_BOTTOM_FLASK);
    public static final RegistrySupplier<CreativeModeTab> C_OXIDE_TAB   = register("oxide_compounds",       ModItemRegistry.PETRI_DISH);
    public static final RegistrySupplier<CreativeModeTab> C_SALT_TAB    = register("salt_compounds",        ModItemRegistry.TEST_TUBE);

    public static final RegistrySupplier<CreativeModeTab> SOLIDS_TAB    = register("solids",            SolidsRegistry.getIngot("hydrogen"));
    public static final RegistrySupplier<CreativeModeTab> LIQUIDS_TAB   = register("liquids",           LiquidsRegistry.getItem("hydrogen"));
    public static final RegistrySupplier<CreativeModeTab> GASES_TAB     = register("gases",             GasesRegistry.getItem("hydrogen"));

    public static <T> Predicate<T> distinctByKey(Function<? super T, ?> keyExtractor) {
        Set<Object> seen = new HashSet<>();
        return t -> seen.add(keyExtractor.apply(t));
    }

    private static boolean validSupplier(RegistrySupplier<Item> supplier) {
        return supplier != null && supplier.isPresent();
    }

    public static void init() {
        TABS.register();

        ICompoundRegistry compoundRegistry = ModernElements.getInstance().getCompoundRegistry();

        ModItemRegistry.ITEMS.forEach(sup -> append(ITEMS_TAB, sup));
        ModernElements.getInstance().getElementRegistry().getElements().keySet().stream().sorted().forEach(num -> append(ELEMENT_TAB, () -> ModernElements.getInstance().getElementRegistry().get(num)));

        compoundRegistry.getCompoundsOfType(CompoundType.ACID).forEach(sup -> append(C_ACID_TAB, sup));
        compoundRegistry.getCompoundsOfType(CompoundType.ALLOY).forEach(sup -> append(C_ALLOY_TAB, sup));
        compoundRegistry.getCompoundsOfType(CompoundType.BASE).forEach(sup -> append(C_BASE_TAB, sup));
        compoundRegistry.getCompoundsOfType(CompoundType.HALIDE).forEach(sup -> append(C_HALIDE_TAB, sup));
        compoundRegistry.getCompoundsOfType(CompoundType.ION).forEach(sup -> append(C_ION_TAB, sup));
        compoundRegistry.getCompoundsOfType(CompoundType.ORGANIC).forEach(sup -> append(C_ORGANIC_TAB, sup));
        compoundRegistry.getCompoundsOfType(CompoundType.OXIDE).forEach(sup -> append(C_OXIDE_TAB, sup));
        compoundRegistry.getCompoundsOfType(CompoundType.SALT).forEach(sup -> append(C_SALT_TAB, sup));

        SolidsRegistry.getAllItems().forEach(sup -> append(SOLIDS_TAB, sup));
        LiquidsRegistry.getItems().values().forEach(sup -> append(LIQUIDS_TAB, sup));
        GasesRegistry.getItems().values().forEach(sup -> append(GASES_TAB, sup));
    }

    private static void append(RegistrySupplier<CreativeModeTab> tab, Supplier<Item> item) {
        CreativeTabRegistry.append(tab, item);
    }


    private static RegistrySupplier<CreativeModeTab> register(String id, String name) {
        return TABS.register(id, () -> CreativeTabRegistry.create(
                Component.translatable("itemGroup.modernelements." + id),
                () -> {
                    RegistrySupplier<Item> supplier = ModernElements.getInstance().getElementRegistry().getSupplier(name);
                    if(supplier == null) supplier = ModernElements.getInstance().getCompoundRegistry().getSupplier(name);

                    return new ItemStack((supplier == null || !supplier.isPresent()) ? Items.APPLE : supplier.get());
                }
        ));
    }

    private static RegistrySupplier<CreativeModeTab> register(String id, RegistrySupplier<Item> supplier) {
        return TABS.register(id, () -> CreativeTabRegistry.create(
                Component.translatable("itemGroup.modernelements." + id),
                () -> new ItemStack(supplier.isPresent() ? supplier.get() : Items.GOLDEN_APPLE)
        ));
    }
}
