<%@ page contentType="text/html; charset=UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html>
<head>
<title>Create/Update Category - Manager</title>
</head>
<body>
	<h1>${category != null ? 'Edit' : 'Create'}Category</h1>
	<form
		action="${pageContext.request.contextPath}${role}/category${category != null ? '/edit' : '/add'}"
		method="post" enctype="multipart/form-data">

		<input type="hidden" name="id"
			value="${category != null ? category.cate_id : ''}"> <label
			for="name">Category Name</label> <input type="text" id="name"
			name="name" value="${category != null ? category.cateName : ''}"
			required /><br>
		<br> <label for="icon">Icon (Upload Image)</label> <input
			type="file" id="icon" name="icon" accept="image/*" /><br>
		<br>

		<button type="submit">${category != null ? 'Update' : 'Create'}
			Category</button>
	</form>
</body>
</html>
