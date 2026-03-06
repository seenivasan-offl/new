<%@ page session="true" %>


<html>
<head>
<title>Home</title>
<link rel="stylesheet" href="./css/Style.css">
</head>

<body>
<div class="form-container">
<div style="text-align:center;">
<h2>Medical System</h2>
</div>

<%
String user = (String) session.getAttribute("userId");

if(user == null){
    response.sendRedirect("login.jsp");
}
%>

<div style="text-align:center;">
Welcome :
<b><%=user%></b>
</div>

<br><br>

<div style="text-align:center;">
    <a href="addMedicine.jsp">Add Medicine</a>
</div>

<br><br>

<div style="text-align:center;">
<a href="modifyMedicine.jsp">Modify Medicine</a>
</div>

<br><br>

<div style="text-align:center;">
<a href="deleteMedicine.jsp">Delete Medicine</a>
</div>

<br><br>

<div style="text-align:center;">
<a href="verifyMedicine.jsp">Verify Medicine</a>
</div>

<br><br>

<div style="text-align:center;">
<a href="inquiry">Inquiry</a>
</div>

<br><br>

<div style="text-align:center;">
<a href="logout.jsp">Logout</a>
</div>

</div>
</body>
</html>


