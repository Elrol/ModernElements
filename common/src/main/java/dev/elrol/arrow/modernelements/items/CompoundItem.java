package dev.elrol.arrow.modernelements.items;

import dev.elrol.arrow.modernelements.data.*;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;

import java.util.List;

public class CompoundItem extends Item implements IFormulaProvider, IChemicalObject {
    private CompoundDefinition definition;

    public CompoundItem(Properties properties, CompoundDefinition definition) {
        super(properties);
        this.definition = definition;
    }

    @Override
    public void appendHoverText(ItemStack itemStack, TooltipContext tooltipContext, List<Component> components, TooltipFlag tooltipFlag) {
        components.add(definition.getComponent());
        super.appendHoverText(itemStack, tooltipContext, components, tooltipFlag);
    }

    public CompoundDefinition getDefinition() { return definition; }

    public void setDefinition(CompoundDefinition definition) {
        this.definition = definition;
    }

    @Override
    public Formula getFormula() {
        return definition.getFormula();
    }

    @Override
    public IChemicalDefinition getChemicalDefinition() {
        return definition;
    }

}
