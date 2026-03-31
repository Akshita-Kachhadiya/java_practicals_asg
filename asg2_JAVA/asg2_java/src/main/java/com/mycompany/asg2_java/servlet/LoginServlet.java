/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package com.mycompany.asg2_java.servlet;

import javax.sql.DataSource;
import jakarta.annotation.Resource;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
//import com.mycompany.asg2_java.connection.DbConnection;

/**
 *
 * @author root
 */
public class LoginServlet extends HttpServlet {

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
            out.println("<title>Servlet LoginServlet</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet LoginServlet at " + request.getContextPath() + "</h1>");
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
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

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
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
      
        String loginId = request.getParameter("login_id");
        String password = request.getParameter("password");

        // Check if the credentials match admin credentials
        if (loginId.equals("admin@gmail.com") && password.equals("admin")) {
            HttpSession session = request.getSession();
            session.setAttribute("user", "admin");
            response.sendRedirect("admin/adminHome.jsp");
            return;
        }

        // For normal users, check the database
        try (Connection con = datasource.getConnection()) {
            String sql = "Select login_id,password from user_master where login_id=? and password=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, request.getParameter("login_id"));
            ps.setString(2, request.getParameter("password"));

            ResultSet res = ps.executeQuery();
            if (res.next()) {
                HttpSession session = request.getSession();
                session.setAttribute("user", res.getString("login_id"));
                if (request.getParameter("remember") != null) {
                    Cookie c = new Cookie("login_id", res.getString("login_id"));
                    c.setMaxAge(7 * 24 * 60 * 60);
                    response.addCookie(c);
                }

                response.sendRedirect("shopServlet");

            } else {
                response.sendRedirect("login.jsp?error=Invalid Credentials");
            }
        } catch (SQLException ex) {
            Logger.getLogger(LoginServlet.class.getName()).log(Level.SEVERE, null, ex);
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
