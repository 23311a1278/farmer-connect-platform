package com.farmerconnect.servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.farmerconnect.dao.UserDAO;
import com.farmerconnect.model.User;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    @Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Read data from form
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String phone = request.getParameter("phone");
        String address = request.getParameter("address");
        String password = request.getParameter("password");
        String role = request.getParameter("role");

        // Create user object
        User user = new User();
        user.setName(name);
        user.setEmail(email);
        user.setPhone(phone);
        user.setAddress(address);
        user.setPassword(password);
        user.setRole(role);

        // Save using DAO
        UserDAO dao = new UserDAO();
        boolean registered = dao.registerUser(user);

        if (registered) {
            response.sendRedirect("login.html");
        } else {
            response.getWriter().println("❌ Registration failed. Try again.");
        }
    }
}
