<%@ page import="java.util.*, com.farmerconnect.model.Crop, com.farmerconnect.model.User" %>

<%
    User user = (User) session.getAttribute("user");
    if (user == null) {
        response.sendRedirect("login.jsp");
        return;
    }

    List<Crop> crops = (List<Crop>) request.getAttribute("crops");
    String success = (String) request.getAttribute("success");
%>

<!DOCTYPE html>
<html>
<head>
    <title>Available Crops</title>
    <link rel="stylesheet" href="dashboard.css">

    <style>
        .crop-card {
            background: white;
            padding: 20px;
            border-radius: 12px;
            box-shadow: 0 4px 12px rgba(0,0,0,0.1);
            width: 28%;
            margin: 20px;
        }

        .order-btn {
            margin-top: 12px;
            width: 100%;
            padding: 12px;
            background: #1b5e20;
            border: none;
            border-radius: 8px;
            color: white;
            cursor: pointer;
            font-size: 16px;
        }

        .order-btn:hover {
            background: #124517;
        }

        .crops-grid {
            display: flex;
            flex-wrap: wrap;
        }

        .success-box {
            background: #d4edda;
            border-left: 5px solid #1b5e20;
            padding: 15px;
            width: 50%;
            margin-bottom: 20px;
            font-size: 18px;
            color: #155724;
            border-radius: 8px;
        }
    </style>
</head>

<body>

<div class="sidebar">
    <h2>Buyer</h2>
    <a href="buyer-dashboard.jsp">Dashboard</a>
    <a href="buyer-profile.jsp">Profile</a>
    <a class="active" href="viewCrops">View Crops</a>
    <a href="buyer-messages.jsp">Messages</a>
    <a href="logout">Logout</a>
</div>

<div class="main-content">
    <h1>Available Crops</h1>

    <% if ("1".equals(success)) { %>
        <div class="success-box">
            ✔ Order placed successfully!
        </div>
    <% } %>

    <div class="crops-grid">
        <% if (crops != null && !crops.isEmpty()) { %>
            <% for (Crop c : crops) { %>

                <div class="crop-card">
                    <h3><%= c.getCropName() %></h3>
                    <p><strong>Price:</strong> ₹<%= c.getPrice() %></p>
                    <p><strong>Quantity:</strong> <%= c.getQuantity() %> kg</p>

                    <form action="orderCrop" method="post">
                        <input type="hidden" name="cropId" value="<%= c.getId() %>">
                        <input type="hidden" name="farmerId" value="<%= c.getFarmerId() %>">

                        <input type="number" name="quantity" placeholder="Enter quantity" required>

                        <button type="submit" class="order-btn">Order Now</button>
                    </form>
                </div>

            <% } %>
        <% } else { %>
            <p>No crops posted yet.</p>
        <% } %>
    </div>

</div>

</body>
</html>
