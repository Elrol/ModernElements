package dev.elrol.arrow.modernelements.data;

public record StateTemperature(float temp, String unit) {
    public static final StateTemperature ROOM_TEMP = new StateTemperature(25.0f, "");
}
