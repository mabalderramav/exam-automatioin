package com.automation.core.ui.utils;

import com.automation.core.ui.webdrivers.DefaultTimeWait;
import com.automation.core.ui.webdrivers.WebDriverManager;
import com.automation.core.ui.webdrivers.WebDriverSeleniumManager;
import com.automation.core.utils.SleepUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.Keys;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.TimeUnit;

/**
 * Manages and performs actions on Web elements.
 */
public final class CommonActions {
    private static final Logger LOGGER = LogManager.getLogger(CommonActions.class.getSimpleName());
    private static final String COMMA = ",";

    /**
     * Private constructor for {@link CommonActions} utility class.
     */
    private CommonActions() {
    }

    /**
     * Set input field with multiple text and enter key.
     *
     * @param webElement WebElement to wait and fill.
     * @param text       Text to fill.
     */
    public static void setInputFieldWithMultipleTextAndEnterKey(final WebElement webElement, final String text) {
        WebDriverManager<WebDriver, WebDriverWait> webDriverManager = WebDriverSeleniumManager.getInstance();
        webDriverManager.getWebDriverWait().until(ExpectedConditions.visibilityOf(webElement));
        webElement.clear();
        Arrays.stream(text.split(COMMA)).forEach(item -> webElement.sendKeys(item, Keys.ENTER));
    }

    /**
     * Sets an input Field.
     *
     * @param webElement WebElement to wait and fill.
     * @param text       Text to fill.
     */
    public static void setInputField(final WebElement webElement, final String text) {
        WebDriverManager<WebDriver, WebDriverWait> webDriverManager = WebDriverSeleniumManager.getInstance();
        webDriverManager.getWebDriverWait().until(ExpectedConditions.elementToBeClickable(webElement));
        webElement.sendKeys(text);
    }

    public static void clearAndSetInputField(final WebElement webElement, final String text) {
        WebDriverManager<WebDriver, WebDriverWait> webDriverManager = WebDriverSeleniumManager.getInstance();
        webDriverManager.getWebDriverWait().until(ExpectedConditions.elementToBeClickable(webElement));
        webElement.clear();
        webElement.sendKeys(text);
    }

