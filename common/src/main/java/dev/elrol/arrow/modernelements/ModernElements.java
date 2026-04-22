package dev.elrol.arrow.modernelements;

import dev.architectury.event.events.common.LifecycleEvent;
import dev.architectury.platform.Platform;
import dev.architectury.registry.ReloadListenerRegistry;
import dev.architectury.registry.client.rendering.ColorHandlerRegistry;
import dev.architectury.registry.client.rendering.RenderTypeRegistry;
import dev.architectury.registry.registries.RegistrySupplier;
import dev.elrol.arrow.modernelements.api.ModernElementsAPI;
import dev.elrol.arrow.modernelements.api.registries.ICompoundRegistry;
import dev.elrol.arrow.modernelements.api.registries.IElementRegistry;
import dev.elrol.arrow.modernelements.api.registries.IFormulaRegistry;
import dev.elrol.arrow.modernelements.blocks.ChemicalBlock;
import dev.elrol.arrow.modernelements.blocks.GasBlock;
import dev.elrol.arrow.modernelements.config.MEClientConfig;
import dev.elrol.arrow.modernelements.data.IChemicalDefinition;
import dev.elrol.arrow.modernelements.data.IChemicalObject;
import dev.elrol.arrow.modernelements.data.ModRegistrar;
import dev.elrol.arrow.modernelements.listeners.FormulaReloadListener;
import dev.elrol.arrow.modernelements.registries.*;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.core.BlockPos;
import net.minecraft.server.packs.PackType;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockAndTintGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.Fluid;

import java.util.List;

public final class ModernElements {

    private static ModernElementsAPI instance;

    public static void init(ModRegistrar registrar) {
        System.out.println("ModernElements: Initializing ModernElements");
        // Write common init code here.
        getInstance().init(registrar);
        ModTabRegistry.init();
        SolidsRegistry.init(registrar);
        LiquidsRegistry.init(registrar);
        GasesRegistry.init(registrar);
        ModItemRegistry.init(registrar);

        ReloadListenerRegistry.register(PackType.SERVER_DATA, getInstance().getFormulaReloadListener());
    }

    // Initialize Client-Side
    public static void initClient() {
        MEClientConfig.init(Platform.getConfigFolder());

        Item[] itemArray = getInstance().getElementRegistry().getElements().values().stream().map(RegistrySupplier::get).toArray(Item[]::new);
        ColorHandlerRegistry.registerItemColors(ModernElements::getColorFromStack, itemArray);

        List<Item> list = getInstance().getCompoundRegistry().getCompounds().values().stream().flatMap(List::stream).map(RegistrySupplier::get).toList();
        ColorHandlerRegistry.registerItemColors(ModernElements::getColorFromStack, list.toArray(new Item[0]));

        List<Item> solidItems = SolidsRegistry.getAllItems().stream().map(RegistrySupplier::get).toList();
        ColorHandlerRegistry.registerItemColors(ModernElements::getColorFromStack, solidItems.toArray(new Item[0]));

        List<Block> solidBlocks = SolidsRegistry.getAllBlocks().stream().map(RegistrySupplier::get).toList();
        //ColorHandlerRegistry.registerItemColors(ModernElements::getColorFromStack, solidBlocks.toArray(new Block[0]));
        ColorHandlerRegistry.registerBlockColors(ModernElements::getColorFromStack, solidBlocks.toArray(new Block[0]));

        List<Item> fluidItems = LiquidsRegistry.getItems().values().stream().map(RegistrySupplier::get).toList();
        ColorHandlerRegistry.registerItemColors(ModernElements::getColorFromStack, fluidItems.toArray(new Item[0]));

        List<Item> gasItems = GasesRegistry.getItems().values().stream().map(RegistrySupplier::get).toList();
        ColorHandlerRegistry.registerItemColors(ModernElements::getColorFromStack, gasItems.toArray(new Item[0]));

        List<Block> gasBlocks = GasesRegistry.getBlocks().values().stream().map(RegistrySupplier::get).toList();
        ColorHandlerRegistry.registerBlockColors(ModernElements::getColorFromStack, gasBlocks.toArray(new Block[0]));

        gasBlocks.forEach((block) -> RenderTypeRegistry.register(RenderType.translucent(), block));
        GasesRegistry.getGases().forEach((id, gas) -> {
            RenderTypeRegistry.register(RenderType.translucent(), gas.get(), GasesRegistry.getFlowingFluid(id).get());
        });
    }

    private static int getColorFromStack(Fluid fluid) {
        return 1;
    }

    private static int getColorFromStack(BlockState state, BlockAndTintGetter blockAndTintGetter, BlockPos blockPos, int tintIndex) {
        if(tintIndex >= 0) {
            Block block = state.getBlock();
            if(block instanceof GasBlock gas) {
                IChemicalDefinition definition = gas.getChemicalGas().getAttributes().getDefinition();
                return definition == null ? -1 : definition.getOpaqueChemicalColor();
            } else if(block instanceof ChemicalBlock chemBlock) {
                return chemBlock.getChemicalColor();
            }
        }
        return -1;
    }

    private static int getColorFromStack(ItemStack stack, int tintIndex) {
        if(tintIndex > 0 && stack.getItem() instanceof IChemicalObject chemObject) {
            IChemicalDefinition definition = chemObject.getChemicalDefinition();
            return definition == null ? -1 : definition.getOpaqueChemicalColor();
        }
        return -1;
    }

    // Initialize Server-Side
    public static void initServer() {

    }

    public static ModernElementsAPI getInstance() {
        if(instance == null)
            instance = new Instance();
        return instance;
    }

    public static class Instance implements ModernElementsAPI {

        final ICompoundRegistry compoundRegistry;
        final IElementRegistry elementRegistry;
        final IFormulaRegistry formulaRegistry;
        final FormulaReloadListener formulaReloadListener;

        public Instance() {
            compoundRegistry = new CompoundRegistry();
            elementRegistry = new ElementRegistry();
            formulaRegistry = new FormulaRegistry();
            formulaReloadListener = new FormulaReloadListener();
        }

        public void init(ModRegistrar registrar) {
            elementRegistry.init(registrar);
            compoundRegistry.init(registrar);
            formulaRegistry.init();
        }

        @Override
        public void update() {
        }

        @Override
        public ICompoundRegistry getCompoundRegistry() {
            return compoundRegistry;
        }

        @Override
        public IElementRegistry getElementRegistry() {
            return elementRegistry;
        }

        public IFormulaRegistry getFormulaRegistry() {
            return formulaRegistry;
        }

        public FormulaReloadListener getFormulaReloadListener() {
            return formulaReloadListener;
        }
    }
}
