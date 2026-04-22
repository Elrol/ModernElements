package dev.elrol.arrow.modernelements.neoforge.mixin;

import dev.elrol.arrow.modernelements.libs.FormulaTooltipHelper;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.neoforged.neoforge.fluids.FluidStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.ArrayList;
import java.util.List;

@Mixin(value = FluidStack.class, remap = false)
public abstract class FluidTypeMixin {

    @Inject(method = "getHoverName", at = @At("RETURN"), cancellable = true)
    private void modernelements$getHoverName(CallbackInfoReturnable<Component> cir) {
        Component originalName = cir.getReturnValue();
        FluidStack stack = (FluidStack) (Object) this;

        List<Component> extraTooltips = new ArrayList<>();
        FormulaTooltipHelper.addTooltip(dev.architectury.fluid.FluidStack.create(stack.getFluid(), 25), 25, extraTooltips);

        if(!extraTooltips.isEmpty()) {
            MutableComponent mutableComponent = originalName.copy();
            for (Component line : extraTooltips) {
                mutableComponent
                        .append(Component.literal("\n"))
                        .append(line);
            }
            cir.setReturnValue(mutableComponent);
        }
    }

}
