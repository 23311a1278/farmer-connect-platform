<%
    if (session.getAttribute("user") == null) {
        response.sendRedirect("login.html");
        return;
    }
%>

<!DOCTYPE html>
<html>
<head>
    <title>Messages</title>
    <link rel="stylesheet" href="buyer-dashboard.css">
</head>

<body>

<div class="sidebar">
    <h2>Buyer</h2>
    <a href="buyer-dashboard.html">Dashboard</a>
    <a href="buyer-profile.jsp">Profile</a>
    <a href="buyer-view-crops.jsp">View Crops</a>
    <a class="active" href="messages.jsp">Messages</a>
    <a href="logout">Logout</a>
</div>

<div class="content">
    <h1>Messages</h1>
    <p>This page will be used for chatting (we will build later).</p>
</div>

</body>
</html>
