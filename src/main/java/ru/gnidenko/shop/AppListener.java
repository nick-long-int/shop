package ru.gnidenko.shop;

import ru.gnidenko.shop.model.Product;

import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import javax.servlet.annotation.WebListener;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@WebListener
public class AppListener implements ServletContextListener {

    @Override
    public void contextInitialized(ServletContextEvent sce) {

        Map<String, String> users = new HashMap<>();
        users.put("user1", "user1");
        users.put("user2", "user2");
        users.put("admin", "admin");

        List<Product> products = List.of(
            new Product(1L, "Banana", "Banana123", 50.0),
            new Product(2L, "Potato", "Potato Bel", 80.0),
            new Product(3L, "Apple", "Apple 43", 100.0)
        );
        sce.getServletContext().setAttribute("products", products);
        sce.getServletContext().setAttribute("users", users);
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {
    }
}
