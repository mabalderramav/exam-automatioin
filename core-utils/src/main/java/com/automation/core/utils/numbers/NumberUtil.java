package com.automation.core.utils.numbers;

/**
 * Utility class for numbers.
 */
public final class NumberUtil {

    /**
     * Private constructor to prevent instantiation.
     */
    private NumberUtil() {
    }

    /**
     * Check if a string is numeric.
     *
     * @param str the string to check
     * @return true if the string is numeric, false otherwise
     */
    public static boolean isIntegerNumeric(String str) {
        try {
            Integer.parseInt(str);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    /**
     * Check if a string is numeric.
     *
     * @param str the string to check
     * @return true if the string is numeric, false otherwise
     */
    public static boolean isLongNumeric(String str) {
        try {
            Long.parseLong(str);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    /**
     * Check if a string is numeric.
     *
     * @param str the string to check
     * @return true if the string is numeric, false otherwise
     */
    public static boolean isFloatNumeric(String str) {
        try {
            Float.parseFloat(str);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    /**
     * Check if a string is numeric.
     *
     * @param str the string to check
     * @return true if the string is numeric, false otherwise
     */
    public static boolean isDoubleNumeric(String str) {
        try {
            Double.parseDouble(str);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }
}
