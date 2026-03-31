<%-- 
    Document   : login
    Created on : 28-Jan-2026, 2:50:37 pm
    Author     : root
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>login-page</title>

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

            h2 {
                text-align: center;
                margin-bottom: 20px;
                color: #333;
            }

            input[type="text"],
            input[type="password"] {
                width: 100%;
                padding: 10px;
                margin: 8px 0 15px 0;
                border: 1px solid #ccc;
                border-radius: 5px;
                font-size: 14px;
            }

            input[type="checkbox"] {
                margin-right: 5px;
            }

            input[type="submit"] {
                width: 100%;
                padding: 10px;
                background: #667eea;
                border: none;
                color: white;
                font-size: 16px;
                border-radius: 5px;
                cursor: pointer;
                transition: background 0.3s;
            }

            input[type="submit"]:hover {
                background: #5a67d8;
            }

            .error {
                color: red;
                text-align: center;
                margin-bottom: 10px;
                font-size: 14px;
            }

            p {
                text-align: center;
                margin-top: 15px;
            }

            p a {
                text-decoration: none;
                color: #667eea;
                font-weight: bold;
            }

            p a:hover {
                text-decoration: underline;
            }
        </style>
    </head>

    <body>
        <div class="box">
            <h2>User Login</h2>

            <form action="LoginServlet" method="post">
                Login ID
                <%
                    String loginId = "";
                    if (request.getCookies() != null) {
                        for (Cookie c : request.getCookies()) {
                            if (c.getName().equals("login_id")) {
                                loginId = c.getValue();
                                break;
                            }
                        }
                    }
                %>

                <input type="text" name="login_id" value="<%= loginId%>" required>


                Password
                <input type="password" name="password" required>

                <label>
                    <input type="checkbox" name="remember"> Remember Me
                </label>

                <div class="error">
                    <%= request.getParameter("error") != null ? request.getParameter("error") : ""%>
                </div>

                <input type="submit" value="Login">
            </form>

            <p>
                <a href="register.jsp">Register Here</a> |
                <a href="forgotpassword.jsp">Forgot Password?</a>
            </p>
        </div>
    </body>
</html>
