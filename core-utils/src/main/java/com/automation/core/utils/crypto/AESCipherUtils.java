package com.automation.core.utils.crypto;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import java.nio.charset.StandardCharsets;
import java.util.Base64;

import static com.automation.core.utils.crypto.ReservedWords.AES_KEY;
import static com.automation.core.utils.crypto.ReservedWords.INITIALIZATION_VECTOR;

/**
 * Defines utility methods to decrypt values.
 */
public final class AESCipherUtils {
    private static final Logger LOGGER = LogManager.getLogger(AESCipherUtils.class);

    /**
     * Default constructor for {@link AESCipherUtils} utility class.
     */
    private AESCipherUtils() {
        // Default constructor.
    }

    /**
     * Decrypts value according to secret key and initialization vector.
     *
     * @param input value to decrypt (encoded in Base64).
     * @return decrypted value.
     */
    public static String decrypt(final String input) {
        return decrypt(input, AES_KEY.val(), INITIALIZATION_VECTOR.val());
    }

    /**
     * Decrypts value according to secret key and initialization vector.
     *
     * @param input                value to decrypt (encoded in Base64).
     * @param aesKey               key.
     * @param initializationVector vector.
     * @return decrypted value.
     */
    public static String decrypt(final String input, final String aesKey, final String initializationVector) {
        byte[] decodedValue = Base64.getDecoder().decode(input);
        byte[] decryptValue = new byte[0];
        try {
            decryptValue = AESCipher.getInstance(aesKey, initializationVector)
                    .getDecryptorCipher().doFinal(decodedValue);
        } catch (IllegalBlockSizeException | BadPaddingException e) {
            LOGGER.error("Error when trying to decrypt value.");
            LOGGER.error(e.getMessage());
        }
        return new String(decryptValue, StandardCharsets.UTF_8);
    }
}
