<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Index Page</title>
</head>
<body>
	<h1>Welcome to Sunday EMS</h1>
	<form action="save">
	<input type="text" name="name" placeholder="Enter the name"><br><br>
	<input type="text" name="job" placeholder="Enter the job"><br><br>
	<input type="text" name="sal" placeholder="Enter the salary"><br><br>
	<button type="submit">Submit</button><br><br>
	</form>
	
	<a href="findall"> <button>View all Employees</button> </a>
</body>
</html>