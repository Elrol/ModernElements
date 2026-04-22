package dev.elrol.arrow.modernelements.neoforge;

import dev.architectury.registry.registries.DeferredRegister;
import dev.elrol.arrow.modernelements.ModernElements;
import dev.elrol.arrow.modernelements.libs.MEConstants;
import dev.elrol.arrow.modernelements.neoforge.fluids.ChemFluidTypeExtension;
import dev.elrol.arrow.modernelements.network.FormulaSyncPayload;
import dev.elrol.arrow.modernelements.registries.GasesRegistry;
import dev.elrol.arrow.modernelements.registries.LiquidsRegistry;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.OnDatapackSyncEvent;
import net.neoforged.neoforge.fluids.capability.wrappers.FluidBucketWrapper;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;

@Mod(MEConstants.MOD_ID)
public final class ModernElementsNeoForge {
    public ModernElementsNeoForge(IEventBus bus, ModContainer container) {
        bus.addListener(this::setup);
        bus.addListener(this::clientSetup);
        bus.addListener(this::registerClientExtensions);
        bus.addListener(this::registerCapabilities);
        bus.addListener(this::registerPayloads);

        NeoForge.EVENT_BUS.addListener(this::onDatapackSync);

        ModernElements.init(DeferredRegister::register);
    }

    private void onDatapackSync(OnDatapackSyncEvent event) {
        FormulaSyncPayload payload = new FormulaSyncPayload(
                ModernElements.getInstance().getFormulaRegistry().getChemicalMap(),
                ModernElements.getInstance().getFormulaRegistry().getFluidChemicalMap()
        );

        if (event.getPlayer() != null) {
            event.getPlayer().connection.send(payload);
        } else {
            for (ServerPlayer player : event.getPlayerList().getPlayers()) {
                player.connection.send(payload);
            }
        }
    }

    private void setup(final FMLCommonSetupEvent event) {
        event.enqueueWork(() -> {
            ModernElements.getInstance().update();
        });
    }

    private void registerPayloads(final RegisterPayloadHandlersEvent event) {
        final PayloadRegistrar registrar = event.registrar(MEConstants.MOD_ID);

        registrar.playToClient(
                FormulaSyncPayload.TYPE,
                FormulaSyncPayload.CODEC,
                (payload, context) -> {
                    context.enqueueWork(() -> {
                        ModernElements.getInstance().getFormulaRegistry().loadFormulaPayload(payload);
                    });
                }
        );
    }

    private void clientSetup(final FMLClientSetupEvent event) {
        ModernElements.initClient();
    }

    public void registerClientExtensions(RegisterClientExtensionsEvent event) {
        LiquidsRegistry.getAttributes().values().forEach((attributes) ->
                event.registerFluidType(new ChemFluidTypeExtension(attributes), attributes.getSourceFluid().getFluidType())
        );

        GasesRegistry.getGasAttributes().values().forEach((attributes) ->
                event.registerFluidType(new ChemFluidTypeExtension(attributes), attributes.getSourceFluid().getFluidType())
        );
    }

    public void registerCapabilities(final RegisterCapabilitiesEvent event) {
        LiquidsRegistry.getItems().values().forEach((item) ->
                event.registerItem(Capabilities.FluidHandler.ITEM, (stack, context) -> new FluidBucketWrapper(stack), item.get()));

        GasesRegistry.getItems().values().forEach((item) ->
                event.registerItem(Capabilities.FluidHandler.ITEM, (stack, context) -> new FluidBucketWrapper(stack), item.get()));
    }
}
