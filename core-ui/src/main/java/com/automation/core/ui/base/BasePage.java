package com.automation.core.ui.base;

import com.automation.core.ui.environment.EnvironmentManager;
import com.automation.core.ui.webdrivers.WebDriverManager;
import com.automation.core.ui.webdrivers.WebDriverSeleniumManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

public abstract class BasePage {
    protected final WebDriver webDriver;
    protected final WebDriverWait webDriverWait;
    protected final EnvironmentManager environmentManager;

    public BasePage() {
        environmentManager = EnvironmentManager.getInstance();
        WebDriverManager<WebDriver, WebDriverWait> webDriverManager = WebDriverSeleniumManager.getInstance();
        webDriver = webDriverManager.getWebDriver();
        webDriverWait = webDriverManager.getWebDriverWait();
        PageFactory.initElements(webDriver, this);
    }
}
