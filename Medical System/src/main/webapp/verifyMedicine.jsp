<%@ page session="true" %>

<html>
<head>
<title>Verify Medicine</title>
</head>

<body>

<h2>Verify Medicine</h2>

<%
String error =
(String) request.getAttribute("errorMsg");

if(error != null){
%>

<p style="color:red;"><%=error%></p>

<%
}
%>

<form action="verifyMedicine" method="post">

Medicine ID :
<input type="text" name="medId"/><br><br>

<input type="submit" value="Verify"/>

</form>

</body>
</html>