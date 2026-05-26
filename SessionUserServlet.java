package com.farmerconnect.servlet;

import java.io.IOException;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.farmerconnect.model.User;

@WebServlet("/session-user")
public class SessionUserServlet extends HttpServlet {
    @Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        User user = (User) request.getSession().getAttribute("user");

        response.setContentType("application/json");

        if (user == null) {
            response.getWriter().write("{}");
            return;
        }

        String json = "{"
                + "\"name\":\"" + user.getName() + "\","
                + "\"email\":\"" + user.getEmail() + "\","
                + "\"phone\":\"" + user.getPhone() + "\","
                + "\"address\":\"" + user.getAddress() + "\","
                + "\"role\":\"" + user.getRole() + "\""
                + "}";

        response.getWriter().write(json);
    }
}
