package com.automation.core.v2.api.bootstrap.config;

import lombok.Data;
import lombok.experimental.Accessors;
import com.automation.core.utils.PropertiesFileReader;

import java.util.Objects;

import static com.automation.core.v2.api.bootstrap.config.ApiConfigWords.API_AUTHENTICATION_TYPE;
import static com.automation.core.v2.api.bootstrap.config.ApiConfigWords.API_AUTHENTICATION_USER_TYPE;
import static com.automation.core.v2.api.bootstrap.config.ApiConfigWords.API_NAME;
import static com.automation.core.v2.api.bootstrap.config.ApiConfigWords.API_VERSION_NAME;
import static com.automation.core.v2.api.bootstrap.config.ApiConfigWords.ENVIRONMENT_NAME;

@Accessors(fluent = true)
@Data
public final class ApiConfig {
    private static final String API_PROP_FILE = "./gradle.properties";
    private static ApiConfig instance;

    private final   String environment;
    private final String apiName;
    private final String apiVersionName;
    private final String apiAuthenticationType;
    private final String apiAuthenticationUserType;

    /**
     * Initializes an instance of {@link ApiConfig}.
     */
    private ApiConfig() {
        var propertiesFileReader = new PropertiesFileReader(API_PROP_FILE);
        this.environment = propertiesFileReader.getPropertyValue(ENVIRONMENT_NAME.val());
        this.apiName = propertiesFileReader.getPropertyValue(API_NAME.val());
        this.apiVersionName = propertiesFileReader.getPropertyValue(API_VERSION_NAME.val());
        this.apiAuthenticationType = propertiesFileReader.getPropertyValue(API_AUTHENTICATION_TYPE.val());
        this.apiAuthenticationUserType = propertiesFileReader.getPropertyValue(API_AUTHENTICATION_USER_TYPE.val());
    }

    /**
     * Initializes the singleton UI Config instance.
     *
     * @return singleton instance.
     */
    public static synchronized ApiConfig getInstance() {
        if (Objects.isNull(instance)) {
            instance = new ApiConfig();
        }
        return instance;
    }
}
