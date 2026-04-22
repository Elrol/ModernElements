package dev.elrol.arrow.modernelements.items;

import dev.elrol.arrow.modernelements.config.MEClientConfig;
import dev.elrol.arrow.modernelements.data.IChemicalDefinition;
import dev.elrol.arrow.modernelements.data.IChemicalObject;
import dev.elrol.arrow.modernelements.libs.ChemUtils;
import dev.elrol.arrow.modernelements.libs.ColorUtils;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.BucketItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.material.Fluid;

import java.util.List;

public class ChemicalGasBucketItem extends BucketItem implements IChemicalObject {

    private final IChemicalDefinition definition;

    public ChemicalGasBucketItem(Fluid fluid, Properties properties, IChemicalDefinition definition) {
        super(fluid, properties);
        this.definition = definition;
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext tooltipContext, List<Component> components, TooltipFlag tooltipFlag) {
        if(definition == null) return;

        String chemicalId = definition.getName();

        Item chemItem = ChemUtils.getChemicalFromID(chemicalId);
        if(chemItem instanceof ElementItem element) {
            components.add(Component.empty()
                    .append(Component.literal(element.getSymbol()).withStyle(ChatFormatting.AQUA))
                    .append(" (")
                    .append(Component.literal(String.valueOf(element.getAtomicNumber())).withStyle(ChatFormatting.GOLD))
                    .append(")"));
        } else if(chemItem instanceof CompoundItem compound) {
            components.add(ChemUtils.toSubscript(compound.getDefinition().toString().toUpperCase()));
        }
        float temp = definition.getBoilingPoint();
        components.add(Component.literal(MEClientConfig.selectedUnit.format(temp)).withStyle(ColorUtils.getDynamicTempTextColor(temp)));

        super.appendHoverText(stack, tooltipContext, components, tooltipFlag);
    }

    public int getChemicalColor() { return definition == null ? 0 : definition.getOpaqueChemicalColor(); }

    @Override
    public IChemicalDefinition getChemicalDefinition() {
        return definition;
    }

}
