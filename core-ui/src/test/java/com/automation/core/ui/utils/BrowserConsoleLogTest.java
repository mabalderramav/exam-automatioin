package com.automation.core.ui.utils;

import com.automation.core.ui.config.UiConfig;
import com.automation.core.ui.webdrivers.WebDriverManager;
import com.automation.core.ui.webdrivers.WebDriverSeleniumManager;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

@DisplayName("Browser Console Log Test")
public class BrowserConsoleLogTest {

    @Test
    @DisplayName("Verifies if getBrowserConsoleLog call is not null")
    @Tag("unittest")
    void getBrowserConsoleLog() {
        UiConfig.getInstance().setBrowserLogsEnabled(true);
        WebDriverManager<WebDriver, WebDriverWait> webDriverManager = WebDriverSeleniumManager.getInstance();
        webDriverManager.getWebDriver().get("https://www.google.com/");
        var logList = BrowserConsoleLog.getBrowserLog();
        logList.forEach(System.out::println);
        Assertions.assertNotNull(logList);
    }
}
