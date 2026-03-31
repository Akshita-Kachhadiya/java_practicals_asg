package com.mycompany.asg2_java.servlet;

import jakarta.annotation.Resource;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.*;
import java.util.*;
import javax.sql.DataSource;
import model.CartItem;

public class CheckoutServlet extends HttpServlet {

    @Resource(lookup = "dbconnect")
    private DataSource datasource;

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("cart") == null) {
            response.sendRedirect("shopServlet");
            return;
        }

        List<CartItem> cart = (List<CartItem>) session.getAttribute("cart");
        float totalAmount = (float) session.getAttribute("cartTotal");

        // Optional: get user info
        String sessionId = session.getId();
        String paymentMode = request.getParameter("payment_mode"); // COD / Online
        if (paymentMode == null) paymentMode = "COD";

        try (Connection con = datasource.getConnection()) {

            con.setAutoCommit(false);

            // 1. Insert into order_master
            String masterSql = "INSERT INTO order_master "
                    + "(order_datetime, order_status, payment_mode, session_id, tax, total_amount) "
                    + "VALUES (NOW(), ?, ?, ?, ?, ?)";

            PreparedStatement psMaster = con.prepareStatement(masterSql, Statement.RETURN_GENERATED_KEYS);

            float tax = totalAmount * 0.05f; // 5% tax
            float finalTotal = totalAmount + tax;

            psMaster.setString(1, "Placed");
            psMaster.setString(2, paymentMode);
            psMaster.setString(3, sessionId);
            psMaster.setFloat(4, tax);
            psMaster.setFloat(5, finalTotal);

            psMaster.executeUpdate();

            // Get generated order_id
            ResultSet rs = psMaster.getGeneratedKeys();
            int orderId = 0;
            if (rs.next()) {
                orderId = rs.getInt(1);
            }

            // 2. Insert into order_details
            String detailSql = "INSERT INTO order_details "
                    + "(order_id, product_id, product_price, discount, qty) "
                    + "VALUES (?, ?, ?, ?, ?)";

            PreparedStatement psDetail = con.prepareStatement(detailSql);

            for (CartItem item : cart) {
                psDetail.setInt(1, orderId);
                psDetail.setInt(2, item.getProductId());
                psDetail.setFloat(3, item.getPrice());
                psDetail.setFloat(4, 0); // discount already applied
                psDetail.setInt(5, item.getQuantity());
                psDetail.addBatch();
            }

            psDetail.executeBatch();

            con.commit();

            // 3. Clear cart
            session.removeAttribute("cart");
            session.removeAttribute("cartTotal");

            // 4. Redirect success
            response.sendRedirect("orderSuccess.jsp?orderId=" + orderId);

        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("shopServlet");
        }
    }
}