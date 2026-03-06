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
<title>Add Medicine</title>
<link rel="stylesheet" href="./css/Style.css">
</head>

<body>

<div class="form-container">

<h2>Add Medicine</h2>

<%
String error = (String) request.getAttribute("error");
String success = (String) request.getAttribute("success");

if(error != null){
%>
<p style="color:red;"><%=error%></p>
<%
}

if(success != null){
%>
<p style="color:green;"><%=success%></p>
<%
}
%>

<form action="addMedicine" method="post">

Medicine Name :
<input type="text" name="medName" required/><br><br>

Medicine Type :
<select name="medType">
<option value="Tablet">Tablet</option>
<option value="Syrup">Syrup</option>
<option value="Injection">Injection</option>
<option value="Capsule">Capsule</option>
</select><br><br>

Dosage (mg/ml) :
<input type="text" name="dosage" required/><br><br>

Price :
<input type="number" name="price" min="1" required/><br><br>

Quantity :
<input type="number" name="quantity" min="1" required/><br><br>

Manufacturer :
<input type="text" name="manufacturer" required/><br><br>

Expiry Date :
<input type="date" name="expiryDate" required/><br><br>

Description :
<textarea name="description"></textarea><br><br>

<input type="submit" value="Add Medicine">

</form>

<br>

<button class="back-btn" onclick="location.href='home.jsp'">Back</button>

</div>

</body>
</html>