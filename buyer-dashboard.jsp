<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="com.farmerconnect.model.User" %>
<%
    User user = (User) session.getAttribute("user");
    if (user == null) {
        response.sendRedirect("login.jsp");
        return;
    }
%>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Buyer Dashboard</title>
    <link rel="stylesheet" href="buyer-dashboard.css">
</head>

<body>

<!-- LEFT SIDEBAR -->
<div class="sidebar">
    <div class="logo-section">
        <span class="logo">🌾 Buyer</span>
        <h2 class="title">Buyer</h2>
    </div>

    <a class="side-link active" href="buyer-dashboard.jsp">Dashboard</a>
    <a class="side-link" href="buyer-profile.jsp">Profile</a>

    <!-- IMPORTANT: FIXED LINK BELOW -->
    <a class="side-link" href="viewCrops">View Crops</a>

    <a class="side-link" href="buyer-messages.jsp">Messages</a>
    <a class="side-link logout" href="logout">Logout</a>
</div>

<!-- MAIN CONTENT -->
<div class="main-content">
    <h1 class="welcome-title">Welcome, <%= user.getName() %></h1>

    <div class="info-card">
        <p>Browse available crops, chat with farmers, and place orders directly!</p>
    </div>
</div>

</body>
</html>
