package com.restman.controller;

import com.restman.dao.StaffDAO;
import com.restman.model.Staff;
import org.mindrot.jbcrypt.BCrypt;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.getRequestDispatcher("/WEB-INF/views/member/register.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        String username = req.getParameter("username");
        String password = req.getParameter("password");
        String confirmPassword = req.getParameter("confirmPassword");
        String fullName = req.getParameter("fullName");
        String email = req.getParameter("email");
        String phone = req.getParameter("phone");
        if (StaffDAO.existsByUsername(username)) {
            req.setAttribute("error", "Tên đăng nhập đã tồn tại!");
            req.getRequestDispatcher("/WEB-INF/views/register.jsp").forward(req, resp);
            return;
        }
        if (!password.equals(confirmPassword)) {
            req.setAttribute("error", "Mật khẩu và xác nhận mật khẩu không khớp!");
            req.setAttribute("username", username);
            req.setAttribute("fullName", fullName);
            req.setAttribute("email", email);
            req.setAttribute("phone", phone);
            req.getRequestDispatcher("/WEB-INF/views/member/register.jsp").forward(req, resp);
            return;
        }
        String hashedPassword = BCrypt.hashpw(password, BCrypt.gensalt());
        Staff staff = new Staff();
        staff.setUsername(username);
        staff.setPassword(hashedPassword);
        staff.setFullName(fullName);
        staff.setEmail(email);
        staff.setPhone(phone);
        staff.setRole("staff");
        staff.setPosition("manager");
        boolean success = StaffDAO.register(staff);
        if (success) {
            resp.sendRedirect(req.getContextPath() + "/login?register=success");
            return;
        } else {
            req.setAttribute("error", "Đăng ký thất bại. Vui lòng thử lại!");
            req.getRequestDispatcher("/WEB-INF/views/member/register.jsp").forward(req, resp);
        }
    }
}
