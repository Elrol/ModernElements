/*
 * This file is part of architectury.
 * Copyright (C) 2020, 2021, 2022 architectury
 *
 * This program is free software; you can redistribute it and/or
 * modify it under the terms of the GNU Lesser General Public
 * License as published by the Free Software Foundation; either
 * version 3 of the License, or (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the GNU
 * Lesser General Public License for more details.
 *
 * You should have received a copy of the GNU Lesser General Public License
 * along with this program; if not, write to the Free Software Foundation,
 * Inc., 51 Franklin Street, Fifth Floor, Boston, MA  02110-1301, USA.
 */

package dev.elrol.arrow.modernelements.fluids;

import dev.elrol.arrow.modernelements.data.ChemicalGasAttributes;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.NotNull;

import java.util.Optional;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FluidState;

public abstract class ArchitecturyFlowingGas extends FlowingFluid {

    private final ChemicalGasAttributes attributes;

    ArchitecturyFlowingGas(ChemicalGasAttributes attributes) {
        this.attributes = attributes;
    }

    public ChemicalGasAttributes getAttributes() { return attributes; }

    @Override
    protected void spread(Level level, BlockPos pos, FluidState state) {
        if(state.isEmpty()) return;

        if(attributes.isLighterThanAir()) {
            BlockPos above = pos.above();
            BlockState aboveState = level.getBlockState(above);
            FluidState aboveFluid = level.getFluidState(above);

            if(canSpreadTo(level, pos, level.getBlockState(pos), Direction.UP, above, aboveState, aboveFluid, getFlowing())) {
                FluidState nextState = getFlowing().defaultFluidState().setValue(LEVEL, 8);
                spreadTo(level, above, aboveState, Direction.UP, nextState);
                return;
            }

            int currentLevel = state.isSource() ? 8 : state.getValue(LEVEL);
            int nextLevel = currentLevel - getDropOff(level);

            if (nextLevel > 0) {
                for (Direction dir : Direction.Plane.HORIZONTAL) {
                    BlockPos sidePos = pos.relative(dir);
                    if (this.canSpreadTo(level, pos, level.getBlockState(pos), dir, sidePos, level.getBlockState(sidePos), level.getFluidState(sidePos), this.getFlowing())) {
                        this.spreadTo(level, sidePos, level.getBlockState(sidePos), dir, this.getFlowing().defaultFluidState().setValue(LEVEL, nextLevel));
                    }
                }
            }
        } else {
            super.spread(level, pos, state);
        }
    }

    @Override
    protected boolean canSpreadTo(BlockGetter level, BlockPos fromPos, BlockState fromState, Direction direction, BlockPos toPos, BlockState toState, FluidState toFluid, Fluid fluid) {
        if(attributes.isLighterThanAir()) {
            if(direction == Direction.UP) return toState.isAir() || isSame(toFluid.getType());
            if(direction == Direction.DOWN) return false;
            return super.canSpreadTo(level, fromPos, fromState, direction, toPos, toState, toFluid, fluid);
        }
        return super.canSpreadTo(level, fromPos, fromState, direction, toPos, toState, toFluid, fluid);
    }

    @Override
    protected @NotNull FluidState getNewLiquid(Level level, BlockPos pos, BlockState state) {
        if (attributes.isLighterThanAir()) {
            // Look BELOW for the source of the rising gas
            FluidState below = level.getFluidState(pos.below());
            if (isSame(below.getType())) {
                // If the pillar continues from below, stay at full strength
                return this.getFlowing().defaultFluidState().setValue(LEVEL, 8).setValue(FALLING, false);
            }

            // Otherwise, look to the SIDES to see if we are part of a horizontal cloud
            int maxSideLevel = 0;
            for (Direction dir : Direction.Plane.HORIZONTAL) {
                FluidState side = level.getFluidState(pos.relative(dir));
                if (this.isSame(side.getType())) {
                    int currentLevel = side.isSource() ? 8 : side.getValue(LEVEL);
                    maxSideLevel = Math.max(maxSideLevel, currentLevel);
                }
            }

            int finalLevel = maxSideLevel - attributes.getDropOff(level);
            if (finalLevel <= 0) return Fluids.EMPTY.defaultFluidState();

            return this.getFlowing().defaultFluidState().setValue(LEVEL, finalLevel).setValue(FALLING, false);
        }
        return super.getNewLiquid(level, pos, state);
    }

