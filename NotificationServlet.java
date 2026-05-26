package com.farmerconnect.servlet;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.farmerconnect.dao.NotificationDAO;
import com.farmerconnect.model.Notification;
import com.farmerconnect.model.User;

@WebServlet("/notifications")
public class NotificationServlet extends HttpServlet {

    @Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("user");

        if (user == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        NotificationDAO dao = new NotificationDAO();
        List<Notification> list = dao.getNotificationsByFarmer(user.getId());
        request.setAttribute("notifications", list);

        request.getRequestDispatcher("notifications.jsp").forward(request, response);

    }
}
