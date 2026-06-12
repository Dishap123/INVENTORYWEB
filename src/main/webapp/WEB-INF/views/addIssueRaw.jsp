<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Insert title here</title>
</head>
<body>

	<%
	int rId = Integer.parseInt(request.getParameter("id"));
	String rName = request.getParameter("name");
	%>
	
	<form action="addIssueRawMaterial" method="post">
<input type = "text" name ="rId" value ="<%=rId%>">
<input type = "text" name ="rName" value ="<%=rName%>">
<input type = "text" name ="iId" placeholder ="Enter Issue Raw Material ID">
<input type = "text" name ="iName" placeholder ="Enter Issue Raw Material Name">
<input type = "text" name ="iQuantity" placeholder ="Enter Issue Raw Material Quantity">
<input type = "text" name ="iDate" placeholder ="Enter Issue Raw Material Date">
<input type = "text" name ="iTime" placeholder ="Enter Issue Raw Material Time">
<input type = "submit" value ="Submit">
</form>
</body>
</html>