<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Create Your Account - Sign Up</title>
    <!-- Custom Modern Styling -->
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

    <div class="auth-container">
        <div class="auth-header">
            <h1>Create Account</h1>
            <p>Join us today by registering your account details below.</p>
        </div>

        <!-- Display Server-side Validation Error -->
        <c:if test="${not empty error}">
            <div class="alert alert-danger" role="alert">
                <svg width="20" height="20" fill="currentColor" viewBox="0 0 20 20">
                    <path fill-rule="evenodd" d="M18 10a8 8 0 11-16 0 8 8 0 0116 0zm-7 4a1 1 0 11-2 0 1 1 0 012 0zm-1-9a1 1 0 00-1 1v4a1 1 0 102 0V6a1 1 0 00-1-1z" clip-rule="evenodd"/>
                </svg>
                <span>${error}</span>
            </div>
        </c:if>

        <form action="${pageContext.request.contextPath}/register" method="POST" id="registerForm">
            <!-- Full Name -->
            <div class="form-group">
                <label for="fullName" class="form-label">Full Name</label>
                <div class="input-container">
                    <input type="text" id="fullName" name="fullName" class="form-input" 
                           placeholder="e.g. Karish Kumar" value="${fullNameVal}" required autocomplete="name">
                </div>
            </div>

            <!-- Username -->
            <div class="form-group">
                <label for="username" class="form-label">Username</label>
                <div class="input-container">
                    <input type="text" id="username" name="username" class="form-input" 
                           placeholder="e.g. harish_kumar" value="${usernameVal}" required autocomplete="username">
                </div>
            </div>

            <!-- Email Address -->
            <div class="form-group">
                <label for="email" class="form-label">Email Address</label>
                <div class="input-container">
                    <input type="email" id="email" name="email" class="form-input" 
                           placeholder="e.g. harish@example.com" value="${emailVal}" required autocomplete="email">
                </div>
            </div>

            <!-- Password -->
            <div class="form-group">
                <label for="password" class="form-label">Password</label>
                <div class="input-container">
                    <input type="password" id="password" name="password" class="form-input" 
                           placeholder="••••••••" required autocomplete="new-password">
                </div>
                <!-- Real-time Password Strength Meter -->
                <div id="strengthIndicator" class="password-indicator-container">
                    <div class="strength-bar-bg">
                        <div id="strengthBar" class="strength-bar"></div>
                    </div>
                    <div id="strengthText" class="strength-text"></div>
                </div>
            </div>

            <!-- Confirm Password -->
            <div class="form-group">
                <label for="confirmPassword" class="form-label">Confirm Password</label>
                <div class="input-container">
                    <input type="password" id="confirmPassword" name="confirmPassword" class="form-input" 
                           placeholder="••••••••" required autocomplete="new-password">
                </div>
            </div>

            <!-- Submit Button -->
            <button type="submit" class="btn-primary">Sign Up</button>
        </form>

        <div class="auth-footer-text">
            Already have an account? 
            <a href="${pageContext.request.contextPath}/login" class="auth-link">Sign In</a>
        </div>
    </div>

    <!-- Client-side Validation Logic -->
    <script src="${pageContext.request.contextPath}/js/validation.js"></script>
</body>
</html>
