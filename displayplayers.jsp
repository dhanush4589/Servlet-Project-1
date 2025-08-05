<%@page import="com.dcl.pms.model.Player"%>
<%@page import="java.util.List"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

	<%List<Player> players = (List)request.getAttribute("playerList"); %>
	
	<table border="">
		<tr>
			<th>Id</th>
			<th>Title</th>
			<th>Age</th>
			<th>Salary</th>
			<th>Team</th>
			<th>Nationality</th>
			<th>Update</th>
			<th>Delete</th>
		</tr>
		
		<%for(Player player :players){ %> 
		<tr>
			<td><%= player.getId() %></td>
			<td><%= player.getTitle() %></td>
			<td><%= player.getAge() %></td>
			<td><%= player.getSalary() %></td>
			<td><%= player.getTeam() %></td>
			<td><%= player.getNationality() %></td>
			
			<td><a href="find-by-id?playerId=<%= player.getId() %>">UPDATE</a></td>
			
			<td><a href="delete-by-id?playerId=<%= player.getId() %>">DELETE</a></td>
		</tr>
		<%} %>  
			
		
	</table>
	
	<h2><a href="index.jsp">Go Back To Dashboard</a></h2>
	
</body>
</html>