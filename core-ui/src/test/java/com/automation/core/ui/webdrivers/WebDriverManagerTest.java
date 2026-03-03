package com.automation.core.ui.webdrivers;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;


@DisplayName("Web Driver Manager Test")
class WebDriverManagerTest {
    public static final String GOOGLE_URL = "https://www.google.com/";
    public static final String GOOGLE = "Google";

    private WebDriverManager<WebDriver, WebDriverWait> webDriverManager;

    @BeforeEach
    void setup() {
        webDriverManager = WebDriverSeleniumManager.getInstance();
    }

    @AfterEach
    void teardown() {
        if (webDriverManager.getWebDriver() != null) {
            webDriverManager.quitWebDriver();
        }
    }

    @Test
    @DisplayName("Verifies if WebDriver quit")
    @Tag("unittest")
    void quitWebDriver() {
        webDriverManager.quitWebDriver();

        assertNull(webDriverManager.getWebDriver());
    }

    @Test
    @DisplayName("Verifies if WebDriver is not null")
    @Tag("unittest")
    void getWebDriver() {
        assertNotNull(webDriverManager.getWebDriver());
    }

    @Test
    @DisplayName("Verifies if WebDriverWait is not null")
    @Tag("unittest")
    void getWebDriverWait() {
        assertNotNull(webDriverManager.getWebDriverWait());
    }

    @Test
    void getCurrentPageTitle() {
        webDriverManager.getWebDriver().navigate().to(GOOGLE_URL);
        assertEquals(webDriverManager.getCurrentPageTitle(), GOOGLE);
    }

    @Test
    void getScreenshot() {
        webDriverManager.getWebDriver().navigate().to(GOOGLE_URL);
        assertNotNull(webDriverManager.getScreenshot());
    }
}