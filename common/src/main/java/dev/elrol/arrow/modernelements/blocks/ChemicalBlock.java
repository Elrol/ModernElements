package dev.elrol.arrow.modernelements.blocks;

import dev.elrol.arrow.modernelements.data.IChemicalDefinition;
import dev.elrol.arrow.modernelements.data.IChemicalObject;
import net.minecraft.world.level.block.Block;

public class ChemicalBlock extends Block implements IChemicalObject {
    final IChemicalDefinition definition;
    public ChemicalBlock(Properties properties, IChemicalDefinition definition) {
        super(properties);
        this.definition = definition;
    }
    public int getChemicalColor() { return definition == null ? 0 : definition.getOpaqueChemicalColor(); }

    @Override
    public IChemicalDefinition getChemicalDefinition() {
        return definition;
    }
}
