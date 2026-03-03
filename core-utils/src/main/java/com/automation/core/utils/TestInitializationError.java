package com.automation.core.utils;

/**
 * Custom error to handle initialization error in environment config.
 */
public class TestInitializationError extends ExceptionInInitializerError {

    private static final String DEFAULT_ERROR_MESSAGE = "Error when initializing automated tests execution.";
    private static final int UNSUCCESSFUL_EXIT_STATUS_CODE = -1;

    /**
     * Throws InitializationError.
     */
    public TestInitializationError() {
        super(DEFAULT_ERROR_MESSAGE);
        System.exit(UNSUCCESSFUL_EXIT_STATUS_CODE);
    }

    /**
     * Throws InitializationError with custom message.
     *
     * @param message custom error message
     */
    public TestInitializationError(final String message) {
        super(message);
        System.exit(UNSUCCESSFUL_EXIT_STATUS_CODE);
    }
}
