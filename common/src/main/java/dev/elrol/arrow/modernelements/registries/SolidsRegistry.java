package dev.elrol.arrow.modernelements.registries;

import dev.architectury.registry.registries.DeferredRegister;
import dev.architectury.registry.registries.RegistrySupplier;
import dev.elrol.arrow.modernelements.ModernElements;
import dev.elrol.arrow.modernelements.api.registries.IFormulaRegistry;
import dev.elrol.arrow.modernelements.blocks.ChemicalBlock;
import dev.elrol.arrow.modernelements.data.Formula;
import dev.elrol.arrow.modernelements.data.IChemicalDefinition;
import dev.elrol.arrow.modernelements.data.ModRegistrar;
import dev.elrol.arrow.modernelements.items.ChemicalBlockItem;
import dev.elrol.arrow.modernelements.items.ChemicalItem;
import dev.elrol.arrow.modernelements.libs.ColorUtils;
import dev.elrol.arrow.modernelements.libs.MEConstants;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;

import java.util.*;
import java.util.function.Consumer;

public class SolidsRegistry {

    private static final DeferredRegister<Item> DUSTS = DeferredRegister.create(MEConstants.MOD_ID, Registries.ITEM);
    private static final DeferredRegister<Item> NUGGETS = DeferredRegister.create(MEConstants.MOD_ID, Registries.ITEM);
    private static final DeferredRegister<Item> INGOTS = DeferredRegister.create(MEConstants.MOD_ID, Registries.ITEM);
    private static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(MEConstants.MOD_ID, Registries.BLOCK);
    private static final DeferredRegister<Item> ITEM_BLOCKS = DeferredRegister.create(MEConstants.MOD_ID, Registries.ITEM);

    private static final Map<String, RegistrySupplier<Item>> DUST_ITEMS = new HashMap<>();
    private static final Map<String, RegistrySupplier<Item>> NUGGET_ITEMS = new HashMap<>();
    private static final Map<String, RegistrySupplier<Item>> INGOT_ITEMS = new HashMap<>();
    private static final Map<String, RegistrySupplier<Item>> BLOCK_ITEMS = new HashMap<>();
    private static final Map<String, RegistrySupplier<Block>> BLOCK_BLOCKS = new HashMap<>();

    private static final List<RegistrySupplier<Item>> COMPOUND_ITEMS = new ArrayList<>();
    private static final List<RegistrySupplier<Block>> COMPOUND_BLOCKS = new ArrayList<>();

    private static final List<RegistrySupplier<Item>> ELEMENT_ITEMS = new ArrayList<>();
    private static final List<RegistrySupplier<Block>> ELEMENT_BLOCKS = new ArrayList<>();

    public static void init(ModRegistrar registrar) {
        DUSTS.register();
        NUGGETS.register();
        INGOTS.register();
        BLOCKS.register();
        ITEM_BLOCKS.register();
    }

    public static List<RegistrySupplier<Block>> getAllBlocks() {
        List<RegistrySupplier<Block>> blocks = new ArrayList<>();
        blocks.addAll(COMPOUND_BLOCKS);
        blocks.addAll(ELEMENT_BLOCKS);
        return blocks;
    }

    public static List<RegistrySupplier<Item>> getAllItems() {
        List<RegistrySupplier<Item>> list = new ArrayList<>();
        list.addAll(COMPOUND_ITEMS);
        list.addAll(ELEMENT_ITEMS);
        return list;
    }

    public static RegistrySupplier<Item> getDust(String name) {
        return DUST_ITEMS.get(name);
    }

    public static RegistrySupplier<Item> getNugget(String name) {
        return NUGGET_ITEMS.get(name);
    }

    public static RegistrySupplier<Item> getIngot(String name) {
        return INGOT_ITEMS.get(name);
    }

    public static RegistrySupplier<Item> getBlock(String name) {
        return BLOCK_ITEMS.get(name);
    }

    public static Map<String, RegistrySupplier<Item>> getAllDusts() {
        return DUST_ITEMS;
    }

    public static Map<String, RegistrySupplier<Item>> getAllNuggets() {
        return NUGGET_ITEMS;
    }

    public static Map<String, RegistrySupplier<Item>> getAllIngots() {
        return INGOT_ITEMS;
    }

    public static Map<String, RegistrySupplier<Item>> getAllBlockItems() {
        return BLOCK_ITEMS;
    }

    public static Map<String, RegistrySupplier<Block>> getAllBlockBlocks() {
        return BLOCK_BLOCKS;
    }

    public static void registerElement(IChemicalDefinition definition) {
        registerSolids(definition,ELEMENT_ITEMS::addAll, ELEMENT_BLOCKS::add);
    }

    public static void registerCompound(IChemicalDefinition definition) {
        registerSolids(definition,COMPOUND_ITEMS::addAll, COMPOUND_BLOCKS::add);
    }

    private static void registerSolids(IChemicalDefinition definition, Consumer<List<RegistrySupplier<Item>>> itemConsumer, Consumer<RegistrySupplier<Block>> blockConsumer) {
        String name = definition.getName();
        BlockBehaviour.Properties properties = BlockBehaviour.Properties.of()
                .mapColor(ColorUtils.mapColorOfHex(definition.getOpaqueChemicalColor()))
                .strength(5.0F, 6.0f)
                .requiresCorrectToolForDrops()
                .sound(SoundType.STONE);

        RegistrySupplier<Block> blockSupplier = BLOCKS.register(name + "_block", () -> new ChemicalBlock(properties, definition));
        RegistrySupplier<Item> dustSupplier = DUSTS.register(name + "_dust", () -> new ChemicalItem(new Item.Properties(), definition));
        RegistrySupplier<Item> nuggetSupplier = NUGGETS.register(name + "_nugget", () -> new ChemicalItem(new Item.Properties(), definition));
        RegistrySupplier<Item> ingotSupplier = INGOTS.register(name + "_ingot", () -> new ChemicalItem(new Item.Properties(), definition));
        RegistrySupplier<Item> itemBlockSupplier = ITEM_BLOCKS.register(name + "_block", () -> new ChemicalBlockItem(blockSupplier.get(), new Item.Properties(), definition));

        DUST_ITEMS.put(name, dustSupplier);
        NUGGET_ITEMS.put(name, nuggetSupplier);
        INGOT_ITEMS.put(name, ingotSupplier);
        BLOCK_ITEMS.put(name, itemBlockSupplier);
        BLOCK_BLOCKS.put(name, blockSupplier);

        ResourceLocation blockID =  itemBlockSupplier.getId();
        ResourceLocation dustID =   dustSupplier.getId();
        ResourceLocation nuggetID = nuggetSupplier.getId();
        ResourceLocation ingotID =  ingotSupplier.getId();

        IFormulaRegistry formulaRegistry = ModernElements.getInstance().getFormulaRegistry();
        formulaRegistry.register(blockID, new Formula.Builder().item(ingotID, 9).build());
        formulaRegistry.register(ingotID, new Formula.Builder().item(nuggetID, 9).build());

        itemConsumer.accept(Arrays.asList(dustSupplier, nuggetSupplier, ingotSupplier, itemBlockSupplier));
        blockConsumer.accept(blockSupplier);
    }

}
