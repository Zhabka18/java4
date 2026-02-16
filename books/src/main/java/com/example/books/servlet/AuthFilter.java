package com.example.studentgroups.servlet;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.*;

import java.io.IOException;

@WebFilter("/*")
public class AuthFilter implements Filter {
    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse resp = (HttpServletResponse) response;

        String loginURI = req.getContextPath() + "/login";
        String requestURI = req.getRequestURI();

        boolean loggedIn = (req.getSession(false) != null && req.getSession(false).getAttribute("user") != null);
        boolean loginRequest = requestURI.equals(loginURI) || requestURI.endsWith("login.jsp");

        boolean staticResource = requestURI.contains(".css") || requestURI.contains(".js") || requestURI.contains(".png");

        if (loggedIn || loginRequest || staticResource) {
            chain.doFilter(request, response);
        } else {
            resp.sendRedirect("login");
        }
    }
}
