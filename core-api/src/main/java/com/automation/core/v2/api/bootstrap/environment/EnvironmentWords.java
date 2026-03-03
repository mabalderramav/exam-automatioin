package com.automation.core.v2.api.bootstrap.environment;

import com.automation.core.v2.api.bootstrap.config.ApiConfig;

/**
 * Custom reserved words enum.
 */
public enum EnvironmentWords {
    ENVIRONMENT_PATH("src/test/resources/Environment.json"),
    ENVIRONMENT_NAME(ApiConfig.getInstance().environment()),
    API_NAME(ApiConfig.getInstance().apiName()),
    API_VERSION_NAME(ApiConfig.getInstance().apiVersionName()),
    API_AUTHENTICATION_TYPE(ApiConfig.getInstance().apiAuthenticationType()),
    API_AUTHENTICATION_USER_TYPE(ApiConfig.getInstance().apiAuthenticationUserType());

    private final String word;

    /**
     * Initializes Reserved Words enum.
     *
     * @param word original word.
     */
    EnvironmentWords(final String word) {
        this.word = word;
    }

    /**
     * Gets the enum word value.
     *
     * @return original word.
     */
    public String val() {
        return word;
    }
}
