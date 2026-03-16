package com.example.travelcompanion.model;

public enum UnitType {

    // CATEGORY
    USD("USD"),
    AUD("AUD"),
    EUR("EUR"),
    JPY("JPY"),
    GBP("GBP"),

    // Temperature
    CELSIUS("Celsius"),
    FAHRENHEIT("Fahrenheit"),
    KELVIN("Kelvin"),

    // Fuel
    MPG("MPG"),
    KM_PER_LITER("KM/L"),
    GALLON("Gallon"),
    LITER("Litre"),
    NAUTICAL_MILE("Nautical Mile"),
    KILOMETER("Kilometer");

    private final String displayName;

    UnitType(String displayName) {
        this.displayName = displayName;
    }

    public static UnitType fromDisplayName(String text) {

        for(UnitType unit : UnitType.values()) {
            if(unit.getDisplayName().equalsIgnoreCase(text)) {
                return unit;
            }
        }
        throw new IllegalArgumentException("Unknown unit: " + text);
    }

    public String getDisplayName() {
        return displayName;
    }

}
