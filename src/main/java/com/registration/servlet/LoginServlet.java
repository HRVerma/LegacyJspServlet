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

@WebServlet(name = "LoginServlet", urlPatterns = {"/login"})
public class LoginServlet extends HttpServlet {

    private final UserDao userDao = UserDaoImpl.getInstance();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        HttpSession session = request.getSession(false);
        if (session != null) {
            // If already logged in, redirect directly to dashboard
            if (session.getAttribute("user") != null) {
                response.sendRedirect(request.getContextPath() + "/dashboard");
                return;
            }
            
            // Extract flash success message if set from registration
            String successMsg = (String) session.getAttribute("successMessage");
            if (successMsg != null) {
                request.setAttribute("success", successMsg);
                session.removeAttribute("successMessage");
            }
        }
        
        request.getRequestDispatcher("/views/login.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String username = request.getParameter("username");
        String password = request.getParameter("password");

        username = (username != null) ? username.trim() : "";

        if (username.isEmpty() || password == null || password.isEmpty()) {
            request.setAttribute("error", "Username and password are required.");
            request.setAttribute("usernameVal", username);
            request.getRequestDispatcher("/views/login.jsp").forward(request, response);
            return;
        }

        User user = userDao.getUserByUsername(username);

        if (user != null && PasswordUtil.checkPassword(password, user.getPassword())) {
            // Authentication successful - create session
            HttpSession session = request.getSession(true);
            session.setAttribute("user", user);
            
            // Redirect to dashboard
            response.sendRedirect(request.getContextPath() + "/dashboard");
        } else {
            // Authentication failed
            request.setAttribute("error", "Invalid username or password.");
            request.setAttribute("usernameVal", username);
            request.getRequestDispatcher("/views/login.jsp").forward(request, response);
        }
    }
}
