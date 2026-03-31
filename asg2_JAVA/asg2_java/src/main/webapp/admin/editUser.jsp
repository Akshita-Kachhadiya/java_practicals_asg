<%-- 
    Document   : editUser
    Created on : 04-Feb-2026, 8:37:26 am
    Author     : root
--%>

<%@ page session="true" %>

<%
String username = (String) session.getAttribute("username");
String email = (String) session.getAttribute("email");
String phone = (String) session.getAttribute("phone");
%>

<h3>Edit Profile</h3>

<form action="../UpdateUserServlet" method="post">

Username:
<input type="text" name="username" value="<%= username %>"><br><br>

Email:
<input type="text" name="email" value="<%= email %>"><br><br>

Phone:
<input type="text" name="phone" value="<%= phone %>"><br><br>

<input type="submit" value="Update">

</form>

