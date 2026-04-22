package dev.elrol.arrow.modernelements.neoforge.mixin;

import com.mojang.datafixers.util.Either;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.FormattedText;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Style;
import net.minecraft.world.inventory.tooltip.TooltipComponent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

import java.util.ArrayList;
import java.util.List;

@Mixin(value = GuiGraphics.class)
public abstract class GuiGraphicsMixin {

    @ModifyVariable(
            method = "renderComponentTooltipFromElements",
            at = @At("HEAD"),
            argsOnly = true,
            remap = false
    )
    private List<Either<FormattedText, TooltipComponent>> modernelements$splitFluidElements(List<Either<FormattedText, TooltipComponent>> elements) {
        if (elements == null || elements.isEmpty()) return elements;

        List<Either<FormattedText, TooltipComponent>> newList = new ArrayList<>();
        boolean foundNewline = false;

        for (var either : elements) {
            if (either.left().isPresent() && either.left().get() instanceof Component fullComponent) {
                String rawText = fullComponent.getString();

                if (rawText.contains("\n")) {
                    foundNewline = true;

                    MutableComponent currentLine = Component.empty();

                    fullComponent.visit((style, partText) -> {
                        String[] lines = partText.split("\n", -1);

                        for (int i = 0; i < lines.length; i++) {
                            if (!lines[i].isEmpty()) {
                                currentLine.append(Component.literal(lines[i]).withStyle(style));
                            }

                            if (i < lines.length - 1) {
                                newList.add(Either.left(currentLine.copy()));
                                currentLine.getSiblings().clear();
                                currentLine.setStyle(fullComponent.getStyle());
                            }
                        }
                        return java.util.Optional.empty();
                    }, fullComponent.getStyle());

                    if (!currentLine.getString().isEmpty()) {
                        newList.add(Either.left(currentLine));
                    }
                    continue;
                }
            }
            newList.add(either);
        }

        return foundNewline ? newList : elements;
    }

}
