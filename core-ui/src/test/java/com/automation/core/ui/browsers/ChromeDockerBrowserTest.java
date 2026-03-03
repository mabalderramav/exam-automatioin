package com.automation.core.ui.browsers;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DisplayName("Chrome Docker Browser Test")
class ChromeDockerBrowserTest {
    public static final String GOOGLE_URL = "https://www.google.com/";
    public static final String GOOGLE = "Google";
    private ChromeDockerBrowser chromeDockerBrowser;
    private WebDriverManager webDriver;

    @BeforeEach
    void setup(){
        chromeDockerBrowser = new ChromeDockerBrowser();
    }

    @AfterEach
    void teardown(){
        webDriver.quit();
    }

    @Test
    @DisplayName("Verifies if getDriver call is not null in Docker")
    @Tag("unittest")
    void verifiesIfGetDriverCallIsNotNullInDocker() {
        webDriver = chromeDockerBrowser.getDriver();
        assertNotNull(webDriver);
    }

    @Test
    @DisplayName("Verifies if browser is opening in Docker")
    @Tag("unittest")
    void verifiesIfBrowserIsOpeningInDocker() {
        webDriver = chromeDockerBrowser.getDriver();
        webDriver.getWebDriver().navigate().to(GOOGLE_URL);
        assertTrue(webDriver.getWebDriver().getTitle().contains(GOOGLE));
    }
}