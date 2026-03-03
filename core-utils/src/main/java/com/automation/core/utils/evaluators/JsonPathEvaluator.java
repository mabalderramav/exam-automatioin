package com.automation.core.utils.evaluators;

import io.restassured.path.json.JsonPath;
import io.restassured.path.json.exception.JsonPathException;
import lombok.extern.log4j.Log4j2;

import java.util.ArrayList;
import java.util.List;

/**
 * Defines utility methods to evaluate JsonPathExpressions.
 */
@Log4j2
public final class JsonPathEvaluator {

    /**
     * Private constructor for utility class.
     */
    private JsonPathEvaluator() {
        // Default constructor.
    }

    /**
     * Gets value from JSON string according to xpath.
     *
     * @param inputJson input JSON string.
     * @param path      JSON path expression.
     * @return value from JSON.
     */
    public static String getValue(final String inputJson, final String path) {
        try {
            JsonPath jsonPath = new JsonPath(inputJson);
            return jsonPath.getString(path);
        } catch (JsonPathException | IllegalArgumentException e) {
            log.error("Cannot evaluate JSON path: '${path}'. Returning null value.");
            log.error(e.getMessage());
        }
        return null;
    }

    /**
     * Gets value from JSON string according to xpath.
     *
     * @param inputJson input JSON string.
     * @param path      JSON path expression.
     * @return value from JSON.
     */
    public static List<Object> getValues(final String inputJson, final String path) {
        try {
            JsonPath jsonPath = new JsonPath(inputJson);
            return jsonPath.getList(path);
        } catch (JsonPathException | IllegalArgumentException e) {
            log.error("Cannot evaluate JSON path: '${path}'. Returning empty list.");
            log.error(e.getMessage());
        }
        return new ArrayList<>();
    }
}
