package com.automation.core.ui.webdrivers;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;
import org.openqa.selenium.WebDriver;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.params.provider.EnumSource.Mode.EXCLUDE;


@DisplayName("WebDriver Selenium Factory Test")
class WebDriverSeleniumFactoryTest {
    private static final String CHROME = "CHROME";

    private WebDriverSeleniumFactory driverFactory;
    private WebDriver webDriver;


    @AfterEach
    void teardown() {
        webDriver.quit();
    }

    @ParameterizedTest
    @EnumSource
    @DisplayName("Verifies if getDriver call is not null")
    void verifiesIfGetDriverCallIsNotNull(final WebDriverTypes webDriverTypes) {
        webDriver = WebDriverSeleniumFactory.getWebDriverManager(webDriverTypes).getWebDriver();
        assertNotNull(webDriver);
    }

    @ParameterizedTest
    @EnumSource(mode = EXCLUDE, names = {CHROME})
    @DisplayName("Verifies if getDriver call is not null in docker")
    @Tag("unittest")
    void verifiesIfGetDriverCallIsNotNullInDocker(final WebDriverTypes webDriverTypes) {
        webDriver = WebDriverSeleniumFactory.getWebDriverManager(webDriverTypes).getWebDriver();
        assertNotNull(webDriver);
    }
}
