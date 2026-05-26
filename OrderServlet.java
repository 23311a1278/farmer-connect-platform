package com.farmerconnect.servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.farmerconnect.dao.NotificationDAO;
import com.farmerconnect.dao.OrderDAO;
import com.farmerconnect.model.Notification;
import com.farmerconnect.model.Order;
import com.farmerconnect.model.User;

@WebServlet("/orderCrop")
public class OrderServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("user");

        if (user == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        // ---- Read form values ----
        int cropId = Integer.parseInt(request.getParameter("cropId"));
        int farmerId = Integer.parseInt(request.getParameter("farmerId"));
        int buyerId = user.getId();
        int qty = Integer.parseInt(request.getParameter("quantity"));

        // ---- Save Order ----
        Order order = new Order();
        order.setCropId(cropId);
        order.setFarmerId(farmerId);
        order.setBuyerId(buyerId);
        order.setQuantity(qty);

        new OrderDAO().insertOrder(order);

        // ---- Save Notification ----
        Notification notif = new Notification();
        notif.setFarmerId(farmerId);
        notif.setBuyerId(buyerId);
        notif.setCropId(cropId);
        notif.setQuantity(qty);
        notif.setMessage("New order received!");

        new NotificationDAO().addNotification(notif);

        // ---- Redirect back with success ----
        response.sendRedirect("viewCrops?success=1");
    }
}
