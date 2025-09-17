<%@ page contentType="text/html; charset=UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html>
<head>
<title>Category List - Admin</title>
<style>
    body {
        font-family: Arial, sans-serif;
        margin: 30px;
        background: #fdfdfd;
    }
    h1 {
        margin-bottom: 20px;
    }
    .top-bar {
        margin-bottom: 15px;
    }
    .btn-add {
        display: inline-block;
        padding: 8px 15px;
        background: #28a745;
        color: #fff;
        text-decoration: none;
        border-radius: 4px;
        font-size: 14px;
        transition: 0.3s;
    }
    .btn-add:hover {
        background: #218838;
    }
    table {
        width: 80%;
        border-collapse: collapse;
        background: #fff;
        box-shadow: 0 2px 6px rgba(0,0,0,0.1);
    }
    th, td {
        border: 1px solid #ddd;
        padding: 12px 15px;
        text-align: center;
    }
    th {
        background: #007bff;
        color: #fff;
    }
    tr:nth-child(even) {
        background: #f9f9f9;
    }
    tr:hover {
        background: #f1f1f1;
    }
    a {
        color: #007bff;
        text-decoration: none;
        margin: 0 5px;
    }
    a:hover {
        text-decoration: underline;
    }
    button {
        background: #dc3545;
        color: #fff;
        border: none;
        padding: 6px 12px;
        border-radius: 4px;
        cursor: pointer;
    }
    button:hover {
        background: #a71d2a;
    }
    img {
        border-radius: 4px;
    }
</style>
</head>
<body>
	<h1>Category List</h1>
	
	<div class="top-bar">
	    <a class="btn-add" href="${pageContext.request.contextPath}${role}/category/add">➕ Add Category</a>
	</div>
	
	<table>
		<thead>
			<tr>
				<th>Category Name</th>
				<th>Icon</th>
				<th>Actions</th>
			</tr>
		</thead>
		<tbody>
			<c:forEach var="category" items="${categories}">
				<tr>
					<td>${category.cateName}</td>
					<td><img src="${category.icon}" alt="Icon" width="50" height="50" /></td>
					<td>
						<a href="${pageContext.request.contextPath}${role}/category/edit?id=${category.cate_id}">
							✏️ Edit
						</a>
						<form action="${pageContext.request.contextPath}${role}/category/delete"
						      method="post" style="display: inline">
							<input type="hidden" name="id" value="${category.cate_id}" />
							<button type="submit">🗑 Delete</button>
						</form>
					</td>
				</tr>
			</c:forEach>
		</tbody>
	</table>
</body>
</html>
