package com.mycompany.asg2_java.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;
import model.CartItem;

public class removeFromCartServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int productId = Integer.parseInt(request.getParameter("product_id"));

        HttpSession session = request.getSession(false);

        if (session != null) {
            List<CartItem> cart = (List<CartItem>) session.getAttribute("cart");

            if (cart != null) {

                // Remove item from cart
                cart.removeIf(item -> item.getProductId() == productId);

                // Recalculate total
                float total = 0;
                for (CartItem item : cart) {
                    total += item.getPrice() * item.getQuantity();
                }

                session.setAttribute("cart", cart);
                session.setAttribute("cartTotal", total);
            }
        }

        // Redirect back to shop page
        response.sendRedirect("shopServlet");
    }
}