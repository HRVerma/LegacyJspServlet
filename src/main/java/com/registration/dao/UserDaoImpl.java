package com.registration.dao;

import com.registration.model.User;
import com.registration.util.PasswordUtil;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

public class UserDaoImpl implements UserDao {
    
    // Thread-safe repository mapping username (lowercase) to User object
    private static final Map<String, User> usersByUsername = new ConcurrentHashMap<>();
    // Thread-safe repository mapping email (lowercase) to User object
    private static final Map<String, User> usersByEmail = new ConcurrentHashMap<>();
    
    private static final AtomicLong idGenerator = new AtomicLong(1);
    private static UserDaoImpl instance;

    private UserDaoImpl() {
        // Pre-populate with a demo account for testing purposes
        User demoUser = new User();
        demoUser.setId(idGenerator.getAndIncrement());
        demoUser.setUsername("harish_kumar");
        demoUser.setEmail("harish@gmail.com");
        // Password123 hashed
        demoUser.setPassword(PasswordUtil.hashPassword("Password123"));
        demoUser.setFullName("Harish Kumar");
        demoUser.setCreatedAt(LocalDateTime.now());

        usersByUsername.put(demoUser.getUsername().toLowerCase(), demoUser);
        usersByEmail.put(demoUser.getEmail().toLowerCase(), demoUser);
    }

    public static synchronized UserDaoImpl getInstance() {
        if (instance == null) {
            instance = new UserDaoImpl();
        }
        return instance;
    }

    @Override
    public boolean registerUser(User user) {
        if (user == null || user.getUsername() == null || user.getEmail() == null) {
            return false;
        }

        String usernameKey = user.getUsername().toLowerCase();
        String emailKey = user.getEmail().toLowerCase();

        // Check again to avoid race conditions
        if (usersByUsername.containsKey(usernameKey) || usersByEmail.containsKey(emailKey)) {
            return false;
        }

        user.setId(idGenerator.getAndIncrement());
        user.setCreatedAt(LocalDateTime.now());

        usersByUsername.put(usernameKey, user);
        usersByEmail.put(emailKey, user);
        return true;
    }

    @Override
    public boolean checkUsernameExists(String username) {
        if (username == null) {
            return false;
        }
        return usersByUsername.containsKey(username.toLowerCase());
    }

    @Override
    public boolean checkEmailExists(String email) {
        if (email == null) {
            return false;
        }
        return usersByEmail.containsKey(email.toLowerCase());
    }

    @Override
    public User getUserByUsername(String username) {
        if (username == null) {
            return null;
        }
        return usersByUsername.get(username.toLowerCase());
    }
}
