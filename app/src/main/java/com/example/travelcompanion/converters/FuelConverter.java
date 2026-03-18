package com.example.travelcompanion.converters;

import static com.example.travelcompanion.model.UnitType.GALLON;
import static com.example.travelcompanion.model.UnitType.KILOMETER;
import static com.example.travelcompanion.model.UnitType.KM_PER_LITER;
import static com.example.travelcompanion.model.UnitType.LITER;
import static com.example.travelcompanion.model.UnitType.MPG;
import static com.example.travelcompanion.model.UnitType.NAUTICAL_MILE;

import com.example.travelcompanion.model.ConversionResult;
import com.example.travelcompanion.model.UnitType;

public class FuelConverter {

    public static ConversionResult convert(UnitType from, UnitType to, double value) {

        double result = 0.0;

        if (from.equals(MPG) && to.equals(KM_PER_LITER))
            result = value * 0.425;

        if (from.equals(KM_PER_LITER) && to.equals(MPG))
            result = value / 0.425;

        if (from.equals(GALLON) && to.equals(LITER))
            result = value * 3.785;

        if (from.equals(LITER) && to.equals(GALLON))
            result = value / 3.785;

        if (from.equals(NAUTICAL_MILE) && to.equals(KILOMETER))
            result = value * 1.852;

        if (from.equals(KILOMETER) && to.equals(NAUTICAL_MILE))
            result = value / 1.852;

        return new ConversionResult(result, to.getDisplayName());
    }
}
