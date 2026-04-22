package dev.elrol.arrow.modernelements.listeners;

import com.google.gson.JsonElement;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.JsonOps;
import dev.elrol.arrow.modernelements.ModernElements;
import dev.elrol.arrow.modernelements.api.events.FormulaRegistryEvent;
import dev.elrol.arrow.modernelements.api.registries.IFormulaRegistry;
import dev.elrol.arrow.modernelements.data.Formula;
import dev.elrol.arrow.modernelements.libs.MEConstants;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.server.packs.resources.SimpleJsonResourceReloadListener;
import net.minecraft.util.profiling.InactiveProfiler;
import net.minecraft.util.profiling.ProfilerFiller;
import org.slf4j.Logger;

import java.util.Map;

public class FormulaReloadListener extends SimpleJsonResourceReloadListener {
    private static final Logger LOGGER = LogUtils.getLogger();

    public FormulaReloadListener() {
        super(MEConstants.GSON, "formulas");
    }

    @Override
    protected void apply(Map<ResourceLocation, JsonElement> object, ResourceManager resourceManager, ProfilerFiller profilerFiller) {
        LOGGER.info("ModernElements: Starting FormulaReloadListener");
        IFormulaRegistry registry = ModernElements.getInstance().getFormulaRegistry();

        object.forEach((id, json) -> {
            Formula.CODEC.parse(JsonOps.INSTANCE, json).ifSuccess(formula -> {
                String path = id.getPath();
                if (path.startsWith("item/")) {
                    LOGGER.info("ModernElements: Item Formula: {}", id);

                    ResourceLocation cleanId = ResourceLocation.fromNamespaceAndPath(
                            id.getNamespace(),
                            path.substring(5) // remove "item/"
                    );
                    registry.register(cleanId, formula);
                } else if (path.startsWith("fluid/")) {
                    LOGGER.info("ModernElements: Fluid Formula: {}", id);

                    ResourceLocation cleanId = ResourceLocation.fromNamespaceAndPath(
                            id.getNamespace(),
                            path.substring(6) // remove "fluid/"
                    );
                    registry.registerFluid(cleanId, formula);
                } else {
                    LOGGER.info("ModernElements: Fallback Formula: {}", id);
                    registry.register(id, formula);
                }
            });
        });

        LOGGER.info("ModernElements: JSON Formulas loaded, firing FormulaRegistryEvent.");
        FormulaRegistryEvent.EVENT.invoker().register(registry);
    }

    public void load(ResourceManager manager) {
        Map<ResourceLocation, JsonElement> map = prepare(manager, InactiveProfiler.INSTANCE);
        apply(map, manager, InactiveProfiler.INSTANCE);
    }
}
