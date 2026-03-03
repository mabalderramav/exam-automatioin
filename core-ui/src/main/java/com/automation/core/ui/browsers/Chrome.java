package com.automation.core.ui.browsers;

import com.automation.core.ui.config.UiConfig;
import com.automation.core.ui.webdrivers.WebDriverTypes;
import com.automation.core.utils.file.PathUtils;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.openqa.selenium.remote.CapabilityType;

import java.io.File;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.logging.Level;

public abstract class Chrome {
    private static final String DOWNLOAD_DEFAULT_DIRECTORY = "download.default_directory";
    private static final String BROWSER_ARGS_SIDE_NAVIGATION = "--disable-browser-side-navigation";
    private static final String PROFILE_DEFAULT_CONTENT_SETTINGS_POPUPS = "profile.default_content_settings.popups";
    private static final int PROFILE_CDE = 0;
    private static final String PREFS = "prefs";
    private static final boolean TRUE = true;
    protected static final String WEBDRIVER_VERSION = UiConfig.getInstance().getChromeDriverVersion();
    private static final String DISABLE_BLINK_FEATURES_AUTOMATION_CONTROLLED = "--disable-blink-features=AutomationControlled";
    private static final String DISABLE_WEB_SECURITY = "--disable-web-security";
    private static final String EXCLUDE_SWITCHES = "excludeSwitches";
    private static final String USE_AUTOMATION_EXTENSION = "useAutomationExtension";
    private static final String ENABLE_AUTOMATION = "enable-automation";
    private static final String LOGGING_PREFS = "goog:loggingPrefs";
    public static final String REMOTE_ALLOW_ORIGINS = "--remote-allow-origins=*";
    public static final String DOWNLOADS_PATH_LINUX = "/home/seluser/dowload/";
    public static final String INCOGNITO_MODE = "--incognito";
    public static final String USER_DATA_DIR = "user-data-dir=%s";
    public static final String CHROME_PROFILE_PATH = "src/test/resources/config/chrome-profile";

    protected final ChromeOptions options;

    /**
     * Initializes an instance of {@link ChromeBrowser}.
     */
    public Chrome() {
        options = buildChromeOptions();
    }

    private String getDownloadPath(WebDriverTypes type) {
        var downloadPathMap = new HashMap<WebDriverTypes, String>();
        downloadPathMap.put(WebDriverTypes.CHROME, PathUtils.getAbsolutePath(UiConfig.getInstance().getDownloadsFolder()));
        downloadPathMap.put(WebDriverTypes.CHROME_DOCKER, DOWNLOADS_PATH_LINUX);
        downloadPathMap.put(WebDriverTypes.CHROME_REMOTE, DOWNLOADS_PATH_LINUX);
        return downloadPathMap.get(type);
    }

    /**
     * Builds Chrome driver preferences map.
     *
     * @return Chrome driver preferences map.
     */
    private Map<String, Object> getPrefsMap() {
        HashMap<String, Object> chromePrefs = new HashMap<>();
        chromePrefs.put(PROFILE_DEFAULT_CONTENT_SETTINGS_POPUPS, PROFILE_CDE);
        chromePrefs.put(DOWNLOAD_DEFAULT_DIRECTORY, getDownloadPath(WebDriverTypes.valueOf(UiConfig.getInstance().getBrowser())));
        return chromePrefs;
    }

    /**
     * Builds the Chrome options object.
     *
     * @return Chrome options object.
     */
    private ChromeOptions buildChromeOptions() {
        ChromeOptions options = new ChromeOptions();
        options.setExperimentalOption(PREFS, getPrefsMap());
        options.setCapability(CapabilityType.ACCEPT_INSECURE_CERTS, TRUE);
        options.setCapability(ChromeOptions.CAPABILITY, options);
        if (UiConfig.getInstance().isBrowserLogEnable()) {
            options.setCapability(LOGGING_PREFS, getLoggingPreferences());
        }
        options.addArguments(BROWSER_ARGS_SIDE_NAVIGATION);
        options.addArguments(DISABLE_BLINK_FEATURES_AUTOMATION_CONTROLLED);
        options.addArguments(REMOTE_ALLOW_ORIGINS);
        options.addArguments(DISABLE_WEB_SECURITY);
        if (UiConfig.getInstance().isIncognitoMode()) {
            options.addArguments(INCOGNITO_MODE);
        } else {
            // Use a temporary profile
            String absolutePath = new File(".").getAbsolutePath();
            absolutePath = absolutePath.substring(0, absolutePath.length() - 1).concat(CHROME_PROFILE_PATH);
            options.addArguments(USER_DATA_DIR.formatted(absolutePath));
        }
        options.setExperimentalOption(EXCLUDE_SWITCHES, Collections.singletonList(ENABLE_AUTOMATION));
        options.setExperimentalOption(USE_AUTOMATION_EXTENSION, false);
        return options;
    }

    /**
     * Gets the logging preferences.
     *
     * @return LoggingPreferences object.
     */
    private LoggingPreferences getLoggingPreferences() {
        LoggingPreferences loggingPreferences = new LoggingPreferences();
        loggingPreferences.enable(LogType.PERFORMANCE, Level.ALL);
        return loggingPreferences;
    }
}
