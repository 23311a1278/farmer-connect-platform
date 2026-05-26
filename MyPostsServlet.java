package com.farmerconnect.servlet;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.farmerconnect.dao.CropDAO;
import com.farmerconnect.model.Crop;
import com.farmerconnect.model.User;

@WebServlet("/myPosts")
public class MyPostsServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("user");

        if (user == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        CropDAO dao = new CropDAO();
        List<Crop> posts = dao.getCropsByFarmerId(user.getId());

        request.setAttribute("posts", posts);
        request.getRequestDispatcher("my-posts.jsp").forward(request, response);
    }
}
