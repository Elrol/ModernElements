package dev.elrol.arrow.modernelements.data;

import com.mojang.serialization.Codec;
import net.minecraft.util.StringRepresentable;
import org.jetbrains.annotations.NotNull;

public enum MatterState implements StringRepresentable {
    SOLID("solid"),
    LIQUID("liquid"),
    GAS("gas"),
    UNSTABLE("unstable");

    public static final Codec<MatterState> CODEC = StringRepresentable.fromValues(MatterState::values);

    private final String name;
    MatterState(String name) { this.name = name; }
    public @NotNull String getSerializedName() { return name; }
}
