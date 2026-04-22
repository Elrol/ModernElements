package dev.elrol.arrow.modernelements.data;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import dev.elrol.arrow.modernelements.ModernElements;
import dev.elrol.arrow.modernelements.items.CompoundItem;
import dev.elrol.arrow.modernelements.items.ElementItem;
import dev.elrol.arrow.modernelements.libs.ChemUtils;
import dev.elrol.arrow.modernelements.libs.MEConstants;
import dev.elrol.arrow.modernelements.registries.FormulaRegistry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.material.Fluid;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.HashSet;
import java.util.Set;

public class ChemicalStack {
    public static final Codec<ChemicalStack> CODEC = Codec.recursive("ChemicalStack", self ->
            RecordCodecBuilder.create(instance -> instance.group(
                    ResourceLocation.CODEC.fieldOf("chemicalItem").forGetter(ChemicalStack::getChemicalItemID),
                Codec.FLOAT.fieldOf("amount").forGetter(ChemicalStack::getAmount)
        ).apply(instance, ChemicalStack::new
            )));

    public static final StreamCodec<FriendlyByteBuf, ChemicalStack> STREAM_CODEC =
            ByteBufCodecs.fromCodec(CODEC).cast();

    ResourceLocation chemicalItem;
    //TODO change this to be a float and add support for partial chemical stacks. Mainly for things like logs, planks and sticks so they can have the same formula without having to have so much stuff in them
    float amount;

    public ChemicalStack(Item chemicalItem, float amount) {
        this(BuiltInRegistries.ITEM.getKey(chemicalItem), amount);
    }

    public ChemicalStack(ResourceLocation chemicalItem, float amount) {
        this.chemicalItem = chemicalItem;
        this.amount = amount;
    }

    public ChemicalStack(String chemicalID, float amount) {
        this(MEConstants.makeResourceLocation(chemicalID), amount);
    }

    @Nullable
    public Item getChemicalItem() { return BuiltInRegistries.ITEM.get(chemicalItem); }

    @Nullable
    public Fluid getChemicalFluid() { return BuiltInRegistries.FLUID.get(chemicalItem); }

    public ResourceLocation getChemicalItemID() { return chemicalItem; }
    public float getAmount() { return amount; }
    public void setAmount(float amount) { this.amount = amount; }

    public boolean isElement() {
        return getChemicalItem() instanceof ElementItem;
    }


    public boolean isCompound() {
        return getChemicalItem() instanceof CompoundItem;
    }

    @NotNull
    public Formula getFormula() {
        return getFormula(new HashSet<>());
    }

    public Formula getFormula(Set<ResourceLocation> visited) {
        if(visited.contains(chemicalItem)) return Formula.empty();
        visited.add(chemicalItem);

        Item item = getChemicalItem();
        Formula result;

        if(item == null) {
            result = ModernElements.getInstance().getFormulaRegistry().getFluid(chemicalItem, visited).copy();
        } else if(item instanceof IFormulaProvider provider) {
            result = provider.getFormula().copy();
        } else {
            result = ModernElements.getInstance().getFormulaRegistry().get(chemicalItem, visited).copy();
        }
        visited.remove(chemicalItem);
        return result;
    }

    /**
     * Takes the components of this Chemical and formats it into a readable formula
     * @return The bare formula without subscript
     */
    public String getFormulaString() {
        Item item = getChemicalItem();

        if(item instanceof ElementItem element) {
            return element.getChemicalDefinition().getDisplayName() + (amount > 1 ? amount : "");
        }

        if(item instanceof CompoundItem compound) {
            String formString = compound.getDefinition().getDisplayName();
            return amount != 1 ? "(" + formString + ")" + amount : formString;
        }

        Formula formula = getFormula().scale(amount);
        if(formula.isEmpty()) return "";

        String formString = formula.toString();
        return amount != 1 ? "(" +  formString + ")" + amount : formString;
    }

    public String getReadableFormula() {
        Item item = getChemicalItem();
        if(item instanceof ElementItem element) {
            return element.getSymbol() + (amount != 1 ? amount : "");
        }

        if(item instanceof CompoundItem compound) {
            String formString = ChemUtils.formatChemId(compound.getDefinition().getName());
            return "(" + formString + ")" + (amount != 1 ? amount : "");
        }

        Formula formula = getFormula().scale(amount);
        if(formula.isEmpty()) return "";

        if(formula.getComponents().size() == 1) {
            return formula.getComponents().getFirst().getReadableFormula();
        }

        String formString = formula.toReadableString();
        return amount != 1 ? "(" +  formString + ")" + amount : formString;
    }

    public float getMolecularWeight() {
        return getMolecularWeight(new HashSet<>());
    }

    public float getMolecularWeight(Set<Formula> visited) {
        Item item = getChemicalItem();
        if (item instanceof IChemicalObject object) {
            return object.getChemicalDefinition().getMolecularWeight() * amount;
        }

        Formula formula = getFormula();
        if (formula.isEmpty()) return 0;
        return formula.getMolecularWeight(visited) * amount;
    }

    public boolean isEqual(ChemicalStack other) {
        return amount == other.amount && areItemsEqual(other);
    }

    public boolean areItemsEqual(ChemicalStack other) {
        return chemicalItem.equals(other.chemicalItem);
    }

    public boolean merge(ChemicalStack other) {
        if(!areItemsEqual(other)) return false;
        amount += other.amount;
        return true;
    }

    public ChemicalStack copy() {
        return new ChemicalStack(chemicalItem, amount);
    }
}
