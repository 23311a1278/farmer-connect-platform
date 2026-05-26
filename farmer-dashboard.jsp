<%@ page language="java" contentType="text/html; charset=UTF-8" %>
<%@ page import="com.farmerconnect.model.User" %>

<%
    User user = (User) session.getAttribute("user");

    if (user == null) {
        response.sendRedirect("login.jsp");
        return;
    }
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Farmer Dashboard</title>
    <link rel="stylesheet" href="dashboard.css">
</head>

<body>

<!-- SIDEBAR -->
<div class="sidebar">
    <h2 class="dash-title">🌾 Farmer</h2>

    <a class="side-link active" href="farmer-dashboard.jsp">Dashboard</a>
    <a class="side-link" href="farmer-profile.jsp">Profile</a>
    <a class="side-link" href="post-crops.jsp">Post Crops</a>
    <a class="side-link" href="my-posts.jsp">My Posts</a>
    <a class="side-link" href="notifications">Notifications</a>
    <a class="side-link logout" href="logout">Logout</a>
</div>


<!-- MAIN CONTENT -->
<div class="content">
    <h1>Welcome, <%= user.getName() %></h1>

    <div class="dashboard-box">
        <p>Manage your crops, check your posts, and receive orders from buyers.</p>
    </div>

    <!-- NOTIFICATIONS SECTION (optional, for orders) -->
    <%
        Object notif = request.getAttribute("notifications");
        if (notif != null) {
    %>
        <div class="notification-box">
            <h3>New Orders</h3>
            <p>You have new crop orders!</p>
        </div>
    <% } %>


</div>

</body>
</html>
