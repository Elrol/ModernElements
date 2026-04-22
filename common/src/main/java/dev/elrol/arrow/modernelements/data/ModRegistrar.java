package dev.elrol.arrow.modernelements.data;

import dev.architectury.registry.registries.DeferredRegister;

@FunctionalInterface
public interface ModRegistrar {
    void register(DeferredRegister<?> reg);
}
