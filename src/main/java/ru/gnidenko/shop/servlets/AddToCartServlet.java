package ru.gnidenko.shop.servlets;

import ru.gnidenko.shop.model.Product;

import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/cart")
public class AddToCartServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.getRequestDispatcher("/cart.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        Long id = Long.parseLong(req.getParameter("id"));
        ServletContext context = getServletContext();
        List<Product> products = (List<Product>) context.getAttribute("products");
        Product product = products.stream()
            .filter(item -> item.getId().equals(id))
            .findFirst().orElseThrow();

        HttpSession session = req.getSession();
        List<Product> cartItems = (List<Product>) session.getAttribute("cart");
        if (cartItems == null) {
            cartItems = new ArrayList<>();
            cartItems.add(product);
            session.setAttribute("cart", cartItems);
        } else {
            cartItems.add(product);
            session.setAttribute("cart", cartItems);
        }
        resp.sendRedirect("catalog");

    }
}
