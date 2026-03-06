<html>
<head>
<title>LOGIN</title>
<link rel="stylesheet" href="./css/Style.css">
</head>
<body>

<div class="container">
<div style="text-align:center;">
<h2>Medical System Login</h2>
<%
String error = (String) request.getAttribute("errorMsg");

if(error != null){
%>
<p style="color:red; text-align:center;"><%= error %></p>
<%
}
%>
</div>

<form action="login" method="post">

<div style="text-align:center;">
User ID:
<input type="text" name="userId"><br><br>
</div>

<div style="text-align:center;">
Password:
<input type="password" name="password"><br><br>
</div>

<div style="text-align:center;">
<input type="submit" value="Login">
</div>

</form>
</div>
</body>
</html>
