package dev.elrol.arrow.modernelements.data;

public interface IFormulaProvider {
    Formula getFormula();

    default String getFormulaString(float amount) {
        Formula formula = getFormula();
        if(formula.isEmpty() || !formula.isValid()) return "";
        return (amount != 1 ? "(" + formula + ")" + amount : formula.toString());
    }

    default String getReadableFormula(float amount) {
        Formula formula = getFormula();
        if(formula.isEmpty() || !formula.isValid()) return "";
        return (amount != 1 ? "(" + formula.toReadableString() + ")" + amount : formula.toReadableString());
    }
}
