package com.automation.core.utils.rounding;

public class RoundingNumbersUtil {

    public static float roundDecimalPart(float number, float roundValue) {
        if (roundValue == 0) {
            return number;
        }

        // Step 1: Isolate the integer and decimal parts
        float integerPart = (float) Math.floor(number);
        float decimalPart = number - integerPart;

        // Step 2: Round the decimal part up
        float roundedDecimal = (float) (Math.ceil(decimalPart / roundValue) * roundValue);

        // Step 3: Handle carry-over and combine
        if (roundedDecimal >= 1.0) {
            integerPart += 1;
            roundedDecimal -= 1.0;
        }

        // Round to 2 decimal places to fix floating-point inaccuracies
        return (float) (Math.round((integerPart + roundedDecimal) * 100.0) / 100.0);
    }

    public static int roundToNext25(int value) {
        return (value + 24) / 25 * 25;
    }
}
