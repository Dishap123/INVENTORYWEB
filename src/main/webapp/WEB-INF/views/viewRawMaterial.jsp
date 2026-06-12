<%@page import="com.disha.model.RawMaterial"%>
<%@page import="java.util.List"%>
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
<h1>view Account Page</h1>
	<%
		List<RawMaterial> rawMaterial = (List<RawMaterial>) request.getAttribute("rawMaterialList");
	%>
	<table>
		<tr>
			<th>Raw Material ID</th>
			<th>Raw Material Name</th>
			<th>Raw Material Quantity</th>
			<th>Raw Material Unit</th>
			<th>Raw Material Cost</th>
		</tr>

		<%
			for (RawMaterial c : rawMaterial) {
		%>
		<tr>
			<td><%=c.getrId()%></td>
			<td><%=c.getrName()%></td>
			<td><%=c.getrQuantity()%></td>
			<td><%=c.getrUnit()%></td>
			<td><%=c.getrCPU()%></td>
			<td><a href="deleteRaw?id=<%=c.getrId()%>">Delete</a></a>
		</tr>

		<%
			}
		%>
	</table>
</body>
</body>
</html>

