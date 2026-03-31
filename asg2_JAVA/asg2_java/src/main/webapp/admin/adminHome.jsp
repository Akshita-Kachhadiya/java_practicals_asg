<%-- 
    Document   : home
    Created on : 04-Feb-2026, 8:22:16 am
    Author     : root
--%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>Admin Dashboard</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            margin: 0;
            padding: 0;
            background-color: #f4f4f4;
        }
        header {
            background-color: #333;
            color: white;
            padding: 10px 0;
            text-align: center;
        }
        .navbar {
            display: flex;
            justify-content: center;
            background-color: #444;
        }
        .navbar a {
            padding: 14px 20px;
            text-decoration: none;
            color: white;
            text-align: center;
        }
        .navbar a:hover {
            background-color: #ddd;
            color: black;
        }
        .container {
            max-width: 1200px;
            margin: 20px auto;
            padding: 0 20px;
        }
        .admin-actions {
            display: flex;
            justify-content: space-around;
            margin: 20px 0;
        }
        .action-card {
            background-color: #fff;
            padding: 20px;
            width: 30%;
            border-radius: 8px;
            box-shadow: 0 4px 8px rgba(0, 0, 0, 0.1);
            text-align: center;
        }
        .action-card a {
            text-decoration: none;
            background-color: #28a745;
            color: white;
            padding: 10px 20px;
            border-radius: 5px;
            font-weight: bold;
        }
        .action-card a:hover {
            background-color: #218838;
        }
    </style>
</head>
<body>
<header>
    <h1>Admin Dashboard</h1>
</header>

<div class="navbar">
    <a href="/asg2_java/admin/adminHome">Dashboard</a>
    <a href="/asg2_java/logoutServlet">Logout</a>
</div>

<div class="container">
    <div class="admin-actions">
        <div class="action-card">
            <h3>Add New Product</h3>
            <a href="/asg2_java/ProductServlet">Add Product</a>
        </div>
        <div class="action-card">
            <h3>Add New Category</h3>
            <a href="/asg2_java/categoryServlet">Add Category</a>
        </div>
    </div>
</div>
</body>
</html>

