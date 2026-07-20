package com.registration.util;

import org.mindrot.jbcrypt.BCrypt;

public class PasswordUtil {

    /**
     * Hashes the plaintext password using BCrypt.
     *
     * @param plaintextPassword the raw password to hash
     * @return the hashed password
     */
    public static String hashPassword(String plaintextPassword) {
        if (plaintextPassword == null || plaintextPassword.isEmpty()) {
            throw new IllegalArgumentException("Password cannot be empty");
        }
        return BCrypt.hashpw(plaintextPassword, BCrypt.gensalt(12));
    }

    /**
     * Checks if a plaintext password matches the hashed version.
     *
     * @param plaintextPassword the raw password
     * @param hashedPassword    the BCrypt hashed password
     * @return true if the passwords match, false otherwise
     */
    public static boolean checkPassword(String plaintextPassword, String hashedPassword) {
        if (plaintextPassword == null || hashedPassword == null) {
            return false;
        }
        try {
            return BCrypt.checkpw(plaintextPassword, hashedPassword);
        } catch (Exception e) {
            return false;
        }
    }
}
