package dev.elrol.arrow.modernelements.data;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import dev.elrol.arrow.modernelements.items.ElementItem;
import dev.elrol.arrow.modernelements.libs.ChemUtils;
import dev.elrol.arrow.modernelements.libs.MEConstants;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.ResourceLocation;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Formula {
    public static final Codec<Formula> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            ChemicalStack.CODEC.listOf().fieldOf("components").forGetter(Formula::getComponents)
    ).apply(instance, Formula::new));

    public static final StreamCodec<net.minecraft.network.FriendlyByteBuf, Formula> STREAM_CODEC =
            ChemicalStack.STREAM_CODEC.apply(ByteBufCodecs.list()).map(Formula::new, Formula::getComponents);

    private static final Formula EMPTY = new Formula() {
        public void mix(ChemicalStack chemicalStack) {
            throw new UnsupportedOperationException("Cannot modify the static EMPTY formula");
        }
    };

    private final List<ChemicalStack> components = new ArrayList<>();

    public Formula(){}

    public Formula(String chemicalID, int amount){
        this(ResourceLocation.tryParse(chemicalID), amount);
    }

    public Formula(ResourceLocation chemicalID, int amount) {
        this(new ChemicalStack(chemicalID, amount));
    }

    public Formula(ChemicalStack chemical){
        components.add(chemical);
    }

    public Formula(List<ChemicalStack> components) {
        components.forEach(this::mix);
    }

    public static Formula empty() {
        return EMPTY;
    }

    public void mix(ChemicalStack chemical) {
        ChemicalStack toAdd = chemical.copy();
        boolean wasMerged = components.stream().anyMatch(component -> component.merge(toAdd));
        if(!wasMerged) {
            components.add(toAdd);
        }
    }

    public Formula scale(Float factor) {
        if(this.isEmpty() || factor <= 0f) return new Formula(); // Return a fresh mutable empty
        if(factor == 1.0f) return copy();

        Formula copy = copy();
        for(ChemicalStack component : copy.components) {
            component.setAmount(component.getAmount() * factor);
        }
        copy.components.removeIf(component -> component.getAmount() <= 0.001f);
        return copy;
    }

    public float getMolecularWeight() {
        return getMolecularWeight(new HashSet<>());
    }

    public float getMolecularWeight(Set<Formula> visited) {
        if(!visited.add(this)) {
            return 0.0f;
        }

        float weight = 0;
        for (ChemicalStack component : components) {
            weight += component.getMolecularWeight(visited);
        }

        visited.remove(this);
        return weight;

    }

    public List<ChemicalStack> getComponents() {
        return components;
    }

    public String toReadableString() {
        StringBuilder builder = new StringBuilder();
        components.forEach(c -> {
            builder.append(c.getReadableFormula());
        });
        return builder.toString();
    }

    public String toString() {
        StringBuilder builder = new StringBuilder();
        components.forEach(c -> builder.append(c.getFormulaString()));
        return builder.toString();
    }

    public boolean isEmpty() {
        return components.isEmpty();
    }

    public boolean isValid() {
        return isValid(new HashSet<>());
    }

    private boolean isValid(Set<ResourceLocation> visited) {
        if(isEmpty()) return false;

        return components.stream()
                .allMatch(c ->
                        c.getAmount() > 0 && (isElement(c)
                                || c.getFormula(visited).isValid(visited)));
    }

    public boolean isElement(ChemicalStack stack) {
        return stack.getChemicalItem() instanceof ElementItem;
    }

    public Formula copy() {
        List<ChemicalStack> copies = new ArrayList<>();
        for(ChemicalStack component : this.components) {
            copies.add(component.copy());
        }
        return new Formula(copies);
    }

    public static Formula read(FriendlyByteBuf buf) {
        return STREAM_CODEC.decode(buf);
    }

    public void write(FriendlyByteBuf buf) {
        STREAM_CODEC.encode(buf, this);
    }

    public static class Builder {
        Formula formula = new Formula();

        /**
         * Adds a vanilla MC item to the formula
         * @param item The item's name
         * @param amount The amount to add
         * @return Builder
         */
        public Builder item(String item, float amount){
            return item("minecraft", item, amount);
        }

        public Builder item(String path, String item, float amount){
            return item(ResourceLocation.fromNamespaceAndPath(path, item), amount);
        }

        public Builder item(ResourceLocation location, float amount) {
            formula.mix(new ChemicalStack(location, amount));
            return this;
        }

        public Builder chem(String chemicalID, float amount){
            formula.mix(new ChemicalStack(MEConstants.makeResourceLocation(chemicalID), amount));
            return this;
        }

        /**
         * Turns an array int multiple chemical stacks
         * @param items An even number array where the odd parameter is a string and the even parameter is a float
         * @return the Builder after applying the new chemical stacks
         */
        public Builder chem(Object ...items) {
            ChemUtils.makeChemicalStacks(items).forEach(c -> formula.mix(c));
            return this;
        }

        public Formula build(){
            return formula;
        }
    }
}
