package com.automation.core.utils.crypto;

/**
 * Custom reserved words enum.
 */
public enum ReservedWords {
    AES_SECRET_KEY("AESSecretKey"),
    AES_I_VECTOR("AESIVector"),
    DECRYPT_REQUIRED("DecryptRequired"),
    AES_KEY(CryptoConfig.getInstance().getAesSecretKey()),
    INITIALIZATION_VECTOR(CryptoConfig.getInstance().getAesIVector());

    private final String word;

    /**
     * Initializes Reserved Words enum.
     *
     * @param word original word.
     */
    ReservedWords(final String word) {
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
