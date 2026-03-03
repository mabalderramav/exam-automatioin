package com.automation.core.ui.utils;

import com.automation.core.ui.webdrivers.WebDriverManager;
import com.automation.core.ui.webdrivers.WebDriverSeleniumManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.logging.LogEntries;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.util.ArrayList;
import java.util.List;

/**
 * Utility class to get the browser console log.
 */
public final class BrowserConsoleLog {

    /**
     * Private constructor to prevent instantiation.
     */
    private BrowserConsoleLog() {
    }

    /**
     * Gets the browser console log  and return it as a list of LogEntry objects.
     *
     * @return List<String> - List of LogEntry objects.
     */
    public static List<String> getBrowserLog() {
        WebDriverManager<WebDriver, WebDriverWait> webDriverManager = WebDriverSeleniumManager.getInstance();
        LogEntries logEntries = webDriverManager.getWebDriver().manage().logs().get(LogType.PERFORMANCE);
        var logList = new ArrayList<String>();
        logEntries.getAll().forEach(logEntry -> logList.add(logEntry.toString()));
        return logList;
    }
}
