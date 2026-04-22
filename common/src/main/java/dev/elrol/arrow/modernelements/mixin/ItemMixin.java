package dev.elrol.arrow.modernelements.mixin;

import dev.elrol.arrow.modernelements.ModernElements;
import dev.elrol.arrow.modernelements.api.registries.IFormulaRegistry;
import dev.elrol.arrow.modernelements.config.MEClientConfig;
import dev.elrol.arrow.modernelements.data.Formula;
import dev.elrol.arrow.modernelements.libs.ChemUtils;
import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.TooltipFlag;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;

@Mixin(Item.class)
public class ItemMixin {

    @Inject(method = "appendHoverText", at = @At("TAIL"))
    public void modernelements$appendHoverText(ItemStack itemStack, Item.TooltipContext tooltipContext, List<Component> list, TooltipFlag tooltipFlag, CallbackInfo ci) {
        Item self = (Item) (Object) this;
        if(self.equals(Items.AIR)) return;

        Formula formula = ModernElements.getInstance().getFormulaRegistry().get(self);
        if(formula != null && formula.isValid()) {
            if(!Screen.hasShiftDown()) {
                list.add(Component.empty()
                        .append(Component.literal("[").withStyle(ChatFormatting.DARK_AQUA))
                        .append(Component.literal("Hold ").withStyle(ChatFormatting.AQUA))
                        .append(Component.literal("Shift").withStyle(ChatFormatting.GREEN))
                        .append(Component.literal(" for Formula").withStyle(ChatFormatting.AQUA))
                        .append(Component.literal("]").withStyle(ChatFormatting.DARK_AQUA)));
            } else {
                String form = MEClientConfig.advancedTooltip ? formula.toString() : formula.toReadableString();
                if (!form.isEmpty())
                    list.add(ChemUtils.toSubscript(form));
            }
        }
    }

}
