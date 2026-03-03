package com.automation.core.utils.json;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public final class JsonFileWrite {
    private JsonFileWrite() {
        // Default constructor.
    }

    public static void writeStringToJsonFile(String jsonString, String filePath) throws IOException {

        // Write the JSON content to the specified file
        Files.write(Paths.get(filePath), jsonString.getBytes());
    }
}
