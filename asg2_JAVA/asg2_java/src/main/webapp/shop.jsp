<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="en">
    <head>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <title>Fashion Store - Shop</title>
        <style>
            body {
                font-family: Arial, sans-serif;
                background-color: #f4f4f4;
                margin: 0;
                padding: 0;
            }
            header {
                background-color: #333;
                color: #fff;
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
                display: flex;
                flex-wrap: wrap;
                justify-content: space-between;
            }
            .product-card {
                width: 30%;
                background-color: #fff;
                margin: 15px 0;
                box-shadow: 0 4px 8px rgba(0, 0, 0, 0.1);
                border-radius: 8px;
                overflow: hidden;
                text-align: center;
                padding: 10px;
            }
            .product-card img {
                width: 100%;
                height: auto;
            }
            .product-card h3 {
                font-size: 18px;
                color: #333;
            }
            .product-card p {
                color: #777;
                margin: 5px 0;
            }
            .product-card .price {
                font-size: 20px;
                font-weight: bold;
                color: #E91E63;
            }
            .product-card button {
                background-color: #28a745;
                color: white;
                border: none;
                padding: 10px;
                cursor: pointer;
                width: 100%;
                border-radius: 5px;
            }
            .product-card button:hover {
                background-color: #218838;
            }
            .cart {
                background-color: #fff;
                padding: 20px;
                box-shadow: 0 4px 8px rgba(0, 0, 0, 0.1);
                margin-top: 30px;
            }
            .cart h2 {
                margin-top: 0;
            }
            .footer {
                background-color: #333;
                color: #fff;
                text-align: center;
                padding: 10px 0;
                margin-top: 40px;
            }
            .product-card .disc{
                color:blueviolet;
            }
        </style>
    </head>
    <body>

        <header>
            <h1>Welcome to the Fashion Store!</h1>
            <p>Shop for the latest trends in fashion</p>
        </header>

        <div class="navbar">
            <a href="logoutServlet">Logout</a>
            <a href="cart.jsp">Cart</a>
        </div>

        <div class="container">
            <!-- Assuming 'products' is a list of products stored as a request attribute or passed to the JSP -->
            <c:forEach var="product" items="${products}">
                <div class="product-card">
                    <img src="${product.image}" alt="${product.product_name}">
                    <h3>${product.product_name}</h3>
                    <p class="price">${product.price} RS</p>
                    <td class="disc">${product.discount}%</td>

                    <form action="AddToCartServlet" method="post">
                        <input type="hidden" name="product_id" value="${product.product_id}">
                        <button type="submit">Add to Cart</button>
                    </form>
                </div>
            </c:forEach>
        </div>

        <div class="cart">
            <h2>Your Shopping Cart</h2>
            <!-- Cart details can be displayed here -->
            <c:if test="${not empty cart}">
                <table>
                    <tr>
                        <th>Product</th>
                        <th>Price</th>
                        <th>Quantity</th>
                        <th>Action</th>
                    </tr>
                    <c:forEach var="item" items="${cart}">
                        <tr>
                            <td>${item.productName}</td>
                            <td>${item.price}</td>
                            <td>${item.quantity}</td>
                            <td>
                                <form action="removeFromCartServlet" method="post">
                                    <input type="hidden" name="product_id" value="${item.productId}">
                                    <button type="submit">Remove</button>
                                </form>
                            </td>
                        </tr>
                    </c:forEach>
                </table>
                <h3>Total: ${cartTotal} USD</h3>
                <form action="CheckoutServlet" method="post">
                    Payment:
                    <select name="payment_mode">
                        <option value="COD">Cash on Delivery</option>
                        <option value="Online">Online</option>
                    </select>
                    <button type="submit">Proceed to Checkout</button>
                </form>
            </c:if>
            <c:if test="${empty cart}">
                <p>Your cart is empty.</p>
            </c:if>
        </div>

        <footer class="footer">
            <p>&copy; 2026 Fashion Store. All rights reserved.</p>
        </footer>

    </body>
</html>
