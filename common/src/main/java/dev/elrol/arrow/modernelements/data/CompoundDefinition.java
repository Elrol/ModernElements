package dev.elrol.arrow.modernelements.data;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import dev.elrol.arrow.modernelements.config.MEClientConfig;
import dev.elrol.arrow.modernelements.libs.ChemUtils;
import dev.elrol.arrow.modernelements.libs.ColorUtils;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;

public class CompoundDefinition implements IChemicalDefinition {

    public static final Codec<CompoundDefinition> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            Codec.STRING.fieldOf("name").forGetter(CompoundDefinition::getName),
            Codec.STRING.fieldOf("color").forGetter(CompoundDefinition::getColor),
            CompoundType.CODEC.fieldOf("compoundType").forGetter(CompoundDefinition::getCompoundType),
            MatterState.CODEC.fieldOf("state").forGetter(CompoundDefinition::getMatterState),
            Formula.CODEC.fieldOf("formula").forGetter(CompoundDefinition::getFormula),
            Codec.BOOL.fieldOf("isToxic").forGetter(CompoundDefinition::getToxic),
            Codec.FLOAT.fieldOf("freezingPoint").forGetter(CompoundDefinition::getFreezingPoint),
            Codec.FLOAT.fieldOf("meltingPoint").forGetter(CompoundDefinition::getMeltingPoint),
            Codec.FLOAT.fieldOf("boilingPoint").forGetter(CompoundDefinition::getBoilingPoint)
    ).apply(instance, (name, color, compoundType, state, components, isToxic, freezingPoint,meltingPoint, boilingPoint) ->
            new CompoundDefinition(name, color, compoundType, state, isToxic, components, freezingPoint, meltingPoint, boilingPoint)));

    private final String name;
    private final String color;
    private final CompoundType compoundType;
    private final MatterState state;
    private final Formula formula;
    private final boolean isToxic;

    private final float freezingPoint;
    private final float meltingPoint;
    private final float boilingPoint;

    private ResourceLocation override;

    public CompoundDefinition(String name, String color, CompoundType compoundType, MatterState state, boolean isToxic, float freezingPoint, float meltingPoint, float boilingPoint) {
        this(name, color, compoundType, state, isToxic, new Formula(), freezingPoint,meltingPoint, boilingPoint);
    }

    public CompoundDefinition(String name, String color, CompoundType compoundType, MatterState state, boolean isToxic, Formula formula, float freezingPoint, float meltingPoint, float boilingPoint) {
        this.name = name;
        this.color = color;
        this.compoundType = compoundType;
        this.state = state;
        this.isToxic = isToxic;
        this.formula = formula;
        this.freezingPoint = freezingPoint;
        this.meltingPoint = meltingPoint;
        this.boilingPoint = boilingPoint;
    }

    public String getName() { return name; }
    public String getColor() { return color; }
    public CompoundType getCompoundType() { return compoundType; }
    public MatterState getMatterState() { return state; }
    public boolean getToxic() { return isToxic; }
    public Formula getFormula() { return formula; }
    public float getFreezingPoint() { return freezingPoint; }
    public float getMeltingPoint() { return meltingPoint; }
    public float getBoilingPoint() { return boilingPoint; }

    @Override
    public float getMolecularWeight() {
        return formula.getMolecularWeight();
    }

    public boolean isToxic() { return isToxic; }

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
        return ChemUtils.toSubscript(getDisplayName());
    }

    @Override
    public String getDisplayName() {
        return formula.toString();
    }

    @Override
    public int getOpaqueChemicalColor() {
        return MEClientConfig.colorfulChemicals ? ColorUtils.getCompoundColor(this.toString()) : ColorUtils.parseHex(color);
    }

    @Override
    public int getTransparentChemicalColor() {
        return (getOpacity() << 24) | (getOpaqueChemicalColor() & 0xFFFFFF);
    }

    public String toString() {
        return formula.toString();
    }

    public float getDefaultTemp() {
        return switch(state) {
            case SOLID, UNSTABLE -> getFreezingPoint();
            case LIQUID -> getMeltingPoint();
            case GAS -> getBoilingPoint();
        };
    }
}
