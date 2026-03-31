/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package com.mycompany.asg2_java.servlet;

import com.mycompany.asg2_java.connection.DbConnection;
import jakarta.annotation.Resource;
import jakarta.servlet.RequestDispatcher;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import javax.sql.DataSource;
import model.Category;

/**
 *
 * @author root
 */
public class CategoryServlet extends HttpServlet {

    @Resource(lookup = "dbconnect")
    private DataSource datasource;

    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            /* TODO output your page here. You may use following sample code. */
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet categoryServlet</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet categoryServlet at " + request.getContextPath() + "</h1>");
            out.println("</body>");
            out.println("</html>");
        }
    }

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        // DELETE
        if ("delete".equals(req.getParameter("action"))) {
            try (Connection con = datasource.getConnection()) {
                PreparedStatement ps = con.prepareStatement(
                        "DELETE FROM category_master WHERE category_id=?"
                );
                ps.setInt(1, Integer.parseInt(req.getParameter("id")));
                ps.executeUpdate();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        // FETCH categories
        List<Category> list = new ArrayList<>();

        try (Connection con = datasource.getConnection()) {

            PreparedStatement ps = con.prepareStatement(
                    "SELECT category_id, category_name, parent_category_id FROM category_master"
            );
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Category obj = new Category();
                obj.category_id = rs.getInt("category_id");
                obj.category_name = rs.getString("category_name");
                obj.parent_category_id = rs.getInt("parent_category_id");
                list.add(obj);
            }

            System.out.println("CATEGORY LIST SIZE = " + list.size());

            req.setAttribute("categories",list);

            req.getRequestDispatcher("/admin/category.jsp").forward(req, res);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        String id = req.getParameter("id");
        String name = req.getParameter("name");
        String parent = req.getParameter("parent");

        try {
            Connection con = DbConnection.getConnection();

            if (id == null || id.isEmpty()) {
                PreparedStatement ps = con.prepareStatement(
                        "INSERT INTO category_master(category_name,parent_category_id) VALUES(?,?)"
                );
                ps.setString(1, name);
                ps.setInt(2, Integer.parseInt(parent));
                ps.executeUpdate();
            } else {
                PreparedStatement ps = con.prepareStatement(
                        "UPDATE category_master SET category_name=?, parent_category_id=? WHERE category_id=?"
                );
                ps.setString(1, name);
                ps.setInt(2, Integer.parseInt(parent));
                ps.setInt(3, Integer.parseInt(id));
                ps.executeUpdate();
            }

            res.sendRedirect("/asg2_java/categoryServlet");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
