package com.automation.core.utils.crypto;

import com.automation.core.utils.TestInitializationError;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.security.Security;
import java.util.Objects;

/**
 * Defines the singleton class to initialize the cipher object according to environment parameters.
 */
public final class AESCipher {

    private static final Logger LOGGER = LogManager.getLogger(AESCipher.class);
    private static final String KEY_TYPE = "AES";
    private static final String CIPHER_ALGORITHM = "AES/CBC/PKCS5Padding";
    private static final String CRYPTO_POLICY = "crypto.policy";
    private static final String POLICY_SCOPE = "unlimited";
    private static AESCipher instance;

    private Cipher cipher;
    private Key keySpec;
    private IvParameterSpec initialVector;
    private String aesKey;
    private String initializationVector;

    /**
     * Initializes an instance of {@link AESCipher} class.
     *
     * @param aesKey               key.
     * @param initializationVector vector.
     */
    private AESCipher(final String aesKey, final String initializationVector) {
        Security.setProperty(CRYPTO_POLICY, POLICY_SCOPE);
        try {
            keySpec = generateKeySpec(aesKey);
            initialVector = generateInitialVector(initializationVector);
            cipher = Cipher.getInstance(CIPHER_ALGORITHM);
        } catch (NoSuchAlgorithmException | NoSuchPaddingException e) {
            LOGGER.error("Error when trying to initialize Cipher.");
            LOGGER.error(e.getMessage());
        }
    }

    /**
     * Gets singleton instance of {@link AESCipher} class.
     *
     * @return singleton instance.
     */
    public static AESCipher getInstance(final String aesKey, final String initializationVector) {
        if (Objects.isNull(instance)) {
            instance = new AESCipher(aesKey, initializationVector);
        }
        return instance;
    }

    /**
     * Gets the cipher in decryption mode.
     *
     * @return cipher in decryption mode.
     */
    public Cipher getDecryptorCipher() {
        try {
            cipher.init(Cipher.DECRYPT_MODE, keySpec, initialVector);
        } catch (InvalidKeyException | InvalidAlgorithmParameterException e) {
            LOGGER.error("Error when trying to get cipher in decryption mode.");
            LOGGER.error(e.getMessage());
        }
        return cipher;
    }

    /**
     * Generates a new secret key spec according to parameters.
     *
     * @param aesKey key.
     * @return secret key spec.
     */
    private Key generateKeySpec(final String aesKey) {
        if (Objects.isNull(aesKey) || aesKey.isEmpty()) {
            throw new TestInitializationError("Error with AES Key.");
        }
        return new SecretKeySpec(aesKey.getBytes(StandardCharsets.UTF_8), KEY_TYPE);
    }

    /**
     * Generates a new initialization vector key spec according to parameters.
     *
     * @param initializationVector vector.
     * @return initialization vector key spec.
     */
    private IvParameterSpec generateInitialVector(final String initializationVector) {
        if (Objects.isNull(initializationVector) || initializationVector.isEmpty()) {
            throw new TestInitializationError("Error with Initialization Vector Key.");
        }
        return new IvParameterSpec(initializationVector.getBytes(StandardCharsets.UTF_8));
    }
}
