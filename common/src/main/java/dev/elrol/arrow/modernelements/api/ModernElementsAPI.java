package dev.elrol.arrow.modernelements.api;

import dev.elrol.arrow.modernelements.api.registries.ICompoundRegistry;
import dev.elrol.arrow.modernelements.api.registries.IElementRegistry;
import dev.elrol.arrow.modernelements.api.registries.IFormulaRegistry;
import dev.elrol.arrow.modernelements.data.ModRegistrar;
import dev.elrol.arrow.modernelements.listeners.FormulaReloadListener;

public interface ModernElementsAPI {

    void init(ModRegistrar registrar);
    void update();

    ICompoundRegistry getCompoundRegistry();
    IElementRegistry getElementRegistry();
    IFormulaRegistry getFormulaRegistry();
    FormulaReloadListener getFormulaReloadListener();
}
