package ru.gnidenko.shop;

import ru.gnidenko.shop.model.Product;

import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import javax.servlet.annotation.WebListener;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@WebListener
public class AppListener implements ServletContextListener {

    private final List<Product> products = new ArrayList<>();

    @Override
    public void contextInitialized(ServletContextEvent sce) {

        Map<String, String> users = new HashMap<>();
        users.put("user1", "user1");
        users.put("user2", "user2");
        users.put("admin", "admin");

        sce.getServletContext().setAttribute("products", products);
        sce.getServletContext().setAttribute("users", users);
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {
    }
}
