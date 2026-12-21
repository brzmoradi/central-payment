package ir.tamin.finance.payment.util;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;

public class HashUtils {


    public static String md5Base64(String value) {
        return hashBase64(value, "MD5");
    }

    public static String sha256Base64(String value) {
        return hashBase64(value, "SHA-256");
    }

    public static String sha512Base64(String value) {
        return hashBase64(value, "SHA-512");
    }


    public static String hashBase64(String value, String algorithm) {

        if (value == null) {
            return null;
        }

        try {

            MessageDigest digest = MessageDigest.getInstance(algorithm);

            byte[] hashBytes = digest.digest(
                    value.getBytes(StandardCharsets.UTF_8)
            );

            return Base64.getEncoder()
                    .encodeToString(hashBytes);

        } catch (NoSuchAlgorithmException e) {
            throw new IllegalArgumentException(
                    "Invalid hash algorithm: " + algorithm,
                    e
            );
        }
    }
}
