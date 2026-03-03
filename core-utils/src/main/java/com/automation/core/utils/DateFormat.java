package com.automation.core.utils;

public enum DateFormat {
    DATE_FORMAT_SHORT("M/d/yyyy"),
    DATE_FORMAT_SHORT_YYYYMMDD("yyyy-MM-dd"),
    DATE_FORMAT_FULL("yyyy-MM-dd'T'HH:mm:ss.SSSXXX"),
    DATE_FORMAT_USA("MM/dd/yyyy hh:mm a");


    private final String word;

    /**
     * Initializes Reserved Words enum.
     *
     * @param word original word.
     */
    DateFormat(final String word) {
        this.word = word;
    }

    /**
     * Gets the enum word value.
     *
     * @return original word.
     */
    public String val() {
        return word;
    }
}
