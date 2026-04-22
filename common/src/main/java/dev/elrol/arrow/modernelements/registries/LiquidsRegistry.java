package dev.elrol.arrow.modernelements.registries;

import dev.architectury.registry.registries.DeferredRegister;
import dev.architectury.registry.registries.RegistrySupplier;
import dev.elrol.arrow.modernelements.ModernElements;
import dev.elrol.arrow.modernelements.data.*;
import dev.elrol.arrow.modernelements.fluids.ChemicalFluid;
import dev.elrol.arrow.modernelements.items.ChemicalBucketItem;
import dev.elrol.arrow.modernelements.libs.ColorUtils;
import dev.elrol.arrow.modernelements.libs.MEConstants;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.BucketItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.PushReaction;

import java.util.HashMap;
import java.util.Map;

public class LiquidsRegistry {

    private static final DeferredRegister<Fluid> FLUIDS = DeferredRegister.create(MEConstants.MOD_ID, Registries.FLUID);
    private static final DeferredRegister<Fluid> FLOWING_FLUIDS = DeferredRegister.create(MEConstants.MOD_ID, Registries.FLUID);
    private static final DeferredRegister<Item> FLUID_BUCKETS = DeferredRegister.create(MEConstants.MOD_ID, Registries.ITEM);
    private static final DeferredRegister<Block> FLUID_BLOCKS = DeferredRegister.create(MEConstants.MOD_ID, Registries.BLOCK);

    private static final Map<String, RegistrySupplier<Fluid>> FLUIDS_BY_NAME = new HashMap<>();
    private static final Map<String, RegistrySupplier<Fluid>> FLOWING_FLUIDS_BY_NAME = new HashMap<>();
    private static final Map<String, RegistrySupplier<Item>> ITEMS_BY_NAME = new HashMap<>();
    private static final Map<String, RegistrySupplier<Block>> BLOCKS_BY_NAME = new HashMap<>();
    private static final Map<String, ChemicalFluidAttributes> ATTRIBUTES_BY_NAME = new HashMap<>();

    public static void init(ModRegistrar registrar) {
        registrar.register(FLUIDS);
        registrar.register(FLOWING_FLUIDS);
        registrar.register(FLUID_BUCKETS);
        registrar.register(FLUID_BLOCKS);
    }

    public static void registerFluid(IChemicalDefinition definition) {
        String id = definition.getName();
        ChemicalFluidAttributes attributes = getAttributes(definition);

        RegistrySupplier<Fluid> source = FLUIDS.register(id + "_fluid", () -> new ChemicalFluid.Source(attributes));
        RegistrySupplier<Fluid> flowing = FLOWING_FLUIDS.register(id + "_fluid_flowing", () -> new ChemicalFluid.Flowing(attributes));

        FLUIDS_BY_NAME.put(id, source);
        FLOWING_FLUIDS_BY_NAME.put(id, flowing);

        ITEMS_BY_NAME.put(id, FLUID_BUCKETS.register(id + "_fluid_bucket", () -> new ChemicalBucketItem(source.get(), new Item.Properties().stacksTo(1), definition)));
        BLOCKS_BY_NAME.put(id, FLUID_BLOCKS.register(id + "_fluid", () -> new LiquidBlock((ChemicalFluid.Flowing) flowing.get(), BlockBehaviour.Properties.of().mapColor(ColorUtils.mapColorOfHex(attributes.getColor())).replaceable().strength(100.0F).pushReaction(PushReaction.DESTROY).noLootTable().liquid())));
    }

    public static RegistrySupplier<Fluid> getFluid(String name) {
        return FLUIDS_BY_NAME.get(name);
    }

    public static RegistrySupplier<Fluid> getFlowingFluid(String name) {
        return FLOWING_FLUIDS_BY_NAME.get(name);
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

    public static Map<String, RegistrySupplier<Fluid>> getFluids() {
        return FLUIDS_BY_NAME;
    }

    public static Map<String, RegistrySupplier<Fluid>> getFlowingFluids() {
        return FLOWING_FLUIDS_BY_NAME;
    }

    public static Map<String, RegistrySupplier<Block>> getBlocks() {
        return BLOCKS_BY_NAME;
    }

    public static Map<String, ChemicalFluidAttributes> getAttributes() {
        return ATTRIBUTES_BY_NAME;
    }

    private static ChemicalFluidAttributes getAttributes(IChemicalDefinition definition) {
        return ATTRIBUTES_BY_NAME.computeIfAbsent(definition.getName(), id ->
                new ChemicalFluidAttributes(
                    definition,
                    () -> (BucketItem) (getItem(id).get()),
                    () -> getFluid(id).get(),
                    () -> getFlowingFluid(id).get(),
                    () -> (LiquidBlock) (getBlock(id).get())));
    }
}
