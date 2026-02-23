package ru.gnidenko.shop.servlets;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.Map;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.getRequestDispatcher("login.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        String username = req.getParameter("username");
        String password = req.getParameter("password");

        Map<String, String> users = (Map<String, String>) req.getServletContext().getAttribute("users");

        if (users.containsKey(username) && users.get(username).equals(password)) {
            HttpSession session = req.getSession();
            session.setAttribute("username", username);
            if (username.contains("admin")) {
                session.setAttribute("role", "admin");
            } else {
                session.setAttribute("role", "user");
            }
            resp.sendRedirect("catalog.jsp");
        } else {
            resp.sendRedirect("login.jsp?error=true");
        }

    }
}
