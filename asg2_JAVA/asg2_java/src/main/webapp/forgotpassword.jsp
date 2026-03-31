<%-- 
    Document   : forgotpassword
    Created on : 29-Jan-2026, 11:28:17 am
    Author     : root
--%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Forgot Password</title>
    <style>
        body {
            font-family: Arial, Helvetica, sans-serif;
            /*background: linear-gradient(135deg, #667eea, #764ba2);*/
            height: 100vh;
            margin: 0;
            display: flex;
            justify-content: center;
            align-items: center;
        }
        .box {
            width: 360px;
            background: #ffffff;
            padding: 25px;
            border-radius: 10px;
            box-shadow: 0 10px 25px rgba(0,0,0,0.2);
        }
        h2 { text-align: center; color: #333; }
        input[type="text"] { width: 100%; padding: 10px; margin: 10px 0; border-radius: 5px; border: 1px solid #ccc; }
        input[type="submit"] { width: 100%; padding: 10px; background: #667eea; color: white; border: none; border-radius: 5px; cursor: pointer; }
        input[type="submit"]:hover { background: #5a67d8; }
        .error { color: red; text-align: center; }
        .success { color: green; text-align: center; }
        p { text-align: center; margin-top: 15px; }
        p a { color: #667eea; text-decoration: none; font-weight: bold; }
        p a:hover { text-decoration: underline; }
    </style>
</head>
<body>
    <div class="box">
        <h2>Forgot Password</h2>
        <form action="ForgotPasswordServlet" method="post">
            Enter your Login ID:
            <input type="text" name="login_id" required>
            
            <div class="error">
                <%= request.getParameter("error") != null ? request.getParameter("error") : "" %>
            </div>
            <div class="success">
                <%= request.getParameter("msg") != null ? request.getParameter("msg") : "" %>
            </div>
            
            <input type="submit" value="Submit">
        </form>
        <p><a href="login.jsp">Back to Login</a></p>
    </div>
</body>
</html>

