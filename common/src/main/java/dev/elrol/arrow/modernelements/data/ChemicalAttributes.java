package dev.elrol.arrow.modernelements.data;

import dev.architectury.core.fluid.ArchitecturyFluidAttributes;
import dev.architectury.fluid.FluidStack;
import dev.elrol.arrow.modernelements.libs.MEConstants;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.BucketItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.level.BlockAndTintGetter;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.material.Fluid;
import org.jetbrains.annotations.Nullable;

import java.util.function.Supplier;

public abstract class ChemicalAttributes<T extends LiquidBlock> implements ArchitecturyFluidAttributes {
    private final IChemicalDefinition definition;
    private final Supplier<BucketItem> itemSupplier;
    private final Supplier<Fluid> sourceSupplier;
    private final Supplier<Fluid> flowingSupplier;
    private final Supplier<T> blockSupplier;

    public ChemicalAttributes(IChemicalDefinition definition, Supplier<BucketItem> itemSupplier, Supplier<Fluid> sourceSupplier, Supplier<Fluid> flowingSupplier, Supplier<T> blockSupplier){
        this.definition = definition;
        this.itemSupplier = itemSupplier;
        this.sourceSupplier = sourceSupplier;
        this.flowingSupplier = flowingSupplier;
        this.blockSupplier = blockSupplier;
    }

    public IChemicalDefinition getDefinition() {
        return definition;
    }

    @Override
    public Fluid getFlowingFluid() {
        return flowingSupplier.get();
    }

    @Override
    public Fluid getSourceFluid() {
        return sourceSupplier.get();
    }

    @Override
    public @Nullable Item getBucketItem() {
        return itemSupplier.get();
    }

    @Override
    public @Nullable LiquidBlock getBlock() {
        return blockSupplier.get();
    }

    @Override
    public boolean canConvertToSource() {
        return false;
    }

    @Override
    public ResourceLocation getSourceTexture(@Nullable FluidStack stack, @Nullable BlockAndTintGetter level, @Nullable BlockPos pos) {
        return isLighterThanAir() ? MEConstants.makeResourceLocation("block/chemical_fluid_still") : ResourceLocation.withDefaultNamespace("block/water_still");
    }

    @Override
    public ResourceLocation getFlowingTexture(@Nullable FluidStack stack, @Nullable BlockAndTintGetter level, @Nullable BlockPos pos) {
        return isLighterThanAir() ? MEConstants.makeResourceLocation("block/chemical_fluid_flow") : ResourceLocation.withDefaultNamespace("block/water_flow");
    }

    @Override
    public int getColor(@Nullable FluidStack stack, @Nullable BlockAndTintGetter level, @Nullable BlockPos pos) {
        return getColor();
    }

    @Override
    public int getColor() {
        return definition.getTransparentChemicalColor();
    }

    @Override
    public boolean isLighterThanAir(@Nullable FluidStack stack, @Nullable BlockAndTintGetter level, @Nullable BlockPos pos) {
        return definition.getMolecularWeight() < 28.97f;
    }

    @Override
    public Rarity getRarity(@Nullable FluidStack stack, @Nullable BlockAndTintGetter level, @Nullable BlockPos pos) {
        return Rarity.COMMON;
    }
}
