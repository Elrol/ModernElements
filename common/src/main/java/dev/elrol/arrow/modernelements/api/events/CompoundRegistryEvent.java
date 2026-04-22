package dev.elrol.arrow.modernelements.api.events;

import dev.architectury.event.Event;
import dev.architectury.event.EventFactory;
import dev.elrol.arrow.modernelements.api.registries.ICompoundRegistry;
import dev.elrol.arrow.modernelements.api.registries.IElementRegistry;

public interface CompoundRegistryEvent {

    Event<CompoundRegistryEvent> EVENT = EventFactory.createLoop(CompoundRegistryEvent.class);

    void register(ICompoundRegistry registry);
}
