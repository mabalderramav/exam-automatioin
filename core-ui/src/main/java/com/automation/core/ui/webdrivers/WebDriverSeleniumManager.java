package com.automation.core.ui.webdrivers;

import com.automation.core.ui.config.UiConfig;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.NoSuchSessionException;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.time.Duration;
import java.util.Objects;

public final class WebDriverSeleniumManager implements WebDriverManager<WebDriver, WebDriverWait>, DefaultTimeWait, WebDriverBrowser {
    private static final Logger LOGGER = LogManager.getLogger(WebDriverSeleniumManager.class);
    private static WebDriverSeleniumManager instance;

    private WebDriver webDriver;
    private WebDriverWait webDriverWait;
    private io.github.bonigarcia.wdm.WebDriverManager webDriverManager;

    /**
     * Initializes an instance of {@link WebDriverSeleniumManager}.
     */
    private WebDriverSeleniumManager() {
        initializeDriver();
    }

    /**
     * Initializes the Singleton Driver Manager instance.
     *
     * @return singleton instance.
     */
    public static WebDriverSeleniumManager getInstance() {
        if (Objects.isNull(instance)) {
            instance = new WebDriverSeleniumManager();
        }
        return instance;
    }

    /**
     * Initializes the Web Driver instance.
     */
    private void initializeDriver() {
        var uiConfig = UiConfig.getInstance();
        WebDriverTypes webDriverType = WebDriverTypes.valueOf(uiConfig.getBrowser());
        webDriverManager = WebDriverSeleniumFactory.getWebDriverManager(webDriverType);
        webDriver = webDriverManager.getWebDriver();
        webDriver.manage().window().setSize(new Dimension(uiConfig.getWidthOfBrowser(), uiConfig.getHeightOfBrowser()));
        setDefaultTimeWaits();

        LOGGER.info("Web Driver instance has been initialized.");
    }

    /**
     * {@inheritDoc}
     */
    public void setDefaultTimeWaits() {
        UiConfig uiConfig = UiConfig.getInstance();
        setImplicitTimeWait(uiConfig.getImplicitTime());
        setExplicitTimeWait(uiConfig.getExplicitTime(), uiConfig.getSleepTime());
        setPageLoadTimeWait(uiConfig.getPageLoadTime());
    }

    /**
     * Sets implicit time wait.
     *
     * @param implicitTimeWait implicit time wait in seconds.
     */
    private void setImplicitTimeWait(final int implicitTimeWait) {
        webDriver.manage().timeouts().implicitlyWait(Duration.ofSeconds(implicitTimeWait));
    }

    /**
     * Sets explicit time wait.
     *
     * @param explicitTimeWait explicit time wait in seconds.
     * @param sleepTimeWait    sleep time wait in seconds.
     */
    private void setExplicitTimeWait(final int explicitTimeWait, final int sleepTimeWait) {

        webDriverWait = new WebDriverWait(
                webDriver, Duration.ofSeconds(explicitTimeWait), Duration.ofSeconds(sleepTimeWait));
    }

    /**
     * Sets page load time wait.
     *
     * @param pageLoadTimeWait page load time wait in seconds.
     */
    private void setPageLoadTimeWait(final long pageLoadTimeWait) {
        webDriver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(pageLoadTimeWait));
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void quitWebDriver() {
        webDriver.quit();
        webDriverManager.quit();
        webDriver = null;
        webDriverManager = null;
        webDriverWait = null;
        instance = null;

        LOGGER.info("Web Driver instance has been quit.");
    }

    /**
     * Attempts to perform a simple operation to check if the session is not active.
     */
    private boolean isSessionNotActive() {
        try {
            webDriver.getCurrentUrl();
            // If the above line does not throw an exception, then the session is active.
            return false;
        } catch (NoSuchSessionException e) {
            // If the above line throws an exception, then the session is not active.
            return true;
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public WebDriver getWebDriver() {
        if (isSessionNotActive()) {
            LOGGER.info("getWebDriver: Session is not active. Re-initializing the driver.");
            initializeDriver();
        }

        return this.webDriver;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public WebDriverWait getWebDriverWait() {
        if (isSessionNotActive()) {
            LOGGER.info("getWebDriverWait: Session is not active. Re-initializing the driver.");
            initializeDriver();
        }

        return this.webDriverWait;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String getCurrentPageTitle() {
        if (isSessionNotActive()) {
            LOGGER.info("getCurrentPageTitle: Session is not active. Re-initializing the driver.");
            initializeDriver();
        }

        return webDriver.getTitle();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public File getScreenshot() {
        if (isSessionNotActive()) {
            LOGGER.info("getScreenshot: Session is not active. Re-initializing the driver.");
            initializeDriver();
        }

        return ((TakesScreenshot) webDriver).getScreenshotAs(OutputType.FILE);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String getCurrentUrl() {
        if (isSessionNotActive()) {
            LOGGER.info("getCurrentUrl: Session is not active. Re-initializing the driver.");
            initializeDriver();
        }

        return webDriver.getCurrentUrl();
    }
}
