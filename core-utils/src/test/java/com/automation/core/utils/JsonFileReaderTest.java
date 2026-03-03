package com.automation.core.utils;

import com.automation.core.utils.json.JsonFileReader;
import com.automation.core.utils.json.JsonPath;
import org.json.simple.JSONObject;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.io.File;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class JsonFileReaderTest {

    private JSONObject jsonObject;

    @BeforeEach
    void setup() {
        String nameFile = "Environment.json";
        String jsonPath = new File(String.format("src/test/resources/%s", nameFile)).getAbsolutePath();
        jsonObject = JsonFileReader.loadJsonObjectFromFile(jsonPath);
    }

    @Test
    @DisplayName("Verifies if Json Object is not null")
    void loadJsonObjectFromFile() {
        assertNotNull(jsonObject);
    }

    @Test
    @DisplayName("Verifies if filter is working")
    void getResults() {
        String environmentName = "MASTER";
        String portalName = "CATALOG-CONSOLE";
        String userType = "K2-AUTO";
        String jsonPathFilter =
                String.format(
                        "$.Environments[?(@.Name == '%s')].Portals[?(@.Name == '%s')].Users[?(@.Type == '%s')].Username",
                        environmentName, portalName, userType);
        String usernameActual = JsonPath.getResults(jsonObject, jsonPathFilter).get(0);
        String usernameExpected = "k2-auto@idt.net";
        assertEquals(usernameExpected, usernameActual);
    }
}
