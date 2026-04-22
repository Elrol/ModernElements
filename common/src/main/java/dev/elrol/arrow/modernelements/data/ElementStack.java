package dev.elrol.arrow.modernelements.data;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import dev.elrol.arrow.modernelements.ModernElements;
import net.minecraft.world.item.Item;

public class ElementStack {

    public static final Codec<ElementStack> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            Codec.INT.fieldOf("atomicNumber").forGetter(ElementStack::getAtomicNumber),
            Codec.INT.fieldOf("amount").forGetter(ElementStack::getAmount)
    ).apply(instance, ElementStack::new));

    int atomicNumber;
    int amount;

    public ElementStack(int atomicNumber, int amount) {
        this.atomicNumber = atomicNumber;
        this.amount = amount;
    }

    public int getAtomicNumber() {
        return atomicNumber;
    }
    public int getAmount() {
        return amount;
    }

    public Item getElement() {
        return ModernElements.getInstance().getElementRegistry().get(atomicNumber);
    }

}
