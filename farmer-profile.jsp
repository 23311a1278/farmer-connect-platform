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
    <title>Farmer Profile</title>
    <link rel="stylesheet" href="dashboard.css">
</head>

<body>

<div class="sidebar">
    <h2>Farmer</h2>

    <a href="farmer-dashboard.jsp">Dashboard</a>
    <a class="active" href="farmer-profile.jsp">Profile</a>
    <a href="post-crops.jsp">Post Crops</a>
    <a href="my-posts.jsp">My Posts</a>
    <a href="logout" class="logout">Logout</a>
</div>

<div class="content">
    <h1>Your Profile</h1>

    <div class="box">
        <p><strong>Name:</strong> <%= user.getName() %></p>
        <p><strong>Email:</strong> <%= user.getEmail() %></p>
        <p><strong>Phone:</strong> <%= user.getPhone() %></p>
        <p><strong>Address:</strong> <%= user.getAddress() %></p>
        <p><strong>Role:</strong> <%= user.getRole() %></p>
    </div>
</div>

</body>
</html>
