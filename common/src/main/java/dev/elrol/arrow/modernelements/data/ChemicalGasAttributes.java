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
import net.minecraft.world.level.material.Fluid;
import org.jetbrains.annotations.Nullable;

import java.util.function.Supplier;

public class ChemicalGasAttributes extends ChemicalAttributes<GasBlock> {

    public ChemicalGasAttributes(IChemicalDefinition definition, Supplier<BucketItem> itemSupplier, Supplier<Fluid> sourceSupplier, Supplier<Fluid> flowingSupplier, Supplier<GasBlock> blockSupplier) {
        super(definition, itemSupplier, sourceSupplier, flowingSupplier, blockSupplier);
    }

    @Override
    public @Nullable String getTranslationKey(@Nullable FluidStack stack) {
        return MEConstants.MOD_ID + ".gas." + getDefinition().getName();
    }

    @Override
    public int getSlopeFindDistance(@Nullable LevelReader level) {
        return Math.clamp(4 + (int)(28.97f / Math.max(1, getDefinition().getMolecularWeight())), 4, 6);
    }

    @Override
    public int getDropOff(@Nullable LevelReader level) {
        //TODO This might affect how the gas spreads
        return 1;
    }

    @Override
    public int getTickDelay(@Nullable LevelReader level) {
        return Math.clamp(getViscosity() / 50, 1, 3);
    }

    @Override
    public float getExplosionResistance() {
        return 100;
    }

    @Override
    public int getLuminosity(@Nullable FluidStack stack, @Nullable BlockAndTintGetter level, @Nullable BlockPos pos) {
        return getTemperature() >= 1000 ? 15 : 0;
    }

    @Override
    public int getDensity(@Nullable FluidStack stack, @Nullable BlockAndTintGetter level, @Nullable BlockPos pos) {
        int gasDensity = (int) (getDefinition().getMolecularWeight() * 10);
        return (isLighterThanAir(stack, level, pos) ? -1 : 1) * Math.clamp(gasDensity, 10, 1000);
    }

    @Override
    public int getTemperature(@Nullable FluidStack stack, @Nullable BlockAndTintGetter level, @Nullable BlockPos pos) {
        return (int) getDefinition().getBoilingPoint();
    }

    @Override
    public int getViscosity(@Nullable FluidStack stack, @Nullable BlockAndTintGetter level, @Nullable BlockPos pos) {
        float mwFactor = getDefinition().getMolecularWeight() / 5.0f;

        int viscosity = (int) (50 + mwFactor);
        return Math.clamp(viscosity, 10, 300);
    }

    @Override
    public @Nullable SoundEvent getFillSound(@Nullable FluidStack stack, @Nullable BlockAndTintGetter level, @Nullable BlockPos pos) {
        //Todo maybe a hiss sound
        return SoundEvents.BUCKET_FILL;
    }

    @Override
    public @Nullable SoundEvent getEmptySound(@Nullable FluidStack stack, @Nullable BlockAndTintGetter level, @Nullable BlockPos pos) {
        return SoundEvents.BUCKET_EMPTY;
    }
}
