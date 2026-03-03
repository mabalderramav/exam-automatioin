package com.automation.core.ui.utils;

import com.automation.core.ui.webdrivers.WebDriverManager;
import com.automation.core.ui.webdrivers.WebDriverSeleniumManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Class to navigate to specific pages.
 */
public class PageTransporter {
    /**
     * Private constructor for {@link PageTransporter}.
     */
    private PageTransporter() {
        // Default constructor.
    }

    /**
     * Navigates to specific Url.
     *
     * @param url valid Url string.
     */
    public static void navigateToUrl(String url) {
        WebDriverManager<WebDriver, WebDriverWait> webDriverManager = WebDriverSeleniumManager.getInstance();
        webDriverManager.getWebDriver().navigate().to(url);
    }

    /**
     * Refresh the page.
     */
    public static void refreshPage() {
        WebDriverManager<WebDriver, WebDriverWait> webDriverManager = WebDriverSeleniumManager.getInstance();
        webDriverManager.getWebDriver().navigate().refresh();
    }
}
