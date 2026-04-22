package dev.elrol.arrow.modernelements.data;

import com.mojang.serialization.Codec;
import net.minecraft.util.StringRepresentable;
import org.jetbrains.annotations.NotNull;

public enum CompoundType implements StringRepresentable {
    ACID("acid"),           // Corrosive liquids (Sulfuric Acid, HCl)
    ALLOY("alloy"),         // Mixed metals (Steel, Bronze) - though often considered mixtures.
    BASE("base"),           // Ionic bonds (Table salt, Potassium Nitrate)
    ION("ion"),           // Ionic bonds (Table salt, Potassium Nitrate)
    HALIDE("halide"),           // Alkaline (Lye, Ammonia)
    ORGANIC("organic"),     // Carbon-based (Methane, Glucose)
    OXIDE("oxide"),         // Metal + Oxygen (Rust, Alumina)
    SALT("salt");       // Group 17 compounds (Silver Iodide, Fluorides)

    private final String name;

    CompoundType(String name) {
        this.name = name;
    }

    public static final Codec<CompoundType> CODEC = StringRepresentable.fromValues(CompoundType::values);

    @Override
    public @NotNull String getSerializedName() {
        return name;
    }
}
