<%@page import="model.product"%>
<%@page import="model.Category"%>
<%@ page import="java.util.*" %>
<!DOCTYPE html>
<html>
    <head>
        <title>Category</title>
        <link rel="stylesheet" href="../css/style.css">
    </head>
    <style>
        /* Basic reset */
        body {
            font-family: Arial, sans-serif;
            background-color: #f4f6f8;
            padding: 20px;
        }

        /* Page heading */
        h3 {
            margin-bottom: 15px;
            color: #333;
        }

        /* Form styling */
        form {
            background: #ffffff;
            padding: 45px;
            width: 400px;
            border: 1px solid #ddd;
        }

        form input {
            width: 100%;
            padding: 8px;
            margin-bottom: 10px;
            border: 1px solid #ccc;
        }

        form button {
            padding: 8px 15px;
            background-color: #333;
            color: #fff;
            border: none;
            cursor: pointer;
        }

        form button:hover {
            background-color: #555;
        }

        /* Table styling */
        table {
            border-collapse: collapse;
            margin-top: 20px;
            background: #fff;
        }

        table th {
            background-color: #333;
            color: white;
            padding: 8px;
        }

        table td {
            padding: 8px;
            border: 1px solid #ccc;
            text-align: center;
        }

        /* Back link */
        a {
            display: inline-block;
            margin-top: 15px;
            text-decoration: none;
            color: #333;
            font-weight: bold;
        }

        a:hover {
            text-decoration: underline;
        }

    </style>
    <body>

        <h2>Product Master</h2>

        <form method="post" action="ProductServlet" enctype="multipart/form-data">
            <input type="text" name="product_name" placeholder="Product Name" required>
            <input type="number" step="0.01" name="price" placeholder="Price" required>
            <input type="text" name="unit" placeholder="Unit" required>
            <input type="number" step="0.01" name="discount" placeholder="Discount" required>
            <input type="file" name="image" required>
            <select name="category_id" required>
                <option value="">-- Select Category --</option>

                <%
                    List<Category> clist = (List<Category>) request.getAttribute("categories");
                    if (clist != null) {
                        for (Category c : clist) {
                %>
                <option value="<%= c.category_id%>">
                    <%= c.category_name%>
                </option>
                <%
                        }
                    }
                %>
            </select>

            <input type="number" name="stock" placeholder="Stock" required>
            <button>Add Product</button>
        </form>

        <table>
            <tr>
                <th>ID</th>
                <th>Name</th>
                <th>Price</th>
                <th>Unit</th>
                <th>Discount</th>
                <th>Image</th>  
                <th>Category Id</th>
                <th>Stock</th>
                <th>Action</th>
            </tr>

            <%
                List<product> list = (List<product>) request.getAttribute("products");
                if (list != null) {
                    for (product p : list) {
            %>
            <tr>
                <td><%= p.product_id%></td>
                <td><%= p.product_name%></td>
                <td><%= p.price%></td>
                <td><%= p.unit%></td>
                <td><%= p.discount%></td>
                
                <td>
                    <img src="<%= request.getContextPath() %>/images/<%= p.image %>" width="60">
                </td>
                <td><%= p.category_id%></td>
                <td><%= p.stock%></td>
                <td>
                    <a href="/asg2_java/ProductServlet?action=delete&id=<%= p.product_id%>">Delete</a>
                </td>
            </tr>
            <%
                    }
                }
            %>

        </table>


        <a href="admin/adminHome.jsp">Back</a>

    </body>
</html>

