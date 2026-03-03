package com.automation.core.utils;

import java.util.UUID;

/**
 * Handles RandomWords util.
 */
public final class RandomWords {

    /**
     * Private constructor for {@link RandomWords} utility class.
     */
    private RandomWords() {
    }

    /**
     * Generates word with UUID.
     *
     * @return a words with Uuid format.
     */
    public static String generateWordWithUuid() {
        return UUID.randomUUID().toString();
    }

    /**
     * Generates word with UUID and a prefix.
     *
     * @param prefix the prefix to prepend to the UUID.
     * @param length the maximum length of the resulting string.
     * @return a words with Uuid format.
     */
    public static String generateWordWithUuid(final String prefix, final int length) {
        StringBuilder sb = new StringBuilder(prefix);
        sb.append(UUID.randomUUID().toString().replace("-", ""));
        if (length > 0 && sb.length() > length) {
            return sb.substring(0, length);
        }
        return sb.toString();
    }

    public static String generateWordWithUuidToUpperCase(final String prefix, final int length) {
        return generateWordWithUuid(prefix, length).toUpperCase();
    }
}
