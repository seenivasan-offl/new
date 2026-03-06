<%@ page session="true" %>

<%
String user = (String) session.getAttribute("userId");

if(user == null){
    response.sendRedirect("login.jsp");
    return;
}
%>
<html>
<head>
<title>Verify Medicine</title>
<link rel="stylesheet" href="./css/Style.css">
</head>

<body>

<div class="form-container">
<h2>Verify Medicine</h2>

<%
String error =
(String) request.getAttribute("errorMsg");
String message = (String) request.getAttribute("successMsg");

if(error != null){
%>
<p style="color:red;"><%= error %></p>
<%
}

if(message != null){
%>
<p style="color:green;"><%= message %></p>
<%
}
%>


<form action="verifyMedicine" method="post">

Medicine ID :
<input type="text" name="medId"/><br><br>

<input type="submit" value="Verify"/>

</form>


<br>

<button onclick="location.href='home.jsp'">Back</button>
</div>
</body>
</html>