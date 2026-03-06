<%@ page import="java.util.List" %>
<%@ page import="com.medical.dto.MedicineDTO" %>

<%
String user = (String) session.getAttribute("userId");

if(user == null){
response.sendRedirect("login.jsp");
return;
}
%>

<html>
<head>
<title>Medicine Inquiry</title>

<style>

body{
background-color:#f2f2f2;
font-family:Arial;
}

.error-box{
max-width:300px;
word-wrap:break-word;
word-break:break-all;
white-space:normal;
}

.container{
width:85%;
margin:auto;
margin-top:40px;
padding:30px;
border-radius:10px;
background-color:white;
box-shadow:0px 0px 12px rgba(0,0,0,0.2);
}

table{
width:100%;
border-collapse:collapse;
}

th,td{
border:1px solid black;
padding:8px;
text-align:center;
}

th{
background-color:#e6e6e6;
}

button{
padding:8px 15px;
cursor:pointer;
margin:3px;
}

</style>

</head>

<body>

<div class="container">

<h2 style="text-align:center;">Medicine Details</h2>

<table>

<tr>
<th>ID</th>
<th>Name</th>
<th>Type</th>
<th>Dosage</th>
<th>Price</th>
<th>Quantity</th>
<th>Manufacturer</th>
<th>Expiry Date</th>
<th>Description</th>
<th>Created By</th>
<th>Status</th>
</tr>

<tbody id="medicineTable">

<%

List<MedicineDTO> list =
(List<MedicineDTO>) request.getAttribute("medicineList");

if(list != null && !list.isEmpty()){

for(MedicineDTO dto : list){

%>

<tr class="medicineRow">

<td><%=dto.getMedId()%></td>

<td><%=dto.getMedName()%></td>

<td><%=dto.getMedType()%></td>

<td><%=dto.getDosage()%></td>

<td><%=dto.getPrice()%></td>

<td><%=dto.getQuantity()%></td>

<td><%=dto.getManufacturer()%></td>

<td>
<%= dto.getExpiryDate()==null ? "" :
dto.getExpiryDate().toString().substring(0,10) %>
</td>

<td title="<%=dto.getDescription()%>">
<%= dto.getDescription()==null ? "" :
dto.getDescription().substring(0,
Math.min(20,dto.getDescription().length())) %>...
</td>

<td><%=dto.getCreatedBy()%></td>

<td>

<%
String status = dto.getStatus();

if("P".equals(status)){
%>
Pending
<%
}else if("V".equals(status)){
%>
Verified
<%
}else{
%>
Deleted
<%
}
%>

</td>

</tr>

<%
}

}else{
%>

<tr>
<td colspan="11">No Medicines Found</td>
</tr>

<%
}
%>

</tbody>

</table>

<br>

<div style="text-align:center;">

<button onclick="prevPage()">Previous</button>
<button onclick="nextPage()">Next</button>

</div>

<br>

<div style="text-align:center;">

<button onclick="location.href='home.jsp'">
Back
</button>

</div>

</div>

<script>

let pageSize = 10;
let currentPage = 1;

function showPage(page){

let rows = document.querySelectorAll(".medicineRow");

let start = (page-1) * pageSize;
let end = start + pageSize;

for(let i=0;i<rows.length;i++){

if(i>=start && i<end){
rows[i].style.display="";
}else{
rows[i].style.display="none";
}

}

currentPage = page;

}

function nextPage(){

let rows = document.querySelectorAll(".medicineRow");

if((currentPage*pageSize) < rows.length){
showPage(currentPage+1);
}

}

function prevPage(){

if(currentPage>1){
showPage(currentPage-1);
}

}

window.onload=function(){
showPage(1);
}

</script>

</body>
</html>