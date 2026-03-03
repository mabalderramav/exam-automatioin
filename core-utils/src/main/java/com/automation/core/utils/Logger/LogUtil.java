package com.automation.core.utils.Logger;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public final class LogUtil {

    private static final Logger LOGGER = LogManager.getLogger(LogUtil.class.getSimpleName());

    /**
     * Private constructor for {@link LogUtil} utility class.
     */
    private LogUtil() {
        throw new IllegalStateException("Utility class");
    }

    /**
     * Log endpoint.
     *
     * @param endpoint the endpoint
     */
    public static void logEndpoint(String endpoint) {
        LOGGER.info("Endpoint: {}", endpoint);
    }
}
