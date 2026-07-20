package com.registration.dao;

import com.registration.model.User;

public interface UserDao {
    /**
     * Registers a new user.
     *
     * @param user the User details to save
     * @return true if successful, false otherwise
     */
    boolean registerUser(User user);

    /**
     * Checks if the username is already registered.
     *
     * @param username the username to check
     * @return true if it exists, false otherwise
     */
    boolean checkUsernameExists(String username);

    /**
     * Checks if the email is already registered.
     *
     * @param email the email to check
     * @return true if it exists, false otherwise
     */
    boolean checkEmailExists(String email);

    /**
     * Retrieves a user by their username.
     *
     * @param username the username to look up
     * @return the User if found, null otherwise
     */
    User getUserByUsername(String username);
}
