
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ taglib prefix="c"
uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Admin Dashboard</title>
</head>

<body>

<h1>Admin Dashboard</h1>

<table border="1" cellpadding="10">

    <thead>
        <tr>
            <th>Student ID</th>
            <th>Student Name</th>
            <th>Student Email</th>
            <th>Course</th>
            <th>Action</th>
        </tr>
    </thead>

    <tbody>

        <c:forEach var="student" items="${students}">

            <tr>
                <td>${student.sid}</td>
                <td>${student.name}</td>
                <td>${student.email}</td>
                <td>${student.course}</td>     
				<td>
				
				    <!-- Edit Form -->
				    <form action="Edit"
				          method="post"
				          style="display:inline;">
				
				        <input type="hidden" name="sid" value="${student.sid}">
				
				        <button type="submit">Edit</button>
				
				    </form>
				
				    <!-- Delete Form -->
				    <form action="Delete"
				          method="post"
				          style="display:inline;"
				          onsubmit="return confirm('Are you sure you want to delete this student?');">
				
				        <input type="hidden" name="sid" value="${student.sid}">
				
				        <button type="submit">Delete</button>
				
				    </form>
				
				</td>

            </tr>

        </c:forEach>

    </tbody>

</table><br><br>
<a href="Register">+ New Register</a><br><br>
<a href="../Logout">Logout</a>
</body>
</html>
