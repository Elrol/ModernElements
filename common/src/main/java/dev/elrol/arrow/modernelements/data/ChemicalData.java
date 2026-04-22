package dev.elrol.arrow.modernelements.data;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;

public record ChemicalData(String id, float temp, int color) {
    public static final Codec<ChemicalData> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            Codec.STRING.fieldOf("id").forGetter(ChemicalData::id),
            Codec.FLOAT.fieldOf("temp").forGetter(ChemicalData::temp),
            Codec.INT.fieldOf("color").forGetter(ChemicalData::color)
    ).apply(instance, ChemicalData::new));

    public static final StreamCodec<ByteBuf, ChemicalData> STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.STRING_UTF8, ChemicalData::id,
            ByteBufCodecs.FLOAT, ChemicalData::temp,
            ByteBufCodecs.INT, ChemicalData::color,
            ChemicalData::new
    );
}
