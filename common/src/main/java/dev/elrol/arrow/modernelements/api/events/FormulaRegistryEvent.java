package dev.elrol.arrow.modernelements.api.events;

import dev.architectury.event.Event;
import dev.architectury.event.EventFactory;
import dev.elrol.arrow.modernelements.api.registries.IElementRegistry;
import dev.elrol.arrow.modernelements.api.registries.IFormulaRegistry;

public interface FormulaRegistryEvent {

    Event<FormulaRegistryEvent> EVENT = EventFactory.createLoop(FormulaRegistryEvent.class);

    void register(IFormulaRegistry registry);
}
