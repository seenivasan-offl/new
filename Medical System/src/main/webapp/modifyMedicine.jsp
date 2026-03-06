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
<title>Modify Medicine</title>
<link rel="stylesheet" href="./css/Style.css">

</head>

<body>

<div class="form-container">
<h2>Modify Medicine</h2>
<%
String error = (String) request.getAttribute("errorMsg");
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

<form action="modifyMedicine" method="post">

Medicine ID :
<input type="text" name="medId"/><br><br>

Medicine Name :
<input type="text" name="medName"/><br><br>

Medicine Type :
<select name="medType">
<option value="Tablet">Tablet</option>
<option value="Capsule">Capsule</option>
<option value="Syrup">Syrup</option>
<option value="Injection">Injection</option>
</select>
<br><br>

Dosage (mg/ml) :
<input type="text" name="dosage"/><br><br>

Price :
<input type="text" name="price"/><br><br>

Quantity :
<input type="text" name="quantity"/><br><br>

Manufacturer :
<input type="text" name="manufacturer"/><br><br>

Expiry Date :
<input type="date" name="expiryDate"/><br><br>

Description :
<textarea name="description"></textarea>
<br><br>

<input type="submit" value="Modify Medicine"/>

</form>

<br>

<button onclick="location.href='home.jsp'">Back</button>

</div>
</body>
</html>