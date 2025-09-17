<%@ page contentType="text/html; charset=UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html>
<head>
<title>Login</title>
<style>
body {
	font-family: Arial, sans-serif;
	background: #111; /* đen đậm */
	color: #eee; /* chữ trắng */
	display: flex;
	justify-content: center;
	align-items: center;
	height: 100vh;
	margin: 0;
}

.login-container {
	background: #fff; /* nền form trắng */
	color: #000; /* chữ đen */
	padding: 2rem 2.5rem;
	border-radius: 12px;
	box-shadow: 0 4px 12px rgba(255, 255, 255, 0.1);
	width: 320px;
	text-align: center;
}

.login-container h2 {
	margin-bottom: 1.5rem;
	font-size: 22px;
	color: #111;
}

.form-group {
	margin-bottom: 1rem;
	text-align: left;
}

label {
	display: block;
	font-weight: bold;
	margin-bottom: 0.3rem;
}

input[type="text"], input[type="password"] {
	width: 100%;
	padding: 0.6rem;
	border: 1px solid #aaa;
	border-radius: 6px;
	font-size: 14px;
}

input[type="text"]:focus, input[type="password"]:focus {
	outline: none;
	border-color: #000;
}

button {
	width: 100%;
	padding: 0.7rem;
	background: #000;
	color: #fff;
	font-weight: bold;
	border: none;
	border-radius: 6px;
	cursor: pointer;
	transition: background 0.2s ease-in-out;
}

button:hover {
	background: #333;
}

/* style cho alert lỗi */
.error {
	margin-top: 1rem;
	color: red;
	font-size: 14px;
}
</style>
</head>
<body>
	<div class="login-container">
		<h2>Đăng nhập</h2>
		<form method="post" action="${pageContext.request.contextPath}/login">
			<div class="form-group">
				<label>Username</label> 
				<input type="text" name="username" required>
			</div>
			<div class="form-group">
				<label>Password</label> 
				<input type="password" name="password" required>
			</div>
			<button type="submit">Login</button>
		</form>

		<!-- Hiển thị thông báo nếu có -->
		<c:if test="${not empty alert}">
			<div class="error">${alert}</div>
		</c:if>
	</div>
</body>
</html>
