<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ taglib prefix="c"
uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<!-- Success Alert -->
	<c:if test="${not empty success}">
	    <div class="alert alert-success alert-dismissible fade show"
	         role="alert">
	
	        ${success}
	
	        <button type="button" class="btn-close"
	                data-bs-dismiss="alert"></button>
	    </div>
	</c:if>
	
	<!-- Error Alert -->
	<c:if test="${not empty error}">
	    <div class="alert alert-danger alert-dismissible fade show"
	         role="alert">
	
	        ${error}
	
	        <button type="button" class="btn-close"
	                data-bs-dismiss="alert"></button>
	    </div>
	</c:if>
	<center>
		<h1>Welcome to the portal</h1>
		<h2>Please login</h2>
		<form action="Login" method="post">
			<input type="text" name="username" placeholder="Please enter username"><br><br>
			<input type="password" name="password" placeholder="Please enter password"><br><br>
			<input type="submit" value="Login" >
		</form>
	</center>
</body>
</html>