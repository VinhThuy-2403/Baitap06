<%@ page contentType="text/html; charset=UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html>
<head>
<title>Manager Home</title>
</head>
<body>
	<h1>Welcome, Manager!</h1>
	<h2>Manage Your Categories</h2>

	<a href="${pageContext.request.contextPath}${role}/category/add">
		Create New Category </a>
	<br>
	<br>
	<a href="${pageContext.request.contextPath}${role}/category"> View
		Your Categories </a>
</body>
</html>
