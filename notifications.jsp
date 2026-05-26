<%@ page import="java.util.*, com.farmerconnect.model.Notification, com.farmerconnect.dao.UserDAO, com.farmerconnect.dao.CropDAO" %>

<%
    List<Notification> list = (List<Notification>) request.getAttribute("notifications");
%>

<h1>Notifications</h1>

<% if (list == null || list.isEmpty()) { %>
    <p>No notifications yet.</p>
<% } else { 

    UserDAO udao = new UserDAO();
    CropDAO cdao = new CropDAO();

    for (Notification n : list) { 
        com.farmerconnect.model.User buyer = udao.getUserById(n.getBuyerId());
        com.farmerconnect.model.Crop crop = cdao.getCropById(n.getCropId());
%>

<div class="box">
    <h3>Order Received</h3>

    <p><strong>Buyer:</strong> <%= buyer.getName() %></p>
    <p><strong>Crop:</strong> <%= crop.getCropName() %></p>
    <p><strong>Quantity:</strong> <%= n.getQuantity() %> kg</p>
    <p><strong>Time:</strong> <%= n.getCreatedAt() %></p>
</div>

<% } } %>
