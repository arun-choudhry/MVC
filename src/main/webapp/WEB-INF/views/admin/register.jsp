<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<h1>Register new User</h1>
	<form action="Register" method="post">
		<input type="text" name="name" placeholder="Please enter name "><br><br>
		<input type="email" name="email" placeholder="Please enter email "><br><br>
		<input type="text" name="username" placeholder="Please enter username "><br><br>
		<input type="text" name="course" placeholder="Please enter course "><br><br>
		<input type="text" name="role" placeholder="Please enter role "><br><br>
		<input type="submit" value="Register">
	</form><br><br>
	<a href="Dashboard">Back to Dashboard</a><br><br>
	<a href="../Logout">Logout</a>
</body>
</html>