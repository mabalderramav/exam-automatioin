package com.automation.core.ui.browsers;

import io.github.bonigarcia.wdm.WebDriverManager;
import com.automation.core.ui.config.UiConfig;

import java.util.Objects;

/**
 * Initializes an instance of a Chrome web driver in remote selenium grid.
 */
public class ChromeRemoteBrowser extends Chrome implements Browser<WebDriverManager> {

    private static final String SELENIUM_HUB_URL = UiConfig.getInstance().getSeleniumHubUrl();
    private static final String SELENIUM_HUB_PORT = UiConfig.getInstance().getSeleniumHubPort();

    /**
     * Initializes an instance of {@link ChromeRemoteBrowser}.
     */
    public ChromeRemoteBrowser() {
        super();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public WebDriverManager getDriver() {
        WebDriverManager webDriverManager;
        var uri = String.format("%s:%s/wd/hub", SELENIUM_HUB_URL, SELENIUM_HUB_PORT);
        if (Objects.nonNull(WEBDRIVER_VERSION) && !WEBDRIVER_VERSION.isEmpty()) {
            webDriverManager = WebDriverManager
                    .chromedriver()
                    .remoteAddress(uri)
                    .driverVersion(WEBDRIVER_VERSION)
                    .capabilities(options);
        } else {
            webDriverManager = WebDriverManager.chromedriver().remoteAddress(uri).capabilities(options);
        }

        webDriverManager.create();
        return webDriverManager;
    }
}
