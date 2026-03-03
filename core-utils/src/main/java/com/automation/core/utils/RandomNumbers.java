package com.automation.core.utils;


import java.util.Random;

/**
 * Handles RandomNumbers util.
 */
public final class RandomNumbers {

    /**
     * Private constructor for {@link RandomNumbers} utility class.
     */
    private RandomNumbers() {
    }

    /**
     * Generates random number.
     *
     * @return a random number.
     */
    public static long generateRandomNumber() {
        return (long) (Math.random() * 10000000000000000L);
    }

    /**
     * Generates random number.
     *
     * @param min minimum value.
     * @param max maximum value.
     * @return a random number.
     */
    public static int generateRandomNumber(final int min, final int max) {
        Random r = new Random();
        return r.nextInt((max - min) + 1) + min;
    }

    /**
     * Generates a random double within the specified range.
     *
     * @param min The minimum value.
     * @param max The maximum value.
     * @return A random double within the specified range.
     */
    public static double generateRandomNumber(final double min, final double max) {
        Random r = new Random();
        return min + (max - min) * r.nextDouble();
    }

    /**
     * Generates a random double within the specified range with two decimal places.
     *
     * @param min The minimum value.
     * @param max The maximum value.
     * @return A random double within the specified range with two decimal places.
     */
    public static double generateRandomNumberWithTwoDecimal(final double min, final double max) {
        Random r = new Random();
        double result = min + (max - min) * r.nextDouble();
        result = Math.round(result * 100.0) / 100.0;
        return result;
    }
}
