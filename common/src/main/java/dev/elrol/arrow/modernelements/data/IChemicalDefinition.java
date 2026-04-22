package dev.elrol.arrow.modernelements.data;

import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;

public interface IChemicalDefinition {
    String getName();
    String toString();
    int getOpaqueChemicalColor();
    int getTransparentChemicalColor();
    MatterState getMatterState();
    float getFreezingPoint();
    float getMeltingPoint();
    float getBoilingPoint();
    float getMolecularWeight();
    boolean isToxic();
    void setVanillaOverride(ResourceLocation location);
    boolean hasOverride();
    ResourceLocation getOverride();
    Component getComponent();
    String getDisplayName();

    default int getOpacity(){
        float mw = getMolecularWeight();
        MatterState state = getMatterState();

        if(state == MatterState.GAS) {
            int alpha = (int) (40 + (Math.sqrt(mw) * 8));
            return Math.clamp(alpha, 20, 180);
        } else {
            int alpha = (int) (80 + (mw * 1.5f));
            return Math.clamp(alpha, 100, 255);
        }
    }
}
