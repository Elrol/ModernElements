package dev.elrol.arrow.modernelements.fabric;

import dev.architectury.networking.NetworkManager;
import dev.architectury.platform.Platform;
import dev.architectury.registry.registries.DeferredRegister;
import dev.elrol.arrow.modernelements.ModernElements;
import dev.elrol.arrow.modernelements.network.FormulaSyncPayload;
import dev.elrol.arrow.modernelements.registries.CompoundRegistry;
import dev.elrol.arrow.modernelements.registries.ModTabRegistry;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;

public final class ModernelementsFabric implements ModInitializer {
    @Override
    public void onInitialize() {
        // 1. Initialize core registries
        ModernElements.init(DeferredRegister::register);
        ModernElements.getInstance().update();

        // 2. Register the Payload with Architectury FIRST
        // This replaces the manual PayloadTypeRegistry call and satisfies Architectury's internal maps
        if(Platform.getEnv() == EnvType.SERVER)
            NetworkManager.registerS2CPayloadType(FormulaSyncPayload.TYPE, FormulaSyncPayload.CODEC);

        // 3. Keep your Join event, but Architectury's sendToPlayer should work now
        ServerPlayConnectionEvents.JOIN.register((handler, sender, server) -> {
            ModernElements.getInstance().getFormulaRegistry().syncToPlayer(handler.getPlayer());
        });

        // 4. Data pack reload sync
        ServerLifecycleEvents.END_DATA_PACK_RELOAD.register((server, resourceManager, success) -> {
            server.getPlayerList().getPlayers().forEach(player ->
                    ModernElements.getInstance().getFormulaRegistry().syncToPlayer(player)
            );
        });
    }
}
