package dev.elrol.arrow.modernelements.neoforge.fluids;

import dev.architectury.core.fluid.ArchitecturyFluidAttributes;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.client.extensions.common.IClientFluidTypeExtensions;
import org.jetbrains.annotations.NotNull;

public class ChemFluidTypeExtension implements IClientFluidTypeExtensions {

    private final ArchitecturyFluidAttributes attributes;

    public ChemFluidTypeExtension(ArchitecturyFluidAttributes attributes) {
        this.attributes = attributes;
    }

    @Override
    public int getTintColor() {
        return attributes.getColor();
    }

    @Override
    public @NotNull ResourceLocation getStillTexture() {
        return attributes.getSourceTexture();
    }

    @Override
    public @NotNull ResourceLocation getFlowingTexture() {
        return attributes.getFlowingTexture();
    }
}
