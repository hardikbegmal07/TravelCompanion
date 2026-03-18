package com.example.travelcompanion.converters;

import static com.example.travelcompanion.model.UnitType.CELSIUS;
import static com.example.travelcompanion.model.UnitType.FAHRENHEIT;
import static com.example.travelcompanion.model.UnitType.KELVIN;

import com.example.travelcompanion.model.ConversionResult;
import com.example.travelcompanion.model.UnitType;

public class TemperatureConverter {

    public static ConversionResult convert(UnitType from, UnitType to, double value) {

        double result = 0.0;

        if(from.equals(CELSIUS) && to.equals(FAHRENHEIT))
            result = (value * 1.8) + 32;

        if(from.equals(FAHRENHEIT) && to.equals(CELSIUS))
            result = (value - 32) / 1.8;

        if(from.equals(CELSIUS) && to.equals(KELVIN))
            result = value + 273.15;

        if(from.equals(KELVIN) && to.equals(CELSIUS))
            result = value - 273.15;

        return new ConversionResult(result, to.getDisplayName());
    }
}
