<%@ page language="java" contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Login | Farmer Connect</title>
    <link rel="stylesheet" href="login.css">
</head>

<body>

<div class="container">

    <h2 class="title">🌾 Farmer Connect</h2>

    <div class="role-toggle">
        <button type="button" id="farmerBtn" class="active" onclick="setRole('farmer')">Farmer</button>
        <button type="button" id="buyerBtn" onclick="setRole('buyer')">Buyer</button>
    </div>

    <!-- REAL BACKEND LOGIN -->
    <form action="login" method="post">

        <label>Email</label>
        <input type="email" name="email" placeholder="Enter email" required>

        <label>Password</label>
        <input type="password" name="password" placeholder="Enter password" required>

        <input type="hidden" id="role" name="role" value="farmer">

        <button type="submit" class="login-btn">Login</button>
    </form>

    <p>Don't have an account? <a href="register.jsp">Register</a></p>

</div>

<script>
function setRole(role) {
    document.getElementById("role").value = role;
    document.getElementById("farmerBtn").classList.remove("active");
    document.getElementById("buyerBtn").classList.remove("active");

    if (role === "farmer") {
        document.getElementById("farmerBtn").classList.add("active");
    } else {
        document.getElementById("buyerBtn").classList.add("active");
    }
}
</script>

</body>
</html>
