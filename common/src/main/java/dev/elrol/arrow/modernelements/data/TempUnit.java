package dev.elrol.arrow.modernelements.data;

public enum TempUnit {
    CELSIUS("°C"),
    FAHRENHEIT("°F"),
    KELVIN("K");

    private final String suffix;
    TempUnit(String suffix) {
        this.suffix = suffix;
    }

    public String format(float celsius) {
        float converted = switch (this) {
            case CELSIUS -> celsius;
            case KELVIN -> celsius + 273.15f;
            case FAHRENHEIT -> (celsius * 1.8f) + 32;
        };
        return String.format("%.1f%s", converted, suffix);
    }
}
