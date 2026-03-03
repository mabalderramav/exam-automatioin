package com.automation.core.ui.webdrivers;

import java.io.File;

public interface WebDriverManager<WD,WDW> {

    /**
     * Quits the Web Driver instance.
     */
    void quitWebDriver();

    /**
     * Gets the Web Driver instance.
     *
     * @return Web Driver instance.
     */
    WD getWebDriver();

    /**
     * Gets the Web Driver Wait instance.
     *
     * @return Web Driver Wait instance.
     */
    WDW getWebDriverWait();

    /**
     * Gets the current web page title.
     *
     * @return current web page title string.
     */
    public String getCurrentPageTitle();

    /**
     * Gets screenshot of current web page.
     *
     * @return screenshot file.
     */
    File getScreenshot();
}
