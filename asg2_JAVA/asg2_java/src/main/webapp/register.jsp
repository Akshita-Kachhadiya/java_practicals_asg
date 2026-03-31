<%-- 
    Document   : register
    Created on : 28-Jan-2026, 2:27:14 pm
    Author     : root
--%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="com.mycompany.asg2_java.utills.captchUtility"%>
<%
    String captcha = captchUtility.generateCaptcha();
    session.setAttribute("captcha", captcha);
%>

<!DOCTYPE html>
<html>
<head>
    <title>Register</title>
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
            width: 420px;
            background: #ffffff;
            padding: 25px 30px;
            border-radius: 10px;
            box-shadow: 0 10px 25px rgba(0,0,0,0.15);
        }

        h2 {
            text-align: center;
            margin-bottom: 20px;
            color: #333;
        }

        form {
            display: flex;
            flex-direction: column;
        }

        input[type="text"],
        input[type="email"],
        input[type="password"] {
            padding: 10px;
            margin: 6px 0 14px;
            border: 1px solid #ccc;
            border-radius: 5px;
            font-size: 14px;
        }

        input[type="text"]:focus,
        input[type="email"]:focus,
        input[type="password"]:focus {
            outline: none;
            border-color: #6c63ff;
            box-shadow: 0 0 5px rgba(108,99,255,0.3);
        }

        .captcha {
            font-weight: bold;
            letter-spacing: 3px;
            text-align: center;
            background: #f2f2f2;
            padding: 10px;
            margin-bottom: 10px;
            border-radius: 5px;
            font-size: 18px;
            margin-top:5px; 
        }

        .error {
            color: red;
            font-size: 13px;
            text-align: center;
            margin-bottom: 10px;
        }

        input[type="submit"] {
            background: #6c63ff;
            color: #fff;
            border: none;
            padding: 12px;
            border-radius: 5px;
            font-size: 16px;
            cursor: pointer;
            transition: background 0.3s ease;
        }

        input[type="submit"]:hover {
            background: #5548d9;
        }

        p {
            text-align: center;
            margin-top: 15px;
        }

        a {
            text-decoration: none;
            color: #6c63ff;
            font-weight: bold;
        }

        a:hover {
            text-decoration: underline;
        }
    </style>
</head>

<body>
<div class="box">
<h2>User Registration</h2>

<form action="RegisterServlet" method="post">
    Username <input type="text" name="username" required>
    Email <input type="email" name="email" required>
    Login ID <input type="text" name="login_id" required>
    Password <input type="password" name="password" required>
    Question <input type="text" name="question" required>
    Answer <input type="text" name="answer" required>

    Captcha
    <div class="captcha"><%= captcha %></div>
    Enter Captcha <input type="text" name="captcha_input" required>

    <div class="error">
        <%= request.getParameter("error") != null ? request.getParameter("error") : "" %>
    </div>

    <input type="submit" value="Register">
</form>

<p><a href="login.jsp">Already user? Login</a></p>
</div>
</body>
</html>
