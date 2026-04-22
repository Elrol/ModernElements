package dev.elrol.arrow.modernelements.api.events;

import dev.architectury.event.Event;
import dev.architectury.event.EventFactory;
import dev.elrol.arrow.modernelements.api.registries.IElementRegistry;

public interface ElementRegistryEvent {

    Event<ElementRegistryEvent> EVENT = EventFactory.createLoop(ElementRegistryEvent.class);

    void register(IElementRegistry registry);
}
