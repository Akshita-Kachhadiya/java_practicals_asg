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

        <h3>Category Master</h3>

        <form method="post" action="categoryServlet">
            <input type="text" name="name" placeholder="Category Name" required>
            <select name="parent" required>
                <option value="">-- Select Parent Category --</option>

                <%
                    List<Category> list = (List<Category>) request.getAttribute("categories");
                    if (list != null) {
                        for (Category c : list) {
                %>
                <option value="<%= c.category_id%>">
                    <%= c.category_name%>
                </option>
                <%
                        }
                    }
                %>
            </select>

            <button>Add</button>
        </form><br><br>

        <table border="1">
            <tr>
                <th>ID</th>
                <th>Name</th>
                <th>Parent Category</th>
            </tr>

            <%
//                List<Category> list = (List<Category>) request.getAttribute("categories");
                for (Category c : list) {
            %>
            <tr>
                <td><%= c.category_id%></td>
                <td><%= c.category_name%></td>
                <td><%= c.parent_category_id%></td>
            </tr>
            <% }%>

        </table>

        <a href="dashboard.jsp">Back</a>

    </body>
</html>

