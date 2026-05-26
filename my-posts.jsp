<%@ page import="java.util.*, com.farmerconnect.model.User, com.farmerconnect.model.Crop" %>

<%
    User user = (User) session.getAttribute("user");
    if (user == null) {
        response.sendRedirect("login.jsp");
        return;
    }

    List<Crop> posts = (List<Crop>) request.getAttribute("posts");
%>

<!DOCTYPE html>
<html>
<head>
    <title>My Posts</title>
    <link rel="stylesheet" href="dashboard.css">
</head>

<body>

<div class="sidebar">
    <h2>Farmer</h2>

    <a href="farmer-dashboard.jsp">Dashboard</a>
    <a href="farmer-profile.jsp">Profile</a>
    <a href="post-crops.jsp">Post Crops</a>
    <a class="active" href="myPosts">My Posts</a>
    <a href="logout" class="logout">Logout</a>
</div>

<div class="content">
    <h1>My Posted Crops</h1>

    <div class="box">
        <div class="crops-container">

            <% if (posts != null && !posts.isEmpty()) {
                for (Crop c : posts) { %>

                    <div class="crop-card">
                        <h3><%= c.getCropName() %></h3>
                        <p><strong>Price:</strong> <%= c.getPrice() %></p>
                        <p><strong>Quantity:</strong> <%= c.getQuantity() %> kg</p>
                    </div>

            <%  }
            } else { %>

                <p>No crops posted yet.</p>

            <% } %>

        </div>
    </div>
</div>

</body>
</html>
