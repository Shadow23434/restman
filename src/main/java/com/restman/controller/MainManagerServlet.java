package com.restman.controller;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet(name = "MainManagerServlet", urlPatterns = {"/manager-home"})
public class MainManagerServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        Object user = request.getSession().getAttribute("user");
        request.setAttribute("manager", user);
        request.getRequestDispatcher("/WEB-INF/views/manager/mainManagerPage.jsp").forward(request, response);
    }
}
