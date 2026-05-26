package com.farmerconnect.servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.farmerconnect.dao.UserDAO;
import com.farmerconnect.model.User;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    @Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String email = req.getParameter("email");
        String password = req.getParameter("password");
        String role = req.getParameter("role");

        UserDAO dao = new UserDAO();
        User user = dao.login(email, password);

        if (user == null) {
            resp.getWriter().println("<script>alert('Invalid credentials'); window.location='login.jsp';</script>");
            return;
        }

        if (!user.getRole().equals(role)) {
            resp.getWriter().println("<script>alert('Wrong role selected!'); window.location='login.jsp';</script>");
            return;
        }

        HttpSession session = req.getSession();
        session.setAttribute("user", user);

        if (role.equals("farmer")) {
            resp.sendRedirect("farmer-dashboard.jsp");
        } else {
            resp.sendRedirect("buyer-dashboard.jsp");
        }
    }
}
