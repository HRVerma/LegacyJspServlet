package com.registration.servlet;

import com.registration.dao.UserDao;
import com.registration.dao.UserDaoImpl;
import com.registration.model.User;
import com.registration.util.PasswordUtil;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.regex.Pattern;

@WebServlet(name = "RegisterServlet", urlPatterns = {"/register"})
public class RegisterServlet extends HttpServlet {

    private final UserDao userDao = UserDaoImpl.getInstance();
    private static final Pattern EMAIL_PATTERN = Pattern.compile("^[A-Za-z0-9+_.-]+@(.+)$");

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        request.getRequestDispatcher("/views/register.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String username = request.getParameter("username");
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        String confirmPassword = request.getParameter("confirmPassword");
        String fullName = request.getParameter("fullName");

        // Trim inputs to handle accidental whitespace
        username = (username != null) ? username.trim() : "";
        email = (email != null) ? email.trim() : "";
        fullName = (fullName != null) ? fullName.trim() : "";

        // Form Validation
        String errorMsg = null;

        if (username.isEmpty() || email.isEmpty() || password == null || password.isEmpty() || fullName.isEmpty()) {
            errorMsg = "All fields are required.";
        } else if (username.length() < 3 || username.length() > 20) {
            errorMsg = "Username must be between 3 and 20 characters.";
        } else if (!username.matches("^[a-zA-Z0-9_]+$")) {
            errorMsg = "Username can only contain alphanumeric characters and underscores.";
        } else if (!EMAIL_PATTERN.matcher(email).matches()) {
            errorMsg = "Please enter a valid email address.";
        } else if (password.length() < 6) {
            errorMsg = "Password must be at least 6 characters long.";
        } else if (!password.equals(confirmPassword)) {
            errorMsg = "Passwords do not match.";
        } else if (userDao.checkUsernameExists(username)) {
            errorMsg = "Username is already registered.";
        } else if (userDao.checkEmailExists(email)) {
            errorMsg = "Email address is already registered.";
        }

        if (errorMsg != null) {
            // Repopulate form with user inputs (except passwords)
            request.setAttribute("error", errorMsg);
            request.setAttribute("usernameVal", username);
            request.setAttribute("emailVal", email);
            request.setAttribute("fullNameVal", fullName);
            request.getRequestDispatcher("/views/register.jsp").forward(request, response);
            return;
        }

        // Hashing password
        String hashedPassword = PasswordUtil.hashPassword(password);

        // Save User
        User user = new User();
        user.setUsername(username);
        user.setEmail(email);
        user.setPassword(hashedPassword);
        user.setFullName(fullName);

        boolean success = userDao.registerUser(user);
        System.out.println("User : " +user);
        if (success) {
            // Registration success - redirect to login page with alert
            HttpSession session = request.getSession();
            session.setAttribute("successMessage", "Registration successful! You can now log in.");
            response.sendRedirect(request.getContextPath() + "/login");
        } else {
            request.setAttribute("error", "An error occurred during registration. Please try again.");
            request.getRequestDispatcher("/views/register.jsp").forward(request, response);
        }
    }
}
