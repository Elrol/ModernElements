package dev.elrol.arrow.modernelements.data;

import dev.architectury.fluid.FluidStack;
import dev.elrol.arrow.modernelements.blocks.GasBlock;
import dev.elrol.arrow.modernelements.libs.MEConstants;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.BucketItem;
import net.minecraft.world.level.BlockAndTintGetter;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.material.Fluid;
import org.jetbrains.annotations.Nullable;

import java.util.function.Supplier;

public class ChemicalFluidAttributes extends ChemicalAttributes<LiquidBlock> {

    public ChemicalFluidAttributes(IChemicalDefinition definition, Supplier<BucketItem> itemSupplier, Supplier<Fluid> sourceSupplier, Supplier<Fluid> flowingSupplier, Supplier<LiquidBlock> blockSupplier) {
        super(definition, itemSupplier, sourceSupplier, flowingSupplier, blockSupplier);
    }

    @Override
    public @Nullable String getTranslationKey(@Nullable FluidStack stack) {
        return MEConstants.MOD_ID + ".fluid." + getDefinition().getName();
    }

    @Override
    public int getSlopeFindDistance(@Nullable LevelReader level) {
        return Math.clamp(5 - (getViscosity() / 2000), 1, 4);
    }

    @Override
    public int getDropOff(@Nullable LevelReader level) {
        return Math.clamp(1 + (getViscosity() / 4000), 1, 4);
    }

    @Override
    public int getTickDelay(@Nullable LevelReader level) {
        return Math.clamp(getViscosity() / 200, 5, 30);
    }

    @Override
    public float getExplosionResistance() {
        return 100;
    }

    @Override
    public int getLuminosity(@Nullable FluidStack stack, @Nullable BlockAndTintGetter level, @Nullable BlockPos pos) {
        return getDefinition().getMeltingPoint() >= 1000 ? 15 : 0;
    }

    @Override
    public int getDensity(@Nullable FluidStack stack, @Nullable BlockAndTintGetter level, @Nullable BlockPos pos) {
        int baseDensity = (int) (1000 + (getDefinition().getMolecularWeight() * 10));
        return (isLighterThanAir(stack, level, pos) ? -1 : 1) * Math.clamp(baseDensity, 1, 10000);
    }

    @Override
    public int getTemperature(@Nullable FluidStack stack, @Nullable BlockAndTintGetter level, @Nullable BlockPos pos) {
        return (int) getDefinition().getMeltingPoint();
    }

    @Override
    public int getViscosity(@Nullable FluidStack stack, @Nullable BlockAndTintGetter level, @Nullable BlockPos pos) {
        float mwFactor = getDefinition().getMolecularWeight() / 15.0f;
        float tempFactor = getDefinition().getMeltingPoint() / 150.0f;

        int viscosity = (int) (1000 + (mwFactor * tempFactor * 100));
        return Math.clamp(viscosity, 500, 8000);
    }

    @Override
    public @Nullable SoundEvent getFillSound(@Nullable FluidStack stack, @Nullable BlockAndTintGetter level, @Nullable BlockPos pos) {
        return SoundEvents.BUCKET_FILL;
    }

    @Override
    public @Nullable SoundEvent getEmptySound(@Nullable FluidStack stack, @Nullable BlockAndTintGetter level, @Nullable BlockPos pos) {
        return SoundEvents.BUCKET_EMPTY;
    }
}
