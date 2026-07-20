<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Sign In - User Registration</title>
    <!-- Custom Modern Styling -->
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

    <div class="auth-container">
        <div class="auth-header">
            <h1>Welcome Back</h1>
            <p>Please enter your details to access your account.</p>
        </div>

        <!-- Display Success Message (e.g. after Registration or Logout) -->
        <c:if test="${not empty success}">
            <div class="alert alert-success" role="alert">
                <svg width="20" height="20" fill="currentColor" viewBox="0 0 20 20">
                    <path fill-rule="evenodd" d="M10 18a8 8 0 100-16 8 8 0 000 16zm3.707-9.293a1 1 0 00-1.414-1.414L9 10.586 7.707 9.293a1 1 0 00-1.414 1.414l2 2a1 1 0 001.414 0l4-4z" clip-rule="evenodd"/>
                </svg>
                <span>${success}</span>
            </div>
        </c:if>

        <!-- Display Error Message -->
        <c:if test="${not empty error}">
            <div class="alert alert-danger" role="alert">
                <svg width="20" height="20" fill="currentColor" viewBox="0 0 20 20">
                    <path fill-rule="evenodd" d="M18 10a8 8 0 11-16 0 8 8 0 0116 0zm-7 4a1 1 0 11-2 0 1 1 0 012 0zm-1-9a1 1 0 00-1 1v4a1 1 0 102 0V6a1 1 0 00-1-1z" clip-rule="evenodd"/>
                </svg>
                <span>${error}</span>
            </div>
        </c:if>

        <form action="${pageContext.request.contextPath}/login" method="POST">
            <!-- Username -->
            <div class="form-group">
                <label for="username" class="form-label">Username</label>
                <div class="input-container">
                    <input type="text" id="username" name="username" class="form-input" 
                           placeholder="e.g. harish-kumar" value="${usernameVal}" required autocomplete="username">
                </div>
            </div>

            <!-- Password -->
            <div class="form-group">
                <label for="password" class="form-label">Password</label>
                <div class="input-container">
                    <input type="password" id="password" name="password" class="form-input" 
                           placeholder="••••••••" required autocomplete="current-password">
                </div>
            </div>

            <!-- Submit Button -->
            <button type="submit" class="btn-primary">Sign In</button>
        </form>

        <div class="auth-footer-text">
            Don't have an account? 
            <a href="${pageContext.request.contextPath}/register" class="auth-link">Sign Up</a>
        </div>
        
        <!-- Helpful notice for demo account -->
        <div style="margin-top: 24px; padding: 12px; background: rgba(56, 189, 248, 0.05); border: 1px dashed rgba(56, 189, 248, 0.2); border-radius: 12px; font-size: 0.8rem; text-align: center; color: var(--text-muted);">
            Demo account available:<br>
            Username: <strong style="color: var(--accent-color);">harish-kumar</strong> | Password: <strong style="color: var(--accent-color);">Password123</strong>
        </div>
    </div>

</body>
</html>
