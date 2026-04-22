package dev.elrol.arrow.modernelements.items;

import dev.elrol.arrow.modernelements.config.MEClientConfig;
import dev.elrol.arrow.modernelements.data.IChemicalDefinition;
import dev.elrol.arrow.modernelements.data.IChemicalObject;
import dev.elrol.arrow.modernelements.libs.ChemUtils;
import dev.elrol.arrow.modernelements.libs.ColorUtils;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;

import java.util.List;

public class ChemicalItem extends Item implements IChemicalObject {

    private final IChemicalDefinition definition;

    public ChemicalItem(Properties properties, IChemicalDefinition definition) {
        super(properties);
        this.definition = definition;
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext tooltipContext, List<Component> components, TooltipFlag tooltipFlag) {
        if(definition == null) return;
        components.add(definition.getComponent());
        float temp = definition.getFreezingPoint();
        components.add(Component.literal(MEClientConfig.selectedUnit.format(temp)).withStyle(ColorUtils.getDynamicTempTextColor(temp)));

        super.appendHoverText(stack, tooltipContext, components, tooltipFlag);
    }

    public int getChemicalColor() { return definition == null ? 0 : definition.getOpaqueChemicalColor(); }

    @Override
    public IChemicalDefinition getChemicalDefinition() {
        return definition;
    }

}
