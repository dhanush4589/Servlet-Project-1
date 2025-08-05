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

	


	<h1>UPDATE PLAYER DETAILS</h1>
	
	<%Player player = (Player) request.getAttribute("player"); %>

	<form action="update-player" method="post">

		

		<input type="number"  name="id" value="<%=player.getId()%>" readonly="readonly"> <br>
		
		<input type="text" name="title" value="<%=player.getTitle()%>" required="required"  > <br>
		
		<input type="number" name="age" value="<%=player.getAge()%>" required="required"  > <br>
		
		<input type="number" name="salary" value="<%=player.getSalary()%>" required="required"  > <br>
		
		<input type="text" name="team" value="<%=player.getTeam()%>" required="required"  > <br>
		
		<input type="text" name="nationality" value="<%=player.getNationality()%>" required="required"  > <br>
		
		<input type="submit" value="UPDATE">
		
	</form>
</body>
</html>