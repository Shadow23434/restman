package com.restman.controller;

import javax.servlet.*;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

@WebFilter(urlPatterns = {"/manager-home", "/report/*"})
public class AuthenticationFilter implements Filter {
    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse resp = (HttpServletResponse) response;
        HttpSession session = req.getSession(false);
        boolean loggedIn = (session != null && session.getAttribute("user") != null);
        String loginURI = req.getContextPath() + "/login";

        if (loggedIn) {
            Object user = session.getAttribute("user");
            String role = null;
            try {
                java.lang.reflect.Method getRole = user.getClass().getMethod("getRole");
                role = (String) getRole.invoke(user);
            } catch (Exception e) {
                role = null;
            }
            if ("staff".equalsIgnoreCase(role) || "manager".equalsIgnoreCase(role)) {
                chain.doFilter(request, response);
                return;
            } else {
                resp.sendRedirect(loginURI + "?error=not_authorized");
                return;
            }
        }
        // Nếu chưa đăng nhập
        resp.sendRedirect(loginURI);
    }
}