    @Override
    public float getHeight(FluidState state, BlockGetter level, BlockPos pos) {
        return (float) getAmount(state) / 8.0f;
    }

    @Override
    public float getOwnHeight(FluidState state) {
        return (float) getAmount(state) / 8.0f;
    }

    @Override
    public VoxelShape getShape(FluidState state, BlockGetter level, BlockPos pos) {
        int levelValue = state.isSource() ? 8 : state.getValue(LEVEL);
        double height = levelValue / 8.0;
        return Shapes.box(0.0, 1.0 - height, 0.0, 1.0, 1.0, 1.0);
    }


    @Override
    public @NotNull FluidState getFlowing(int i, boolean bl) {
        boolean isFalling = !attributes.isLighterThanAir() && bl;
        return getFlowing().defaultFluidState().setValue(LEVEL, i).setValue(FALLING, isFalling);
    }

    @Override
    public @NotNull FluidState getSource(boolean bl) {
        boolean isFalling = !attributes.isLighterThanAir() && bl;
        return getSource().defaultFluidState().setValue(FALLING, isFalling);
    }

    @Override
    public @NotNull Fluid getFlowing() {
        return attributes.getFlowingFluid();
    }

    @Override
    public @NotNull Fluid getSource() {
        return attributes.getSourceFluid();
    }

    @Override
    protected boolean canConvertToSource(Level level) {
        return attributes.canConvertToSource();
    }

    @Override
    protected void beforeDestroyingBlock(LevelAccessor level, BlockPos pos, BlockState state) {
        // Same implementation as in WaterFluid.
        BlockEntity blockEntity = state.hasBlockEntity() ? level.getBlockEntity(pos) : null;
        Block.dropResources(state, level, pos, blockEntity);
    }

    @Override
    protected int getSlopeFindDistance(LevelReader level) {
        return attributes.getSlopeFindDistance(level);
    }

    @Override
    protected int getDropOff(LevelReader level) {
        return attributes.getDropOff(level);
    }

    @Override
    public @NotNull Item getBucket() {
        Item item = attributes.getBucketItem();
        return item == null ? Items.AIR : item;
    }

    @Override
    protected boolean canBeReplacedWith(FluidState state, BlockGetter level, BlockPos pos, Fluid fluid, Direction direction) {
        return direction == (attributes.isLighterThanAir() ? Direction.UP : Direction.DOWN) && !this.isSame(fluid);
    }

    @Override
    public int getTickDelay(LevelReader level) {
        return attributes.getTickDelay(level);
    }

    @Override
    protected float getExplosionResistance() {
        return attributes.getExplosionResistance();
    }

    @Override
    protected @NotNull BlockState createLegacyBlock(FluidState state) {
        LiquidBlock block = attributes.getBlock();
        if (block == null) return Blocks.AIR.defaultBlockState();
        return block.defaultBlockState().setValue(LiquidBlock.LEVEL, getLegacyLevel(state));
    }

    @NotNull
    @Override
    public Optional<SoundEvent> getPickupSound() {
        return Optional.ofNullable(attributes.getFillSound());
    }

    @Override
    public boolean isSame(Fluid fluid) {
        return fluid == getSource() || fluid == getFlowing();
    }

    public static class Source extends ArchitecturyFlowingGas {
        public Source(ChemicalGasAttributes attributes) {
            super(attributes);
        }

        @Override
        public int getAmount(FluidState state) {
            return 8;
        }

        @Override
        public boolean isSource(FluidState state) {
            return true;
        }
    }

    public static class Flowing extends ArchitecturyFlowingGas {
        public Flowing(ChemicalGasAttributes attributes) {
            super(attributes);
            this.registerDefaultState(this.getStateDefinition().any().setValue(LEVEL, 7));
        }

        @Override
        protected void createFluidStateDefinition(StateDefinition.Builder<Fluid, FluidState> builder) {
            super.createFluidStateDefinition(builder);
            builder.add(LEVEL);
        }

        @Override
        public int getAmount(FluidState state) {
            return state.getValue(LEVEL);
        }

        @Override
        public boolean isSource(FluidState state) {
            return false;
        }
    }
}
