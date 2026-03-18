package com.example.travelcompanion.converters;

import com.example.travelcompanion.model.ConversionResult;
import com.example.travelcompanion.model.UnitType;

public class CurrencyConverter {

    public static ConversionResult convert(UnitType from, UnitType to, double amount) {

        double usdAmount = 0;

        switch (from) {
            case USD: usdAmount = amount; break;
            case AUD: usdAmount = amount / 1.55; break;
            case EUR: usdAmount = amount / 0.92; break;
            case JPY: usdAmount = amount / 148.50; break;
            case GBP: usdAmount = amount / 0.78; break;
        }

        double result = 0.0;

        switch (to) {
            case USD: result = usdAmount; break;
            case AUD: result = usdAmount * 1.55; break;
            case EUR: result = usdAmount * 0.92; break;
            case JPY: result = usdAmount * 148.50; break;
            case GBP: result = usdAmount * 0.78; break;
        }

        return new ConversionResult(result, to.getDisplayName());
    }
}
