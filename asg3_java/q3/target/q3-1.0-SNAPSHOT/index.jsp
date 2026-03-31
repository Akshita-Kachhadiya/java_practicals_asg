<%-- 
    Document   : index
    Created on : 05-Mar-2026, 12:16:01 pm
    Author     : root
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.sql.*"%>

<%
    ResultSet cat = (ResultSet) request.getAttribute("Category");
    ResultSet prod = (ResultSet) request.getAttribute("Product");
%>


<!DOCTYPE html>
<html>
    <body>

        <h2>Add Category</h2>

        <form action="ProductServlet" method="post">

            <input type="hidden" name="action" value="addCategory">

            Category Name:

            <input type="text" name="category_name">

            <input type="submit" value="Add Category">

        </form>


        <hr>

        <h2>Add Product</h2>

        <form action="ProductServlet" method="post">

            <input type="hidden" name="action" value="addProduct">

            Product Name:

            <input type="text" name="product_name"><br>

            Price:

            <input type="text" name="price"><br>

            Stock:

            <input type="text" name="stock"><br>

            Category ID:

            <input type="text" name="category_id"><br>

            <input type="submit" value="Add Product">

        </form>


        <h2>Category List</h2>

        <table border="1">

            <tr>
                <th>ID</th>
                <th>Name</th>
            </tr>

            <%
                if (cat != null) {
                    while (cat.next()) {
            %>

            <tr>
                <td><%=cat.getInt("category_id")%></td>
                <td><%=cat.getString("category_name")%></td>
            </tr>

            <%
                    }
                }
            %>

        </table>


        <h2>Product List</h2>
        

        <table border="1">

            <tr>
                <th>ID</th>
                <th>Name</th>
                <th>Price</th>
                <th>Stock</th>
                <th>Category</th>
            </tr>

            <%
                if (prod != null) {
                    while (prod.next()) {
            %>

            <tr>
                <td><%=prod.getInt("product_id")%></td>
                <td><%=prod.getString("product_name")%></td>
                <td><%=prod.getDouble("price")%></td>
                <td><%=prod.getInt("stock")%></td>
                <td><%=prod.getInt("category_id")%></td>
            </tr>

            <%
                    }
                }
            %>

        </table>
    </body>
</html>