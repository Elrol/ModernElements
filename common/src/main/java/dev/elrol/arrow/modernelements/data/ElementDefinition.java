package dev.elrol.arrow.modernelements.data;

import dev.elrol.arrow.modernelements.config.MEClientConfig;
import dev.elrol.arrow.modernelements.libs.ChemUtils;
import dev.elrol.arrow.modernelements.libs.ColorUtils;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;

public class ElementDefinition implements IChemicalDefinition {

    private final String id;
    private final String color;
    private final String symbol;
    private final int atomicNumber;
    private final float molecularWeight;
    private final MatterState state;
    private final float freezingPoint;
    private final float meltingPoint;
    private final float boilingPoint;
    private final boolean isToxic;

    private ResourceLocation override;

    public ElementDefinition(String id, String color, String symbol, int atomicNumber, float molecularWeight, MatterState state, float freezingPoint, float meltingPoint, float boilingPoint, boolean isToxic) {
        this.id = id;
        this.color = color;
        this.symbol = symbol;
        this.atomicNumber = atomicNumber;
        this.molecularWeight = molecularWeight;
        this.state = state;
        this.freezingPoint = freezingPoint;
        this.meltingPoint = meltingPoint;
        this.boilingPoint = boilingPoint;
        this.isToxic = isToxic;
    }

    public String getName() { return id; }
    public String toString() { return symbol; }
    public int getAtomicNumber() { return atomicNumber; }

    @Override
    public int getOpaqueChemicalColor() {
        return MEClientConfig.colorfulChemicals ? ColorUtils.getAtomicColor(atomicNumber) : ColorUtils.parseHex(color);
    }

    @Override
    public int getTransparentChemicalColor() {
        return (getOpacity() << 24) | (getOpaqueChemicalColor() & 0xFFFFFF);
    }

    public MatterState getMatterState() { return state; }
    public float getFreezingPoint() { return freezingPoint; }
    public float getMeltingPoint() { return meltingPoint; }
    public float getBoilingPoint() { return boilingPoint; }

    @Override
    public float getMolecularWeight() {
        return molecularWeight;
    }

    @Override
    public boolean isToxic() {
        return isToxic;
    }

    @Override
    public void setVanillaOverride(ResourceLocation location) {
        override = location;
    }

    @Override
    public boolean hasOverride() {
        return override != null;
    }

    @Override
    public ResourceLocation getOverride() {
        return override;
    }

    @Override
    public Component getComponent() {
        return Component.empty()
                .append(Component.literal(getDisplayName()).withStyle(ChatFormatting.AQUA))
                .append(" (")
                .append(Component.literal(String.valueOf(getAtomicNumber())).withStyle(ChatFormatting.GOLD))
                .append(")");
    }

    @Override
    public String getDisplayName() {
        return ChemUtils.capitalize(symbol);
    }
}
