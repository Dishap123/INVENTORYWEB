<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Insert title here</title>
</head>
<body>

<h2>Welcome to Dashboard</h2>

<%
	String email = (String) request.getAttribute("em");
%>

<a href="add">Add Raw Material</a>
<br>
<a href="view">View Raw Material</a>
<br>
<a href="process">add Processed Material</a>
<br>
<a href="viewprocess">View Processed Material</a>
<br>
<a href="update">Update Raw Material</a>
<br>
<a href="updateprocess">Update Processed Material</a>
<br>
<a href="issueRaw">add Issue Raw Material</a>
<br>



</body>
</html>

