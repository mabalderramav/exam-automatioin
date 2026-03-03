package com.automation.core.ui.webdrivers;

import io.github.bonigarcia.wdm.WebDriverManager;
import com.automation.core.ui.browsers.Browser;
import com.automation.core.ui.browsers.ChromeBrowser;
import com.automation.core.ui.browsers.ChromeDockerBrowser;
import com.automation.core.ui.browsers.ChromeRemoteBrowser;

import java.util.EnumMap;

/**
 * Creates the instance of a Web Driver.
 */
public final class WebDriverSeleniumFactory {
    /**
     * Initializes an instance of {@link WebDriverSeleniumFactory} utility class.
     */
    private WebDriverSeleniumFactory() {
    }

    /**
     * Gets a Web Driver instances based in a Driver Type parameter.
     *
     * @param type Driver Type enum value.
     * @return Web Driver instance.
     */
    public static WebDriverManager getWebDriverManager(final WebDriverTypes type) {
        Browser<WebDriverManager> browser = getStrategyBrowser().get(type).performStep();
        return browser.getDriver();
    }

    /**
     * Gets strategy browser map.
     *
     * @return browser map.
     */
    private static EnumMap<WebDriverTypes, StrategyGetter<Browser<WebDriverManager>>> getStrategyBrowser() {
        EnumMap<WebDriverTypes, StrategyGetter<Browser<WebDriverManager>>> driverMap = new EnumMap<>(WebDriverTypes.class);
        driverMap.put(WebDriverTypes.CHROME, ChromeBrowser::new);
        driverMap.put(WebDriverTypes.CHROME_DOCKER, ChromeDockerBrowser::new);
        driverMap.put(WebDriverTypes.CHROME_REMOTE, ChromeRemoteBrowser::new);
        return driverMap;
    }
}
