/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package com.mycompany.asg2_java.servlet;

import jakarta.annotation.Resource;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import javax.sql.DataSource;
import model.Category;
import model.product;

/**
 *
 * @author root
 */
@MultipartConfig(
        fileSizeThreshold = 1024 * 1024,
        maxFileSize = 1024 * 1024 * 5
)
public class ProductServlet extends HttpServlet {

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
            out.println("<title>Servlet ProductServlet</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet ProductServlet at " + request.getContextPath() + "</h1>");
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
                        "DELETE FROM product_master WHERE product_id=?"
                );
                ps.setInt(1, Integer.parseInt(req.getParameter("id")));
                ps.executeUpdate();

            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        // FETCH PRODUCTS
        List<product> list = new ArrayList<>();
        List<Category> categoryList = new ArrayList<>();

        try (Connection con = datasource.getConnection()) {
            PreparedStatement ps1 = con.prepareStatement("SELECT * FROM product_master");
            ResultSet rs1 = ps1.executeQuery();

            while (rs1.next()) {
                product p = new product();
                p.product_id = rs1.getInt("product_id");
                p.product_name = rs1.getString("product_name");
                p.price = rs1.getFloat("price");
                p.unit = rs1.getString("unit");
                p.discount = rs1.getFloat("discount");
                p.image = rs1.getString("image");
                p.category_id = rs1.getInt("category_id");
                p.stock = rs1.getInt("stock");
                list.add(p);
            }

            // FETCH CATEGORIES
            PreparedStatement ps2 = con.prepareStatement("SELECT * FROM category_master");
            ResultSet rs2 = ps2.executeQuery();

            while (rs2.next()) {
                Category c = new Category();
                c.category_id = rs2.getInt("category_id");
                c.category_name = rs2.getString("category_name");
                categoryList.add(c);
            }

            req.setAttribute("products", list);
            req.setAttribute("categories", categoryList);
                            req.getRequestDispatcher("/admin/product.jsp").forward(req, res);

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
        String product_name = req.getParameter("product_name");
        String price = req.getParameter("price");
        String unit = req.getParameter("unit");
        String discount = req.getParameter("discount");
        String category_id = req.getParameter("category_id");
        String stock = req.getParameter("stock");
        // IMAGE UPLOAD
        Part part = req.getPart("image");
        String fileName = part.getSubmittedFileName();
        InputStream fileContent = part.getInputStream();
        File uploads = new File("/root/sem8_36/java/asg2_JAVA/asg2_java/src/main/webapp/images");
        File file = new File(uploads, fileName);

        try (FileOutputStream fos = new FileOutputStream(file)) {
            int read;
            byte[] buffer = new byte[1024];
            while ((read = fileContent.read(buffer)) != -1) {
                fos.write(buffer, 0, read);
            }
        }

        try {
            Connection con = datasource.getConnection();

            if (id == null || id.isEmpty()) {
                PreparedStatement ps = con.prepareStatement(
                        "INSERT INTO product_master(product_name,price,unit,discount,image,category_id,stock) VALUES(?,?,?,?,?,?,?)"
                );

                ps.setString(1, product_name);
                ps.setFloat(2, Float.parseFloat(price));
                ps.setString(3, unit);
                ps.setFloat(4, Float.parseFloat(discount));
                ps.setString(5, fileName);
                ps.setInt(6, Integer.parseInt(category_id));
                ps.setInt(7, Integer.parseInt(stock));

                ps.executeUpdate();

                res.sendRedirect("ProductServlet");
            } else {
                PreparedStatement ps = con.prepareStatement(
                        "UPDATE product_master SET product_name=?, price=?, unit=?,discount=?,image=?"
                        + ",category_id=?,stock=? WHERE product_id=?"
                );

                ps.setString(1, product_name);
                ps.setString(2, price);
                ps.setString(3, unit);
                ps.setString(4, discount);
                ps.setString(5, fileName);
                ps.setInt(6, Integer.parseInt(category_id));
                ps.setInt(7, Integer.parseInt(stock));
                ps.setInt(8, Integer.parseInt(id));

                ps.executeUpdate();
            }

            res.sendRedirect("/asg2_java/ProductServlet");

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
