package dev.elrol.arrow.modernelements.registries;

import dev.architectury.registry.registries.DeferredRegister;
import dev.architectury.registry.registries.RegistrySupplier;
import dev.elrol.arrow.modernelements.data.ModRegistrar;
import dev.elrol.arrow.modernelements.libs.MEConstants;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.Item;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public class ModItemRegistry {
    public static final DeferredRegister<Item> ITEM_REG = DeferredRegister.create(MEConstants.MOD_ID, Registries.ITEM);
    public static final List<RegistrySupplier<Item>> ITEMS = new ArrayList<>();

    // Basic Containers
    public static final RegistrySupplier<Item> DUST_JAR             = registerItem("dust_jar_empty");
    public static final RegistrySupplier<Item> FLUID_VIAL           = registerItem("fluid_vial_empty");
    public static final RegistrySupplier<Item> GAS_CYLINDER         = registerItem("gas_cylinder_empty");
    public static final RegistrySupplier<Item> RADIOACTIVE_CASK     = registerItem("radioactive_cask_empty");

    public static final RegistrySupplier<Item> ERLENMEYER_FLASK     = registerItem("erlenmeyer_flask_empty");
    public static final RegistrySupplier<Item> CRUCIBLE             = registerItem("crucible_empty");
    public static final RegistrySupplier<Item> BEAKER               = registerItem("beaker_empty");
    public static final RegistrySupplier<Item> AMBER_BOTTLE         = registerItem("amber_bottle_empty");
    public static final RegistrySupplier<Item> ROUND_BOTTOM_FLASK   = registerItem("round_bottom_flask_empty");
    public static final RegistrySupplier<Item> PETRI_DISH           = registerItem("petri_dish_empty");
    public static final RegistrySupplier<Item> TEST_TUBE            = registerItem("test_tube_empty");
    public static final RegistrySupplier<Item> CANISTER             = registerItem("canister_empty");

    public static void init(ModRegistrar registrar) {
        registrar.register(ITEM_REG);
    }

    private static RegistrySupplier<Item> registerItem(String id) {
        RegistrySupplier<Item> item = ITEM_REG.register(id, () -> new Item(new Item.Properties()));
        ITEMS.add(item);
        return item;
    }

}
