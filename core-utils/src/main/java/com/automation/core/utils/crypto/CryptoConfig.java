package com.automation.core.utils.crypto;

import com.automation.core.utils.PropertiesFileReader;

import java.util.Objects;

import static com.automation.core.utils.crypto.ReservedWords.AES_I_VECTOR;
import static com.automation.core.utils.crypto.ReservedWords.AES_SECRET_KEY;
import static com.automation.core.utils.crypto.ReservedWords.DECRYPT_REQUIRED;

public final class CryptoConfig {
    private static final String UI_PROP_FILE = "./gradle.properties";
    private static CryptoConfig instance;

    private final PropertiesFileReader propertiesFileReader;

    /**
     * Initializes an instance of {@link CryptoConfig}.
     */
    private CryptoConfig() {
        propertiesFileReader = new PropertiesFileReader(UI_PROP_FILE);
    }

    /**
     * Initializes the singleton Crypto Config instance.
     *
     * @return singleton instance.
     */
    public static synchronized CryptoConfig getInstance() {
        if (Objects.isNull(instance)) {
            instance = new CryptoConfig();
        }
        return instance;
    }

    /**
     * Gets AES-256 encryption key from environment variable or configuration file.
     *
     * @return AES-256 encryption key.
     */
    public String getAesSecretKey() {
        return propertiesFileReader.getPropertyValue(AES_SECRET_KEY.val());
    }

    /**
     * Gets AES-256 initialization vector from environment variable or configuration file.
     *
     * @return AES-256 initialization vector.
     */
    public String getAesIVector() {
        return propertiesFileReader.getPropertyValue(AES_I_VECTOR.val());
    }

    /**
     * Gets IsDecryptRequired from environment variable or configuration file.
     *
     * @return IsDecryptRequired value.
     */
    public boolean isDecryptRequired() {
        return Boolean.parseBoolean(propertiesFileReader.getPropertyValue(DECRYPT_REQUIRED.val()));
    }
}
