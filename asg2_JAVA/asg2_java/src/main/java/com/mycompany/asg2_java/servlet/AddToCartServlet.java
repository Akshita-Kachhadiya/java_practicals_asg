package com.mycompany.asg2_java.servlet;

import jakarta.annotation.Resource;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.*;
import java.util.*;
import javax.sql.DataSource;
import model.CartItem;

public class AddToCartServlet extends HttpServlet {

    @Resource(lookup = "dbconnect")
    private DataSource datasource;

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int productId = Integer.parseInt(request.getParameter("product_id"));

        HttpSession session = request.getSession();

        // Get cart from session
        List<CartItem> cart = (List<CartItem>) session.getAttribute("cart");

        if (cart == null) {
            cart = new ArrayList<>();
        }

        boolean found = false;

        // If product already exists, increase quantity
        for (CartItem item : cart) {
            if (item.getProductId() == productId) {
                item.setQuantity(item.getQuantity() + 1);
                found = true;
                break;
            }
        }

        // If product not in cart, fetch from DB and add
        if (!found) {
            try (Connection con = datasource.getConnection()) {

                String sql = "SELECT product_name, price, discount FROM product_master WHERE product_id=?";
                PreparedStatement ps = con.prepareStatement(sql);
                ps.setInt(1, productId);
                ResultSet rs = ps.executeQuery();

                if (rs.next()) {
                    String name = rs.getString("product_name");
                    float price = rs.getFloat("price");
                    float discount = rs.getFloat("discount");

                    float finalPrice = price - (price * discount / 100);

                    CartItem item = new CartItem(productId, name, finalPrice, 1);
                    cart.add(item);
                }

            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        // Save cart in session
        session.setAttribute("cart", cart);

        // Calculate total
        float total = 0;
        for (CartItem item : cart) {
            total += item.getPrice() * item.getQuantity();
        }

        session.setAttribute("cartTotal", total);

        // Redirect back to shop
        response.sendRedirect("shopServlet");
    }
}