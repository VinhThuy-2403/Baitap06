<%@ page contentType="text/html; charset=UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html>
<head>
<title>Admin Home</title>
<style>
body { font-family: Arial, sans-serif; margin: 30px; background: #f4f6f9; }
h1 { color: #333; }
h2 { margin-top: 20px; color: #555; }
a, .btn { display: inline-block; margin: 10px 0; padding: 10px 15px; background: #007bff; color: #fff; text-decoration: none; border-radius: 4px; transition: 0.3s; }
a:hover, .btn:hover { background: #0056b3; }
.topbar { display:flex; justify-content: space-between; align-items:center; margin-bottom: 12px; }
.logout-form { margin: 0; }
.logout-btn { background:#dc3545; border:none; padding:8px 14px; border-radius:4px; color:#fff; cursor:pointer; }
.logout-btn:hover { background:#b42a36; }
.small { color:#666; font-size:14px; }
</style>
</head>
<body>

  <div class="topbar">
    <!-- HIỂN THỊ TÊN USER -->
    <!-- Nếu bạn lưu user vào session key "account" với field userName: -->
    <div class="small">Xin chào, <strong>${sessionScope.account.userName}</strong></div>
    <!-- Nếu bạn dùng sessionScope.user.username như trước, đổi dòng trên cho khớp. -->

    <!-- Nút Đăng xuất (POST /logout) -->
    <form class="logout-form" action="${pageContext.request.contextPath}/logout" method="post">
      <button type="submit" class="logout-btn">Đăng xuất</button>
    </form>
  </div>

  <h1>Welcome, ${sessionScope.account.userName} (Admin)!</h1>

  <h2>Manage Categories</h2>
  <a class="btn" href="${pageContext.request.contextPath}${role}/category/add">➕ Create New Category</a>
  <a class="btn" href="${pageContext.request.contextPath}${role}/category">📂 View All Categories</a>

  <h2>Manage Users</h2>
  <a class="btn" href="${pageContext.request.contextPath}${role}/user">👥 View All Users</a>

</body>
</html>
