package com.automation.core.utils.string;

import java.util.List;

public final class StringUtils {

    public static final String DELIMITER_BY_DEFAULT = ",";

    /**
     * Private constructor for {@link StringUtils} utility class.
     */
    private StringUtils() {
    }

    public static String convertListToString(final List<String> list) {
        return convertListToString(list, DELIMITER_BY_DEFAULT);
    }

    public static String convertListToString(final List<String> list, final String delimiter) {
        return String.join(delimiter, list);
    }
}
