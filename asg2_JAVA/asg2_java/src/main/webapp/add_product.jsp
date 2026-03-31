<%-- 
    Document   : add_product
    Created on : 10-Feb-2026, 11:02:53 am
    Author     : root
--%>

<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Add Product</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            margin: 0;
            padding: 0;
        }
        .container {
            max-width: 600px;
            margin: 40px auto;
            padding: 20px;
            background-color: #fff;
            box-shadow: 0 4px 8px rgba(0, 0, 0, 0.1);
        }
        h2 {
            text-align: center;
        }
        label {
            display: block;
            margin: 10px 0 5px;
        }
        input[type="text"], input[type="number"], input[type="file"] {
            width: 100%;
            padding: 8px;
            margin: 5px 0 15px 0;
            border-radius: 5px;
            border: 1px solid #ccc;
        }
        input[type="submit"] {
            background-color: #28a745;
            color: white;
            padding: 10px;
            border: none;
            width: 100%;
            border-radius: 5px;
            cursor: pointer;
        }
        input[type="submit"]:hover {
            background-color: #218838;
        }
    </style>
</head>
<body>
<div class="container">
    <h2>Add New Product</h2>
    <form action="AddProductServlet" method="post" enctype="multipart/form-data">
        <label for="product_name">Product Name:</label>
        <input type="text" id="product_name" name="product_name" required>

        <label for="category_id">Category ID:</label>
        <input type="number" id="category_id" name="category_id" required>

        <label for="price">Price:</label>
        <input type="number" id="price" name="price" required>

        <label for="stock">Stock Quantity:</label>
        <input type="number" id="stock" name="stock" required>

        <label for="image">Product Image:</label>
        <input type="file" id="image" name="image" required>

        <input type="submit" value="Add Product">
    </form>
</div>
</body>
</html>
