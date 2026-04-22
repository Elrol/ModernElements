package dev.elrol.arrow.modernelements.fluids;

import dev.architectury.core.fluid.ArchitecturyFlowingFluid;
import dev.elrol.arrow.modernelements.data.ChemicalFluidAttributes;
import dev.elrol.arrow.modernelements.data.IChemicalAttributes;

public class ChemicalFluid {

    public static class Source extends ArchitecturyFlowingFluid.Source implements IChemicalAttributes {
        ChemicalFluidAttributes attributes;

        public Source(ChemicalFluidAttributes attributes) {
            super(attributes);
            this.attributes = attributes;
        }

        public ChemicalFluidAttributes getAttributes() {
            return attributes;
        }

    }

    public static class Flowing extends ArchitecturyFlowingFluid.Flowing implements IChemicalAttributes {
        ChemicalFluidAttributes attributes;

        public Flowing(ChemicalFluidAttributes attributes) {
            super(attributes);
            this.attributes = attributes;
        }

        public ChemicalFluidAttributes getAttributes() {
            return attributes;
        }
    }

}
