<%@page import="com.disha.model.ProcessedMaterial"%>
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
		List<ProcessedMaterial> processedMaterial = (List<ProcessedMaterial>) request.getAttribute("processedMaterialList");
	%>
	<table>
		<tr>
			<th>Processed Material ID</th>
			<th>Processed Material Name</th>
			<th>Processed Material Quantity</th>
			<th>Processed Material Unit</th>
			<th>Processed Material Cost</th>
		</tr>

		<%
			for (ProcessedMaterial c : processedMaterial) {
		%>
		<tr>
			<td><%=c.getpId()%></td>
			<td><%=c.getpName()%></td>
			<td><%=c.getpQuantity()%></td>
			<td><%=c.getpUnit()%></td>
			<td><%=c.getpCPU()%></td>
			<td><a href="deleteProcessed?id=<%=c.getpId()%>">Delete</a></a>
		</tr>

		<%
			}
		%>
	</table>
</body>
</body>
</html>



</body>
</html>