    public static void clearWithCtrlAAndSetInputField(final WebElement webElement, final String text) {
        WebDriverManager<WebDriver, WebDriverWait> webDriverManager = WebDriverSeleniumManager.getInstance();
        webDriverManager.getWebDriverWait().until(ExpectedConditions.elementToBeClickable(webElement));
        webElement.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));
        webElement.sendKeys(text);
    }

    /**
     * Sets an input Field.
     *
     * @param webElement WebElement to wait and fill.
     * @param text       Text to fill.
     */
    public static void setInputFieldWithDaly(final WebElement webElement,
                                             final String text,
                                             final long milliseconds) {
        WebDriverManager<WebDriver, WebDriverWait> webDriverManager = WebDriverSeleniumManager.getInstance();
        webDriverManager.getWebDriverWait().until(ExpectedConditions.elementToBeClickable(webElement));
        webElement.click();
        SleepUtils.waitForMillisecond(milliseconds);
        webElement.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));
        webElement.sendKeys(text);
    }

    /**
     * Sets an input Field.
     *
     * @param webElement WebElement to wait and fill.
     * @param text       Text to fill.
     */
    public static void setInputFile(final WebElement webElement, final String text) {
        webElement.sendKeys(text);
    }

    /**
     * Waits and clicks on a webElement.
     *
     * @param webElement WebElement to wait and click.
     */
    public static void clickElement(final WebElement webElement) {
        WebDriverManager<WebDriver, WebDriverWait> webDriverManager = WebDriverSeleniumManager.getInstance();
        try {
            webDriverManager.getWebDriverWait().until(ExpectedConditions.elementToBeClickable(webElement));
            webElement.click();
        } catch (StaleElementReferenceException e) {
            LOGGER.error("Error clicking on element. StaleElementReferenceException - Retrying to click.");
            webDriverManager.getWebDriver().navigate().refresh();
            webDriverManager.getWebDriverWait().until(ExpectedConditions.elementToBeClickable(webElement));
            webElement.click();
        }
    }

    /**
     * Waits and clicks on a webElement.
     *
     * @param webDriverManager WebDriverManager instance to get WebDriverWait and WebDriver.
     * @param webElement WebElement to wait and click.
     */
    public static void clickElement(final WebDriverManager<WebDriver, WebDriverWait> webDriverManager,
                                    final WebElement webElement) {
        try {
            webDriverManager.getWebDriverWait().until(ExpectedConditions.elementToBeClickable(webElement));
            webElement.click();
        } catch (StaleElementReferenceException e) {
            LOGGER.error("Error clicking on element. StaleElementReferenceException - Retrying to click.");
            webDriverManager.getWebDriver().navigate().refresh();
            webDriverManager.getWebDriverWait().until(ExpectedConditions.elementToBeClickable(webElement));
            webElement.click();
        }
    }

    public static void clickElementWithRetry(final WebElement webElement) {
        var retry = 10;
        var sleepTimeWaitOfMillis = 500;
        clickElementWithRetry(webElement, retry, sleepTimeWaitOfMillis);
    }

    public static void clickElementWithRetry(final WebElement webElement, final int retry, final int sleepTimeWaitOfMillis) {
        WebDriverManager<WebDriver, WebDriverWait> webDriverManager = WebDriverSeleniumManager.getInstance();
        for (int i = 0; i < retry; i++) {
            try {
                webDriverManager.getWebDriverWait().until(ExpectedConditions.elementToBeClickable(webElement));
                SleepUtils.waitForMillisecond(sleepTimeWaitOfMillis);
                webElement.click();
                break;
            } catch (ElementClickInterceptedException e) {
                LOGGER.info("Error clicking on element. Retry: {}", i + 1);
            }
        }
    }

    /**
     * Waits and gets the text of an WebElement.
     *
     * @param webElement WebElement to wait and get the text.
     * @return Text of element.
     */
    public static String getTextElement(final WebElement webElement) {
        WebDriverManager<WebDriver, WebDriverWait> webDriverManager = WebDriverSeleniumManager.getInstance();
        webDriverManager.getWebDriverWait().until(ExpectedConditions.visibilityOf(webElement));
        return webElement.getText();
    }

    public static String getTextElement(final WebElement webElement,
                                        final By byToSearch,
                                        final int explicitTimeWait,
                                        final int sleepTimeWait) {

        // Custom implicit and explicit time wait.
        var webDriver = WebDriverSeleniumManager.getInstance().getWebDriver();
        webDriver.manage().timeouts().implicitlyWait(Duration.ofSeconds(explicitTimeWait));
        var webDriverWait = new WebDriverWait(webDriver,
                Duration.ofSeconds(explicitTimeWait), Duration.ofSeconds(sleepTimeWait));

        try {
            webDriverWait.until(ExpectedConditions.visibilityOf(webElement));
            return webElement.findElement(byToSearch).getText();
        } catch (NoSuchElementException | TimeoutException e) {
            LOGGER.info("Doesn't find the element at Page.");
        } finally {
            // Restore implicit and explicit time wait.
            DefaultTimeWait defaultTimeWait = WebDriverSeleniumManager.getInstance();
            defaultTimeWait.setDefaultTimeWaits();
        }

        return "";
    }

    public static String getTextFromAttributeElement(final WebElement webElement, final String attributeName) {
        WebDriverManager<WebDriver, WebDriverWait> webDriverManager = WebDriverSeleniumManager.getInstance();
        webDriverManager.getWebDriverWait().until(ExpectedConditions.visibilityOf(webElement));
        return webElement.getAttribute(attributeName);
    }

    /**
     * Waits for a certain amount of time.
     *
     * @param seconds as long.
     */
    public static void waitFor(final long seconds) {
        try {
            TimeUnit.SECONDS.sleep(seconds);
        } catch (InterruptedException e) {
            LOGGER.error("Error executing Thread.");
            LOGGER.error(e.getMessage());
            Thread.currentThread().interrupt();
        }
    }

    /**
     * Wait until presence of element located, without generate a TimeoutException.
     *
     * @param locator used to find the element.
     */
    public static void waitUntilPresenceOfElementLocatedWithoutGenerateATimeoutException(final By locator) {
        WebDriverManager<WebDriver, WebDriverWait> webDriverManager = WebDriverSeleniumManager.getInstance();
        WebDriverWait webDriverWait = webDriverManager.getWebDriverWait();
        try {
            webDriverWait.until(ExpectedConditions.presenceOfElementLocated(locator));
        } catch (TimeoutException e) {
            LOGGER.warn("Not found webElement", e);
        }
    }

    public static void waitUntilPresenceOfElementLocatedWithoutGenerateATimeoutException(final By locator,
                                                                                         final long explicitTimeWaitOfMillis,
                                                                                         final long sleepTimeWaitOfMillis) {

        // Custom implicit and explicit time wait.
        var webDriver = WebDriverSeleniumManager.getInstance().getWebDriver();
        webDriver.manage().timeouts().implicitlyWait(Duration.ofMillis(explicitTimeWaitOfMillis));
        var webDriverWait = new WebDriverWait(webDriver,
                Duration.ofMillis(explicitTimeWaitOfMillis), Duration.ofMillis(sleepTimeWaitOfMillis));
        try {
            webDriverWait.until(ExpectedConditions.presenceOfElementLocated(locator));
        } catch (NoSuchElementException | TimeoutException e) {
            LOGGER.info("Doesn't find the element at Page.");
        }

        // Restore implicit and explicit time wait.
        DefaultTimeWait defaultTimeWait = WebDriverSeleniumManager.getInstance();
        defaultTimeWait.setDefaultTimeWaits();
    }

    public static void waitUntilElementToBeClickable(final WebElement webElement) {
        WebDriverManager<WebDriver, WebDriverWait> webDriverManager = WebDriverSeleniumManager.getInstance();
        webDriverManager.getWebDriverWait().until(ExpectedConditions.elementToBeClickable(webElement));
    }

    public static void waitUntilElementToBeClickable(final By webElement) {
        WebDriverManager<WebDriver, WebDriverWait> webDriverManager = WebDriverSeleniumManager.getInstance();
        webDriverManager.getWebDriverWait().until(ExpectedConditions.elementToBeClickable(webElement));
    }

    public static String getWebElementTextByCssSelector(
            final WebElement webElement, final String byCssSelectorStringToSearch) {
        By byToSearch = new By.ByCssSelector(byCssSelectorStringToSearch);
        return getWebElementTextBy(webElement, byToSearch);
    }

    public static String getWebElementTextBy(final WebElement webElement, final By byToSearch) {
        return getWebElementBy(webElement, byToSearch).getText();
    }

    public static WebElement getWebElementByXpath(final String byXpathString) {
        return getWebElementBy(new By.ByXPath(byXpathString));
    }

    public static WebElement getWebElementByCssSelector(final String byCssSelectorString) {
        return getWebElementBy(new By.ByCssSelector(byCssSelectorString));
    }

    public static WebElement getWebElementByCssSelector(final WebElement webElement, final String byCssSelectorString) {
        return getWebElementBy(webElement, new By.ByCssSelector(byCssSelectorString));
    }

    public static WebElement getWebElementBy(final WebElement webElement, final By byToSearch) {
        return webElement.findElement(byToSearch);
    }

    public static WebElement getWebElementBy(final By by) {
        WebDriverManager<WebDriver, WebDriverWait> webDriverManager = WebDriverSeleniumManager.getInstance();
        return webDriverManager.getWebDriver().findElement(by);
    }

    public static List<WebElement> getWebElementCollectionBy(final By by) {
        WebDriverManager<WebDriver, WebDriverWait> webDriverManager = WebDriverSeleniumManager.getInstance();

        return webDriverManager.getWebDriver().findElements(by);
    }

    public static boolean isNotWebElementDisplayed(WebElement webElement) {
        WebDriverManager<WebDriver, WebDriverWait> webDriverManager = WebDriverSeleniumManager.getInstance();
        return webDriverManager.getWebDriverWait().until(ExpectedConditions.invisibilityOf(webElement));
    }

    public static boolean isNotExistWebElementByXpath(final String byXpathString) {
        try {
            getWebElementByXpath(byXpathString);
        } catch (NoSuchElementException ex) {
            return true;
        }
        return false;
    }

    public static boolean isWebElementDisplayed(final WebElement webElement) {
        var webDriverManager = WebDriverSeleniumManager.getInstance();

        try {
            return webDriverManager
                    .getWebDriverWait()
                    .until(ExpectedConditions.elementToBeClickable(webElement)).isDisplayed();
        } catch (NoSuchElementException | TimeoutException e) {
            return false;
        }
    }

    public static boolean isWebElementDisplayed(final WebElement webElement,
                                                final int explicitTimeWait,
                                                final int sleepTimeWait) {

        // Custom implicit and explicit time wait.
        var webDriver = WebDriverSeleniumManager.getInstance().getWebDriver();
        webDriver.manage().timeouts().implicitlyWait(Duration.ofSeconds(explicitTimeWait));
        var webDriverWait = new WebDriverWait(webDriver,
                Duration.ofSeconds(explicitTimeWait), Duration.ofSeconds(sleepTimeWait));

        var isDisplayed = false;

        try {
            isDisplayed = webDriverWait.until(ExpectedConditions.elementToBeClickable(webElement)).isDisplayed();
        } catch (NoSuchElementException | TimeoutException e) {
            LOGGER.info("Doesn't find the element at Page.");
        }

        // Restore implicit and explicit time wait.
        DefaultTimeWait defaultTimeWait = WebDriverSeleniumManager.getInstance();
        defaultTimeWait.setDefaultTimeWaits();

        return isDisplayed;
    }

    public static boolean isWebElementDisplayed(final By webElement,
                                                final int explicitTimeWait,
                                                final int sleepTimeWait) {

        // Custom implicit and explicit time wait.
        var webDriver = WebDriverSeleniumManager.getInstance().getWebDriver();
        webDriver.manage().timeouts().implicitlyWait(Duration.ofSeconds(explicitTimeWait));
        var webDriverWait = new WebDriverWait(webDriver,
                Duration.ofSeconds(explicitTimeWait), Duration.ofSeconds(sleepTimeWait));

        var isDisplayed = false;

        try {
            isDisplayed = webDriverWait.until(ExpectedConditions.elementToBeClickable(webElement)).isDisplayed();
        } catch (NoSuchElementException | TimeoutException e) {
            LOGGER.info("Doesn't find the element at Page.");
        }

        // Restore implicit and explicit time wait.
        DefaultTimeWait defaultTimeWait = WebDriverSeleniumManager.getInstance();
        defaultTimeWait.setDefaultTimeWaits();

        return isDisplayed;
    }

    /**
     * Waits and get color of a webElement.
     *
     * @param webElement WebElement to wait and get color of a WebElement.
     */
    public static String getToggleSwitchBtnTypeCssValue(final WebElement webElement, String cssValue) {
        WebDriverManager<WebDriver, WebDriverWait> webDriverManager = WebDriverSeleniumManager.getInstance();
        webDriverManager.getWebDriverWait().until(ExpectedConditions.visibilityOf(webElement));
        return webElement.getCssValue(cssValue);
    }

    public static void switchToNewTab() {
        WebDriverManager<WebDriver, WebDriverWait> webDriverManager = WebDriverSeleniumManager.getInstance();
        WebDriver webDriver = webDriverManager.getWebDriver();
        String currentWindow = webDriver.getWindowHandle();
        webDriver.getWindowHandles().stream()
                .filter(winHandle -> !currentWindow.contentEquals(winHandle))
                .forEach(winHandle -> webDriver.switchTo().window(winHandle));
    }

    public static void switchToWindow() {
        WebDriverManager<WebDriver, WebDriverWait> webDriverManager = WebDriverSeleniumManager.getInstance();
        WebDriver webDriver = webDriverManager.getWebDriver();
        String currentWindow = webDriver.getWindowHandle();
        webDriver.getWindowHandles().stream().filter(winHandle -> !currentWindow.contentEquals(winHandle))
                .forEach(winHandle -> {
                    webDriver.switchTo().window(winHandle);
                });
    }

    public static void waitUntilCurrentWindowIsClosed() {
        var expectedNumberOfWindows = 1;
        waitUntilCurrentWindowIsClosed(expectedNumberOfWindows);
    }

    public static void waitUntilCurrentWindowIsClosed(int expectedNumberOfWindows) {
        WebDriverManager<WebDriver, WebDriverWait> webDriverManager = WebDriverSeleniumManager.getInstance();
        webDriverManager.getWebDriverWait().until(ExpectedConditions.numberOfWindowsToBe(expectedNumberOfWindows));
    }


    public static void closeOtherTabs() {
        WebDriverManager<WebDriver, WebDriverWait> webDriverManager = WebDriverSeleniumManager.getInstance();
        WebDriver webDriver = webDriverManager.getWebDriver();
        String currentWindow = webDriver.getWindowHandle();
        if (webDriver.getWindowHandles().size() <= 1) {
            LOGGER.info("There is only one tab opened.");
            return;
        }
        webDriver.getWindowHandles().stream().filter(winHandle -> !currentWindow.contentEquals(winHandle))
                .forEach(winHandle -> {
                    webDriver.switchTo().window(winHandle);
                    if (webDriver.getTitle().isEmpty()) {
                        return;
                    }
                    webDriver.close();
                });
        webDriver.switchTo().window(currentWindow);
    }

    public static void waitUntilElementDisappear(final WebElement webElement) {
        WebDriverManager<WebDriver, WebDriverWait> webDriverManager = WebDriverSeleniumManager.getInstance();
        webDriverManager.getWebDriverWait().until(ExpectedConditions.invisibilityOf(webElement));
    }

    public static void selectDropdownOptionAndClose(final WebElement dropdown, final By optionToSelect) {
        WebDriver webDriver = WebDriverSeleniumManager.getInstance().getWebDriver();
        clickElement(dropdown);
        WebElement option = webDriver.findElement(optionToSelect);
        new Actions(webDriver)
                .pause(Duration.ofMillis(200))
                .moveToElement(option)
                .pause(Duration.ofMillis(200))
                .click()
                .perform();
        clickElement(dropdown);
    }
}
