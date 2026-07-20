<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Dashboard - User Registration</title>
    <!-- Custom Modern Styling -->
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

    <div class="dashboard-container">
        <div class="dashboard-header">
            <div class="welcome-section">
                <h1>Hello, ${sessionScope.user.fullName}!</h1>
                <p>Welcome to your workspace dashboard.</p>
            </div>
            <div>
                <a href="${pageContext.request.contextPath}/logout" class="btn-secondary">Sign Out</a>
            </div>
        </div>

        <div class="profile-card">
            <div class="profile-title">Account Details</div>
            
            <div class="profile-info-grid">
                <!-- User ID -->
                <div class="info-item">
                    <span class="info-label">User ID</span>
                    <span class="info-value">#${sessionScope.user.id}</span>
                </div>

                <!-- Username -->
                <div class="info-item">
                    <span class="info-label">Username</span>
                    <span class="info-value">@${sessionScope.user.username}</span>
                </div>

                <!-- Email -->
                <div class="info-item">
                    <span class="info-label">Email Address</span>
                    <span class="info-value">${sessionScope.user.email}</span>
                </div>

                <!-- Created At -->
                <div class="info-item">
                    <span class="info-label">Registered On</span>
                    <span class="info-value">${sessionScope.user.formattedCreatedAt}</span>
                </div>
            </div>
        </div>
    </div>

</body>
</html>
