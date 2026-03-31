<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Order Successful</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #f4f4f4;
            text-align: center;
            margin: 0;
            padding: 0;
        }

        .container {
            background: #fff;
            width: 400px;
            margin: 80px auto;
            padding: 30px;
            box-shadow: 0 4px 10px rgba(0,0,0,0.1);
            border-radius: 8px;
        }

        .success-icon {
            font-size: 60px;
            color: green;
        }

        h2 {
            color: #333;
        }

        .order-info {
            margin: 20px 0;
            font-size: 18px;
        }

        .btn {
            background-color: #28a745;
            color: white;
            padding: 12px 20px;
            text-decoration: none;
            border-radius: 5px;
            display: inline-block;
            margin-top: 15px;
        }

        .btn:hover {
            background-color: #218838;
        }
    </style>
</head>
<body>

<div class="container">
    <div class="success-icon">✔</div>

    <h2>Order Placed Successfully!</h2>

    <div class="order-info">
        <p><strong>Order ID:</strong> ${param.orderId}</p>
        <p>Thank you for shopping with us.</p>
    </div>

    <a href="shopServlet" class="btn">Continue Shopping</a>
</div>

</body>
</html>