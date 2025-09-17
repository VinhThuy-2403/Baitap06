<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>${user != null ? 'Edit User' : 'Add User'}</title>
<style>
body {
	font-family: Arial, sans-serif;
	margin: 30px;
	background: #f9fafc;
}

h1 {
	margin-bottom: 16px;
}

.wrap {
	max-width: 520px;
}

.alert {
	padding: 10px 12px;
	border-radius: 4px;
	margin-bottom: 12px;
}

.alert.error {
	background: #fdecea;
	color: #b71c1c;
	border: 1px solid #f5c6cb;
}

.alert.success {
	background: #e8f5e9;
	color: #1b5e20;
	border: 1px solid #c3e6cb;
}

form {
	background: #fff;
	padding: 20px;
	border-radius: 6px;
	box-shadow: 0 2px 6px rgba(0, 0, 0, 0.1);
}

label {
	display: block;
	margin-top: 12px;
	font-weight: bold;
}

input, select {
	width: 100%;
	padding: 9px;
	margin-top: 6px;
	border: 1px solid #ddd;
	border-radius: 4px;
	box-sizing: border-box;
}

.row {
	display: flex;
	gap: 12px;
}

.row>div {
	flex: 1;
}

.actions {
	margin-top: 18px;
	display: flex;
	gap: 8px;
}

.btn {
	padding: 10px 14px;
	border: none;
	border-radius: 4px;
	cursor: pointer;
	color: #fff;
}

.btn-save {
	background: #28a745;
}

.btn-back {
	background: #6c757d;
	text-decoration: none;
	line-height: 36px;
	display: inline-block;
	padding: 0 14px;
}
</style>
</head>
<body>
	<div class="wrap">
		<h1>${user != null ? 'Edit User' : 'Add User'}</h1>

		<c:if test="${not empty error}">
			<div class="alert error">${error}</div>
		</c:if>
		<c:if test="${not empty msg}">
			<div class="alert success">${msg}</div>
		</c:if>

		<form
			action="${pageContext.request.contextPath}${role}/user${user != null ? '/edit' : '/add'}"
			method="post" accept-charset="UTF-8" autocomplete="off">
			<c:if test="${user != null}">
				<input type="hidden" name="id" value="${user.id}">
			</c:if>

			<label>Username *</label> <input type="text" name="userName" required
				value="${user != null ? user.userName : ''}"> <label>Password
				${user == null ? '*' : '(để trống nếu không đổi)'} </label> <input
				type="password" name="passWord"
				<c:if test="${user == null}">required</c:if>> <label>Email
				*</label> <input type="email" name="email" required
				value="${user != null ? user.email : ''}">

			<div class="row">
				<div>
					<label>Full name</label> <input type="text" name="fullName"
						value="${user != null ? user.fullName : ''}">
				</div>
				<div>
					<label>Phone</label> <input type="text" name="phone"
						value="${user != null ? user.phone : ''}">
				</div>
			</div>

			<label>Role ID</label> <select name="roleid">
				<option value="">-- chọn --</option>
				<option value="1"
					<c:if test="${user != null && user.roleid == 1}">selected</c:if>>1
					- USER</option>
				<option value="2"
					<c:if test="${user != null && user.roleid == 2}">selected</c:if>>2
					- MANAGER</option>
				<option value="3"
					<c:if test="${user != null && user.roleid == 3}">selected</c:if>>3
					- ADMIN</option>
			</select>

			<div class="actions">
				<button type="submit" class="btn btn-save">${user != null ? 'Save Changes' : 'Save'}</button>
				<a class="btn-back"
					href="${pageContext.request.contextPath}${role}/user">Back</a>
			</div>
		</form>

	</div>
</body>
</html>
