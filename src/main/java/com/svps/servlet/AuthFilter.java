package com.svps.servlet;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebFilter("/*") // Apply to all routes
public class AuthFilter implements Filter {

    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse res = (HttpServletResponse) response;

        String path = req.getRequestURI();
        HttpSession session = req.getSession(false);

        boolean loggedIn = session != null && session.getAttribute("email") != null;
        boolean isLoginRequest = path.endsWith("login.html") || path.endsWith("LoginServlet");
        boolean isStatic = path.matches(".*\\.(css|js|png|jpg|jpeg|gif|ico)$");

        if (loggedIn || isLoginRequest || isStatic) {
            chain.doFilter(request, response);
        } else {
            res.sendRedirect("login.html");
        }
    }
}


