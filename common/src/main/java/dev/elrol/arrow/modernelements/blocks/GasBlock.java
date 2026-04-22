package dev.elrol.arrow.modernelements.blocks;

import dev.elrol.arrow.modernelements.fluids.ChemicalGas;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.NotNull;

public class GasBlock extends LiquidBlock {

    public GasBlock(ChemicalGas.Flowing flowingFluid, Properties properties) {
        super(flowingFluid, properties.noOcclusion().dynamicShape());
    }

    public ChemicalGas.Flowing getChemicalGas() {
        return (ChemicalGas.Flowing) fluid;
    }

    @Override
    protected @NotNull VoxelShape getShape(BlockState blockState, BlockGetter blockGetter, BlockPos blockPos, CollisionContext collisionContext) {
        return super.getShape(blockState, blockGetter, blockPos, collisionContext);
    }

    @Override
    protected @NotNull VoxelShape getVisualShape(BlockState blockState, BlockGetter blockGetter, BlockPos blockPos, CollisionContext collisionContext) {
        return super.getVisualShape(blockState, blockGetter, blockPos, collisionContext);
    }
}
