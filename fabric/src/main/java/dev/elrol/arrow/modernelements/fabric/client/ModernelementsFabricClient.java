package dev.elrol.arrow.modernelements.fabric.client;

import dev.architectury.core.fluid.ArchitecturyFluidAttributes;
import dev.architectury.networking.NetworkManager;
import dev.architectury.registry.registries.RegistrySupplier;
import dev.elrol.arrow.modernelements.ModernElements;
import dev.elrol.arrow.modernelements.blocks.GasBlock;
import dev.elrol.arrow.modernelements.data.ChemicalGasAttributes;
import dev.elrol.arrow.modernelements.network.FormulaSyncPayload;
import dev.elrol.arrow.modernelements.registries.GasesRegistry;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.client.render.fluid.v1.FluidRenderHandlerRegistry;
import net.minecraft.world.level.material.Fluid;

public final class ModernelementsFabricClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ModernElements.initClient();

        GasesRegistry.getGasAttributes().forEach(this::register);

        //public static <T extends CustomPacketPayload> void registerReceiver(
        // Side side,
        // CustomPacketPayload.Type<T> id,
        // StreamCodec<? super RegistryFriendlyByteBuf, T> codec,
        // NetworkReceiver<T> receiver) {

        NetworkManager.registerReceiver(
                NetworkManager.s2c(),
                FormulaSyncPayload.TYPE,
                FormulaSyncPayload.CODEC,
                (payload, context) ->
                        context.queue(() ->
                                ModernElements.getInstance().getFormulaRegistry().loadFormulaPayload(payload))
        );
    }

    private void register(String id, ArchitecturyFluidAttributes attributes) {
        ChemicalRenderHandler handler = new ChemicalRenderHandler(attributes);
        FluidRenderHandlerRegistry.INSTANCE.register(attributes.getSourceFluid(),handler);
        FluidRenderHandlerRegistry.INSTANCE.register(attributes.getFlowingFluid(),handler);
    }
}
