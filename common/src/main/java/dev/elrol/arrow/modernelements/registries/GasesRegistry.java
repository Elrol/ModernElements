package dev.elrol.arrow.modernelements.registries;

import dev.architectury.registry.registries.DeferredRegister;
import dev.architectury.registry.registries.RegistrySupplier;
import dev.elrol.arrow.modernelements.ModernElements;
import dev.elrol.arrow.modernelements.blocks.GasBlock;
import dev.elrol.arrow.modernelements.data.*;
import dev.elrol.arrow.modernelements.fluids.ChemicalGas;
import dev.elrol.arrow.modernelements.items.ChemicalGasBucketItem;
import dev.elrol.arrow.modernelements.libs.ColorUtils;
import dev.elrol.arrow.modernelements.libs.MEConstants;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.BucketItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.PushReaction;

import java.util.HashMap;
import java.util.Map;

public class GasesRegistry {

    private static final DeferredRegister<Fluid> GASES = DeferredRegister.create(MEConstants.MOD_ID, Registries.FLUID);
    private static final DeferredRegister<Fluid> FLOWING_GASES = DeferredRegister.create(MEConstants.MOD_ID, Registries.FLUID);
    private static final DeferredRegister<Item> GAS_BUCKETS = DeferredRegister.create(MEConstants.MOD_ID, Registries.ITEM);
    private static final DeferredRegister<Block> GAS_BLOCKS = DeferredRegister.create(MEConstants.MOD_ID, Registries.BLOCK);

    private static final Map<String, RegistrySupplier<Fluid>> GASES_BY_NAME = new HashMap<>();
    private static final Map<String, RegistrySupplier<Fluid>> FLOWING_GASES_BY_NAME = new HashMap<>();
    private static final Map<String, RegistrySupplier<Item>> ITEMS_BY_NAME = new HashMap<>();
    private static final Map<String, RegistrySupplier<Block>> BLOCKS_BY_NAME = new HashMap<>();
    private static final Map<String, ChemicalGasAttributes> GAS_ATTRIBUTES_BY_NAME = new HashMap<>();

    public static void init(ModRegistrar registrar) {
        registrar.register(GASES);
        registrar.register(FLOWING_GASES);
        registrar.register(GAS_BUCKETS);
        registrar.register(GAS_BLOCKS);
    }

    public static void registerGas(IChemicalDefinition definition) {
        String id = definition.getName();

        ChemicalGasAttributes attributes = getAttributes(definition);
        GAS_ATTRIBUTES_BY_NAME.put(id, attributes);

        RegistrySupplier<Fluid> source = GASES.register(id + "_gas", () -> new ChemicalGas.Source(attributes));
        RegistrySupplier<Fluid> flowing = FLOWING_GASES.register(id + "_gas_flowing", () -> new ChemicalGas.Flowing(attributes));

        GASES_BY_NAME.put(id, source);
        FLOWING_GASES_BY_NAME.put(id, flowing);

        ITEMS_BY_NAME.put(id, GAS_BUCKETS.register(id + "_gas_bucket", () -> new ChemicalGasBucketItem(source.get(), new Item.Properties().stacksTo(1), definition)));
        BLOCKS_BY_NAME.put(id, GAS_BLOCKS.register(id + "_gas", () -> new GasBlock((ChemicalGas.Flowing) flowing.get(), BlockBehaviour.Properties.of().mapColor(ColorUtils.mapColorOfHex(attributes.getColor())).noCollission().replaceable().strength(100.0F).pushReaction(PushReaction.DESTROY).noLootTable())));
    }

    public static RegistrySupplier<Fluid> getFluid(String name) {
        return GASES_BY_NAME.get(name);
    }

    public static RegistrySupplier<Fluid> getFlowingFluid(String name) {
        return FLOWING_GASES_BY_NAME.get(name);
    }

    public static RegistrySupplier<Item> getItem(String name) {
        return ITEMS_BY_NAME.get(name);
    }

    public static RegistrySupplier<Block> getBlock(String name) {
        return BLOCKS_BY_NAME.get(name);
    }

    public static Map<String, RegistrySupplier<Item>> getItems() {
        return ITEMS_BY_NAME;
    }

    public static Map<String, RegistrySupplier<Fluid>> getGases() {
        return GASES_BY_NAME;
    }

    public static Map<String, RegistrySupplier<Fluid>> getFlowingGases() {
        return FLOWING_GASES_BY_NAME;
    }

    public static Map<String, RegistrySupplier<Block>> getBlocks() {
        return BLOCKS_BY_NAME;
    }

    public static Map<String, ChemicalGasAttributes> getGasAttributes() {
        return GAS_ATTRIBUTES_BY_NAME;
    }

    private static ChemicalGasAttributes getAttributes(IChemicalDefinition definition) {
        String id = definition.getName();
        return new ChemicalGasAttributes(
                definition,
                () -> (BucketItem) (getItem(id).get()),
                () -> getFluid(id).get(),
                () -> getFlowingFluid(id).get(),
                () -> (GasBlock) (getBlock(id).get()));
    }
}
