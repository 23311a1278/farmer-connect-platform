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
    <title>Post a New Crop</title>
    <link rel="stylesheet" href="dashboard.css">

    <style>
        .content {
            margin-left: 280px;
            padding: 40px;
            background: #e9f6ea;
            height: 100vh;
        }

        .form-box {
            background: white;
            padding: 35px;
            border-radius: 20px;
            width: 70%;
            box-shadow: 0px 0px 10px rgba(0,0,0,0.1);
            margin-top: 20px;
        }

        label {
            display: block;
            font-size: 20px;
            font-weight: bold;
            margin: 10px 0 5px 0;
        }

        input[type="text"], input[type="number"], input[type="file"] {
            width: 100%;
            padding: 12px;
            border-radius: 10px;
            border: 1px solid #aaa;
            margin-bottom: 20px;
            font-size: 18px;
        }

        .btn {
            background: #155e22;
            color: white;
            padding: 12px 25px;
            border: none;
            border-radius: 12px;
            font-size: 20px;
            cursor: pointer;
        }

        .btn:hover {
            background: #0d4417;
        }
    </style>
</head>

<body>

<div class="sidebar">
    <h2>Farmer</h2>

    <a href="farmer-dashboard.jsp">Dashboard</a>
    <a href="farmer-profile.jsp">Profile</a>
    <a class="active" href="post-crops.jsp">Post Crops</a>
    <a href="myPosts">My Posts</a>
    <a href="logout" class="logout">Logout</a>
</div>

<div class="content">
    <h1 style="font-size:45px; color:#145a1d;">Post a New Crop</h1>

    <div class="form-box">
        <form action="postCrop" method="post">

            <!-- FIXED FIELD NAME -->
            <label>Crop Name</label>
            <input type="text" name="cropName" required>

            <label>Price (per kg)</label>
            <input type="number" name="price" step="0.01" required>

            <label>Quantity (kg)</label>
            <input type="number" name="quantity" required>

            <!-- OPTIONAL IMAGE -->
            <label>Crop Image</label>
            <input type="file" name="image">

            <button type="submit" class="btn">Post Crop</button>
        </form>
    </div>
</div>

</body>
</html>
