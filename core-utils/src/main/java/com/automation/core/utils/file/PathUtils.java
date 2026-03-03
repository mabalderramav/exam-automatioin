package com.automation.core.utils.file;

import lombok.extern.log4j.Log4j2;

import java.io.File;
import java.util.regex.Matcher;

/**
 * It is in charged to perform operations to config data.
 */
@Log4j2
public final class PathUtils {

    private static final String CURRENT_DIRECTORY = ".";
    private static final String PATH_REGEX = ".+[/\\\\]svp-[\\w]{1,7}[/\\\\]\\.$";
    private static final String REPLACE_REGEX = "svp-[\\w]{1,7}[/\\\\]\\.$";
    private static final String PATH_WINDOWS_REGEX = "^[A-Z]:\\\\.*";
    private static final String FILENAME_FROM_PATH_REGEX = "(.*[/\\\\])([\\w.\\-#]+)";
    private static final String FILENAME_FROM_PATH_GROUP = "$2";
    private static final String FILENAME_REGEX = "^[^<>:;,?\"*|\\\\/]+$";
    private static final String EMPTY_STRING = "";
    private static final String SLASH = "/";
    private static final String BACK_SLASH = "\\";
    private static final String REPLACE_DOT_REGEX = "\\.$";

    /**
     * Private constructor for {@link PathUtils} utility class.
     */
    private PathUtils() {
        //Default constructor.
    }

    /**
     * Gets the current absolute path of the working directory.
     *
     * @param path base directory path.
     * @return current absolute path.
     */
    public static String getAbsolutePath(final String path) {
        String currentPath = new File(CURRENT_DIRECTORY).getAbsolutePath();
        String relativePath = currentPath.matches(PATH_REGEX)
                ? currentPath.replaceAll(REPLACE_REGEX, EMPTY_STRING).concat(path)
                : currentPath.replaceAll(REPLACE_DOT_REGEX, EMPTY_STRING).concat(path);
        return relativePath.matches(PATH_WINDOWS_REGEX)
                ? relativePath.replaceAll(SLASH, Matcher.quoteReplacement(BACK_SLASH)) : relativePath;
    }

    /**
     * Extracts the filename if exists from an absolute path.
     *
     * @param path absolute path value.
     * @return filename with extension.
     */
    public static String getFilenameFromPath(final String path) {
        if (path.matches(FILENAME_FROM_PATH_REGEX)) {
            return path.replaceAll(FILENAME_FROM_PATH_REGEX, FILENAME_FROM_PATH_GROUP);
        }
        return path.matches(FILENAME_REGEX) ? path : EMPTY_STRING;
    }
}
