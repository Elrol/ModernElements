package dev.elrol.arrow.modernelements.fluids;

import dev.architectury.core.fluid.ArchitecturyFlowingFluid;
import dev.elrol.arrow.modernelements.data.ChemicalGasAttributes;
import dev.elrol.arrow.modernelements.data.IChemicalAttributes;

public class ChemicalGas {

    public static class Source extends ArchitecturyFlowingFluid.Source implements IChemicalAttributes{
        ChemicalGasAttributes attributes;

        public Source(ChemicalGasAttributes attributes) {
            super(attributes);
            this.attributes = attributes;
        }

        public ChemicalGasAttributes getAttributes() {
            return attributes;
        }

    }

    public static class Flowing extends ArchitecturyFlowingFluid.Flowing implements IChemicalAttributes {
        ChemicalGasAttributes attributes;

        public Flowing(ChemicalGasAttributes attributes) {
            super(attributes);
            this.attributes = attributes;
        }

        public ChemicalGasAttributes getAttributes() {
            return attributes;
        }
    }

}
