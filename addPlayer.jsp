<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	
	<h1>ENTER PLAYERS DETAILS</h1>
	<form action="add-player" method="post">
		<input type="text" placeholder="ENTER TITLE" name="title"> <br>
		<input type="number" placeholder="ENTER AGE" name="age"> <br>
		<input type="number" placeholder="ENTER SALARY" name="salary"> <br>
		<input type="text" placeholder="ENTER TEAM" name="team"> <br>
		<input type="text" placeholder="ENTER NATIONALITY" name="nationality"> <br>
		<input type="submit" value="ADDPLAYER">
	</form>
	
</body>
</html>