package dev.elrol.arrow.modernelements.libs;

import dev.elrol.arrow.modernelements.ModernElements;
import dev.elrol.arrow.modernelements.data.ChemicalStack;
import dev.elrol.arrow.modernelements.data.Formula;
import dev.elrol.arrow.modernelements.data.MatterState;
import dev.elrol.arrow.modernelements.items.ElementItem;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.world.item.Item;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

public class ChemUtils {

    public static String capitalize(@NotNull String str) {
        return str.substring(0, 1).toUpperCase() + str.substring(1);
    }

    public static String formatChemId(String id) {
        StringBuilder sb = new StringBuilder();

        String[] split = id.split("_");
        for (String s : split) {
            if(!sb.isEmpty()) sb.append(" ");
            sb.append(capitalize(s));
        }

        return sb.toString();
    }

    @NotNull
    public static String getElementSymbol(int atomicNumber) {
        ElementItem item = ModernElements.getInstance().getElementRegistry().get(atomicNumber);
        if(item != null) return item.getSymbol();
        return "";
    }

    @NotNull
    public static MatterState getElementState(int atomicNumber) {
        ElementItem item = ModernElements.getInstance().getElementRegistry().get(atomicNumber);
        if(item != null) return item.getElementState();
        return MatterState.SOLID;
    }

    public static MutableComponent toSubscript(String text) {
        MutableComponent mainComponent = Component.empty();
        if (text == null || text.isEmpty()) return mainComponent;

        text = text.replaceAll("\\.0(?![0-9])", "");

        StringBuilder currentChunk = new StringBuilder();

        // 0 = Letters (Aqua), 1 = Digits (Gold Subscripts), 2 = Parentheses (White)
        int currentMode = -1;

        for (char c : text.toCharArray()) {
            boolean isDigit = Character.isDigit(c);
            boolean isDecimal = (c == '.');
            boolean isBracket = (c == '(' || c == ')');
            int nextMode = isBracket ? 2 : (isDigit || isDecimal ? 1 : 0);

            if (nextMode != currentMode && currentMode != -1) {
                mainComponent.append(buildStyledChunk(currentChunk, currentMode));
                currentChunk.setLength(0);
            }

            currentMode = nextMode;

            if (isDigit) {
                currentChunk.append((char) ('\u2080' + (c - '0')));
            } else {
                currentChunk.append(c);
            }
        }

        mainComponent.append(buildStyledChunk(currentChunk, currentMode));
        return mainComponent;
    }

    // Updated helper to handle the three different styles
    private static MutableComponent buildStyledChunk(StringBuilder chunk, int mode) {
        MutableComponent component = Component.literal(chunk.toString());
        return switch (mode) {
            case 1 -> component.withStyle(ChatFormatting.GOLD);   // Digits
            case 2 -> component.withStyle(ChatFormatting.WHITE);  // Parentheses
            default -> component.withStyle(ChatFormatting.AQUA); // Elements/Letters
        };
    }

    @Nullable
    public static Item getChemicalFromID(String id) {
        Item item = ModernElements.getInstance().getElementRegistry().get(id);
        if(item == null) {
            try {
                item = ModernElements.getInstance().getElementRegistry().get(Integer.parseInt(id));
            } catch (NumberFormatException e) {
                Supplier<Item> supplier = ModernElements.getInstance().getCompoundRegistry().getSupplier(id);
                item = supplier == null ? null : supplier.get();
            }
        }
        return item;
    }

    public static List<ChemicalStack> makeChemicalStacks(Object... objects) {
        List<ChemicalStack> stacks = new ArrayList<>();
        for (int i = 0; i < objects.length; i += 2) {
            if (objects[i] instanceof String id && objects[i + 1] instanceof Number amount) {
                stacks.add(new ChemicalStack(id, amount.floatValue()));
            }
        }
        return stacks;
    }

    public static Formula makeFormula(Object... objects) {
        return new Formula(makeChemicalStacks(objects));
    }

}
