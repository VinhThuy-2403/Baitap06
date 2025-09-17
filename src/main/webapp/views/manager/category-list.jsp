<%@ page contentType="text/html; charset=UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html>
<head>
<title>Category List - Manager</title>
</head>
<body>
	<h1>Category List</h1>
	<table border="1">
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
					<td><img src="${category.icon}" alt="Icon" width="50"
						height="50" /></td>
					<td><c:if
							test="${category.user.id == sessionScope.user.id || sessionScope.user.roleid == 3}">
							<a
								href="${pageContext.request.contextPath}${role}/category/edit?id=${category.cate_id}">
								Edit </a> | 
                            <a
								href="${pageContext.request.contextPath}${role}/category/delete?id=${category.cate_id}">
								Delete </a>
						</c:if></td>
				</tr>
			</c:forEach>
		</tbody>
	</table>
</body>
</html>
