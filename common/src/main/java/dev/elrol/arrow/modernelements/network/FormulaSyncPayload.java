package dev.elrol.arrow.modernelements.network;

import dev.elrol.arrow.modernelements.data.Formula;
import dev.elrol.arrow.modernelements.libs.MEConstants;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.NotNull;

import java.util.HashMap;
import java.util.Map;

public record FormulaSyncPayload(
        HashMap<ResourceLocation, Formula> itemFormulas,
        HashMap<ResourceLocation, Formula> fluidFormulas
) implements CustomPacketPayload {

    public static final Type<FormulaSyncPayload> TYPE = new Type<>(MEConstants.makeResourceLocation("formula_sync"));

    public static final StreamCodec<FriendlyByteBuf, FormulaSyncPayload> CODEC = StreamCodec.of(
            (buf, payload) -> {
                // By putting the reference to Formula.STREAM_CODEC inside the lambda,
                // we ensure Formula is fully loaded before this line ever runs.
                StreamCodec<FriendlyByteBuf, Map<ResourceLocation, Formula>> mapCodec =
                        ByteBufCodecs.map(HashMap::new, ResourceLocation.STREAM_CODEC, Formula.STREAM_CODEC);

                mapCodec.encode(buf, payload.itemFormulas());
                mapCodec.encode(buf, payload.fluidFormulas());
            },
            buf -> {
                StreamCodec<FriendlyByteBuf, Map<ResourceLocation, Formula>> mapCodec =
                        ByteBufCodecs.map(HashMap::new, ResourceLocation.STREAM_CODEC, Formula.STREAM_CODEC);

                HashMap<ResourceLocation, Formula> items = new HashMap<>(mapCodec.decode(buf));
                HashMap<ResourceLocation, Formula> fluids = new HashMap<>(mapCodec.decode(buf));
                return new FormulaSyncPayload(items, fluids);
            }
    );

    @Override
    @NotNull
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}