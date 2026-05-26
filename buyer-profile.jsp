<%@ page import="com.farmerconnect.model.User" %>
<%
    User user = (User) session.getAttribute("user");
    if (user == null) {
        response.sendRedirect("login.jsp");
        return;
    }
%>

<h1>Your Profile</h1>

Name: <%= user.getName() %><br>
Email: <%= user.getEmail() %><br>
Phone: <%= user.getPhone() %><br>
Address: <%= user.getAddress() %><br>
Role: <%= user.getRole() %><br>

<a href="buyer-dashboard.jsp">Back</a>
