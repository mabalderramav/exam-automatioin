package com.automation.core.ui.browsers;

import io.github.bonigarcia.wdm.WebDriverManager;
import com.automation.core.ui.constants.DockerConstant;

import java.util.Objects;

/**
 * Initializes an instance of a Chrome web driver in Docker.
 */
public class ChromeDockerBrowser extends Chrome implements Browser<WebDriverManager> {

    /**
     * Initializes an instance of {@link ChromeDockerBrowser}.
     */
    public ChromeDockerBrowser() {
        super();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public WebDriverManager getDriver() {
        WebDriverManager webDriverManager;
        if (Objects.nonNull(WEBDRIVER_VERSION) && !WEBDRIVER_VERSION.isEmpty()) {
            webDriverManager = WebDriverManager
                    .chromedriver()
                    .driverVersion(WEBDRIVER_VERSION)
                    .capabilities(options)
                    .browserInDocker();
        } else {
            webDriverManager = WebDriverManager.chromedriver().capabilities(options).browserInDocker();
        }
        webDriverManager.create();
        DockerConstant.containerId = webDriverManager.getDockerBrowserContainerId();
        return webDriverManager;
    }
}
