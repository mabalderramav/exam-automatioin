package com.automation.core.utils.json;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

public final class JsonFormatter {

    private JsonFormatter() {
        // Prevent instantiation
    }

    /**
     * Formats a JSON string to be more readable.
     *
     * @param json the JSON string to format.
     * @return the formatted JSON string.
     */
    public static String formatJson(String json) {
        try {
            ObjectMapper objectMapper = new ObjectMapper();
            JsonNode jsonNode = objectMapper.readTree(json);
            return objectMapper.writerWithDefaultPrettyPrinter().writeValueAsString(jsonNode);
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Failed to format JSON", e);
        }
    }
}
