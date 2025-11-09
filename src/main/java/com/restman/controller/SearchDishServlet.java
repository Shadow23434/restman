package com.restman.controller;

import com.restman.dao.DishDAO;
import com.restman.model.Dish;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/search")
public class SearchDishServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String keyword = req.getParameter("q");
        if (keyword == null) keyword = "";
        int page = 1;
        int limit = 12;
        try {
            if (req.getParameter("page") != null) {
                page = Integer.parseInt(req.getParameter("page"));
                if (page < 1) page = 1;
            }
            if (req.getParameter("limit") != null) {
                limit = Integer.parseInt(req.getParameter("limit"));
                if (limit < 1) limit = 12;
            }
        } catch (NumberFormatException ignore) {}
        try {
            DishDAO dao = new DishDAO();
            int total = dao.count(keyword);
            int totalPages = (int) Math.ceil((double) total / limit);
            if (page > totalPages && totalPages > 0) page = totalPages;
            int offset = (page - 1) * limit;
            List<Dish> dishList = dao.search(keyword, offset, limit);
            req.setAttribute("dishList", dishList);
            req.setAttribute("q", keyword);
            req.setAttribute("currentPage", page);
            req.setAttribute("totalPages", totalPages);
            req.setAttribute("limit", limit);
            req.setAttribute("totalResults", total);
        } catch (Exception e) {
            req.setAttribute("dishList", null);
            req.setAttribute("error", e.getMessage());
        }
        req.getRequestDispatcher("/WEB-INF/views/customer/searchDishPage.jsp").forward(req, resp);
    }
}
