package dev.elrol.arrow.modernelements.fabric.datagen;

import dev.architectury.registry.registries.RegistrySupplier;
import dev.elrol.arrow.modernelements.ModernElements;
import dev.elrol.arrow.modernelements.blocks.ChemicalBlock;
import dev.elrol.arrow.modernelements.data.CompoundType;
import dev.elrol.arrow.modernelements.items.CompoundItem;
import dev.elrol.arrow.modernelements.items.ElementItem;
import dev.elrol.arrow.modernelements.libs.MEConstants;
import dev.elrol.arrow.modernelements.registries.GasesRegistry;
import dev.elrol.arrow.modernelements.registries.LiquidsRegistry;
import dev.elrol.arrow.modernelements.registries.SolidsRegistry;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricModelProvider;
import net.minecraft.data.models.BlockModelGenerators;
import net.minecraft.data.models.ItemModelGenerators;
import net.minecraft.data.models.blockstates.MultiVariantGenerator;
import net.minecraft.data.models.blockstates.PropertyDispatch;
import net.minecraft.data.models.blockstates.Variant;
import net.minecraft.data.models.blockstates.VariantProperties;
import net.minecraft.data.models.model.ModelLocationUtils;
import net.minecraft.data.models.model.ModelTemplate;
import net.minecraft.data.models.model.TextureMapping;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;

import java.util.Optional;

public class ModModelProvider extends FabricModelProvider {

    public ModModelProvider(FabricDataOutput output) {
        super(output);
    }

    @Override
    public void generateItemModels(ItemModelGenerators itemModelGenerator) {
        ModernElements.getInstance().getElementRegistry().getElements().forEach((atomicNumber, supplier) -> {
            Item item = supplier.get();
            if(item instanceof ElementItem element) {
                String parentModel = switch(element.getElementState()) {
                    case SOLID -> "item/dust_jar_filled";
                    case LIQUID -> "item/fluid_vial_filled";
                    case GAS -> "item/gas_cylinder_filled";
                    case UNSTABLE -> "item/radioactive_cask_filled";
                };

                makeSharedTemplate(item, parentModel, itemModelGenerator);
            }
        });

        ModernElements.getInstance().getCompoundRegistry().getCompounds().forEach((type, list) ->
                list.forEach(supplier -> {
                    Item item = supplier.get();
                    if(item instanceof CompoundItem) {
                        String parentModel = switch(type) {
                            case ACID -> "item/erlenmeyer_flask_filled";
                            case ALLOY -> "item/crucible_filled";
                            case BASE -> "item/beaker_filled";
                            case HALIDE -> "item/amber_bottle_filled";
                            case ION -> "item/canister_filled";
                            case ORGANIC -> "item/round_bottom_flask_filled";
                            case OXIDE -> "item/petri_dish_filled";
                            case SALT -> "item/test_tube_filled";
                        };

                        if(type.equals(CompoundType.ALLOY))
                            makeSharedTemplate(item, parentModel, itemModelGenerator);
                        else
                            makeSharedTemplate(item, parentModel, itemModelGenerator);
                    }
                }));
        SolidsRegistry.getAllDusts().values().forEach(suppliers ->
                makeSharedTemplate(suppliers, "item/chemical_dust", itemModelGenerator));
        SolidsRegistry.getAllNuggets().values().forEach(suppliers ->
                makeSharedTemplate(suppliers, "item/chemical_nugget", itemModelGenerator));
        SolidsRegistry.getAllIngots().values().forEach(suppliers ->
                makeSharedTemplate(suppliers, "item/chemical_ingot", itemModelGenerator));
        SolidsRegistry.getAllBlockItems().values().forEach(supplier ->
                makeSharedTemplate(supplier, "block/chemical_block", itemModelGenerator));

        LiquidsRegistry.getItems().forEach((id, supplier) ->
                makeSharedTemplate(supplier, "item/chemical_bucket", itemModelGenerator));

        GasesRegistry.getItems().forEach((id, supplier) ->
                makeSharedTemplate(supplier, "item/chemical_gas_bucket", itemModelGenerator));
    }

    private void makeSharedTemplate(Item item, String sharedModelName, ItemModelGenerators itemModelGenerator) {
        ResourceLocation masterModel = ResourceLocation.fromNamespaceAndPath(MEConstants.MOD_ID, sharedModelName);
        ModelTemplate redirectTemplate = new ModelTemplate(Optional.of(masterModel), Optional.empty());

        redirectTemplate.create(
                ModelLocationUtils.getModelLocation(item),
                new TextureMapping(),
                itemModelGenerator.output
        );
    }

    private void makeSharedTemplate(RegistrySupplier<Item> item, String sharedModelName, ItemModelGenerators itemModelGenerator) {
        if(!item.isPresent()) return;
        makeSharedTemplate(item.get(), sharedModelName, itemModelGenerator);
    }

    @Override
    public void generateBlockStateModels(BlockModelGenerators blockModelGenerators) {
        ResourceLocation sharedModel = ResourceLocation.parse(MEConstants.makeID("block/chemical_block"));
        SolidsRegistry.getAllBlocks().forEach(supplier -> {
                if(supplier.get() instanceof ChemicalBlock)
                    blockModelGenerators.blockStateOutput.accept(BlockModelGenerators.createSimpleBlock(supplier.get(), sharedModel));
        });

        LiquidsRegistry.getBlocks().values().forEach(supplier -> makeFluidBlockState(blockModelGenerators, supplier));
        GasesRegistry.getBlocks().values().forEach((supplier) -> makeFluidBlockState(blockModelGenerators, supplier));
    }

    private static void makeFluidBlockState(BlockModelGenerators blockModelGenerators, RegistrySupplier<Block> block) {
        ResourceLocation air = ResourceLocation.withDefaultNamespace("block/air");
        blockModelGenerators.blockStateOutput.accept(
                MultiVariantGenerator.multiVariant(block.get())
                        .with(PropertyDispatch.property(BlockStateProperties.LEVEL)
                                .select(0, Variant.variant().with(VariantProperties.MODEL, air))
                                .select(1, Variant.variant().with(VariantProperties.MODEL, air))
                                .select(2, Variant.variant().with(VariantProperties.MODEL, air))
                                .select(3, Variant.variant().with(VariantProperties.MODEL, air))
                                .select(4, Variant.variant().with(VariantProperties.MODEL, air))
                                .select(5, Variant.variant().with(VariantProperties.MODEL, air))
                                .select(6, Variant.variant().with(VariantProperties.MODEL, air))
                                .select(7, Variant.variant().with(VariantProperties.MODEL, air))
                                .select(8, Variant.variant().with(VariantProperties.MODEL, air))
                                .select(9, Variant.variant().with(VariantProperties.MODEL, air))
                                .select(10, Variant.variant().with(VariantProperties.MODEL, air))
                                .select(11, Variant.variant().with(VariantProperties.MODEL, air))
                                .select(12, Variant.variant().with(VariantProperties.MODEL, air))
                                .select(13, Variant.variant().with(VariantProperties.MODEL, air))
                                .select(14, Variant.variant().with(VariantProperties.MODEL, air))
                                .select(15, Variant.variant().with(VariantProperties.MODEL, air)))
        );
    }
}
