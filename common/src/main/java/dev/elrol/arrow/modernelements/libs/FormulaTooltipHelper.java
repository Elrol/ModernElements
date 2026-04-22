package dev.elrol.arrow.modernelements.libs;

import dev.architectury.fluid.FluidStack;
import dev.elrol.arrow.modernelements.ModernElements;
import dev.elrol.arrow.modernelements.config.MEClientConfig;
import dev.elrol.arrow.modernelements.data.Formula;
import dev.elrol.arrow.modernelements.data.IChemicalAttributes;
import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.material.Fluid;

import java.util.List;

public class FormulaTooltipHelper {

    public static void addTooltip(FluidStack fluidStack, long amountPerFormula, List<Component> tooltips) {
        if (fluidStack.isEmpty() || amountPerFormula <= 0) return;

        Fluid fluid = fluidStack.getFluid();
        ResourceLocation id = fluid.arch$registryName();

        if(id == null) {
            System.out.println("Fluid ID was null: " + fluidStack);
            return;
        }

        long amount = fluidStack.getAmount();
        int formulaAmount = (int)(amount / amountPerFormula);

        if (formulaAmount <= 0 && amount > 0) formulaAmount = 1;

        if(fluid instanceof IChemicalAttributes chemAttributes) {
            tooltips.add(chemAttributes.getAttributes().getDefinition().getComponent());
            return;
        }

        Formula formula = ModernElements.getInstance().getFormulaRegistry().getFluid(id);
        if(formula.isEmpty()) return;

        if(formula.isValid()) {
            if(!Screen.hasShiftDown()) {
                tooltips.add(Component.empty()
                        .append(Component.literal("[").withStyle(ChatFormatting.DARK_AQUA))
                        .append(Component.literal("Hold ").withStyle(ChatFormatting.AQUA))
                        .append(Component.literal("Shift").withStyle(ChatFormatting.GREEN))
                        .append(Component.literal(" for Formula").withStyle(ChatFormatting.AQUA))
                        .append(Component.literal("]").withStyle(ChatFormatting.DARK_AQUA)));
            } else {
                try {
                    String form;
                    if(MEClientConfig.advancedTooltip) {
                        form = formulaAmount == 1 ? formula.toString() : "(" + formula + ")" + formulaAmount;
                    } else {
                        form = formulaAmount == 1 ? formula.toReadableString() : "(" + formula.toReadableString() + ")" + formulaAmount;
                    }

                    if (form.isEmpty())
                        throw new RuntimeException("Formula is empty");
                    tooltips.add(ChemUtils.toSubscript(form));
                } catch (Exception e) {
                    System.out.println("Formula was empty for: " + fluid.arch$registryName() + ": \n" + e.getMessage());
                }
            }
        }
    }

}
