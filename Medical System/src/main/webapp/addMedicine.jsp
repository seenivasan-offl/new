<%@ page session="true" %>

<html>
<head>
<title>Add Medicine</title>
</head>

<body>

<h2>Add Medicine</h2>

<form action="addMedicine" method="post">

Medicine Name :
<input type="text" name="medName"/><br><br>

Medicine Type :
<select name="medType">
<option value="Tablet">Tablet</option>
<option value="Syrup">Syrup</option>
<option value="Injection">Injection</option>
<option value="Capsule">Capsule</option>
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
<textarea name="description"></textarea><br><br>

<input type="submit" value="Add Medicine"/>

</form>

</body>
</html>