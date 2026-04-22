package dev.elrol.arrow.modernelements.items;

import dev.elrol.arrow.modernelements.ModernElements;
import dev.elrol.arrow.modernelements.data.*;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;

import java.util.List;

public class ElementItem extends Item implements IFormulaProvider, IChemicalObject {

    private final ElementDefinition definition;

    public ElementItem(Properties properties, ElementDefinition definition) {
        super(properties);
        this.definition = definition;
    }

    @Override
    public void appendHoverText(ItemStack itemStack, TooltipContext tooltipContext, List<Component> components, TooltipFlag tooltipFlag) {
        components.add(definition.getComponent());

        super.appendHoverText(itemStack, tooltipContext, components, tooltipFlag);
    }

    public String getName() { return definition.getName(); }
    public String getSymbol() { return definition.toString(); }
    public int getAtomicNumber() { return definition.getAtomicNumber(); }
    public MatterState getElementState() { return definition.getMatterState(); }
    public float getFreezingPoint() { return definition.getFreezingPoint(); }
    public float getMeltingPoint() { return definition.getMeltingPoint(); }
    public float getBoilingPoint() { return definition.getBoilingPoint(); }

    public float getDefaultTemp() {
        return switch(getElementState()) {
            case SOLID, UNSTABLE -> getFreezingPoint();
            case LIQUID -> getMeltingPoint();
            case GAS -> getBoilingPoint();
        };
    }

    @Override
    public IChemicalDefinition getChemicalDefinition() {
        return definition;
    }

    @Override
    public Formula getFormula() {
        return ModernElements.getInstance().getFormulaRegistry().get(definition.getName());
    }

    @Override
    public String getReadableFormula(float amount) {
        return getName() + (amount > 1 ? amount : "");
    }

    @Override
    public String getFormulaString(float amount) {
        return getSymbol() + (amount > 1 ? amount : "");
    }
}
