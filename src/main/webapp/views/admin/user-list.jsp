<%@ page contentType="text/html; charset=UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html>
<head>
<title>User List - Admin</title>
<style>
  body { font-family: Arial, sans-serif; margin: 30px; background: #fdfdfd; }
  h1 { margin-bottom: 10px; }
  .top-bar { display:flex; align-items:center; gap:10px; margin: 10px 0 20px; }
  .btn { display:inline-block; padding:8px 14px; border-radius:4px; color:#fff; text-decoration:none; transition:.2s; }
  .btn:hover { opacity:.9; }
  .btn-add { background:#28a745; }
  .btn-back { background:#6c757d; }
  .btn-edit { background:#ffc107; color:#222; padding:6px 10px; }
  .btn-del  { background:#dc3545; padding:6px 10px; border:none; border-radius:4px; cursor:pointer; color:#fff; }
  table { width: 100%; border-collapse: collapse; background: #fff;
          box-shadow: 0 2px 6px rgba(0,0,0,0.1); }
  th, td { border: 1px solid #ddd; padding: 10px 12px; text-align: left; }
  th { background: #007bff; color: #fff; }
  tr:nth-child(even) { background: #f9f9f9; }
  tr:hover { background: #f1f1f1; }
  .actions { white-space: nowrap; display:flex; gap:6px; align-items:center; }
  form.inline { display:inline; margin:0; }
</style>
<script>
  function confirmDelete(username) {
    return confirm('Xoá user "' + username + '"? Hành động này không thể hoàn tác.');
  }
</script>
</head>
<body>
  <h1>User List</h1>

  <div class="top-bar">
    <a class="btn btn-back" href="${pageContext.request.contextPath}${role}/home">← Back Home</a>
    <a class="btn btn-add" href="${pageContext.request.contextPath}${role}/user/add">➕ Add User</a>
  </div>

  <table>
    <thead>
      <tr>
        <th style="width:70px;">ID</th>
        <th>Username</th>
        <th>Full name</th>
        <th>Email</th>
        <th style="width:90px;">RoleId</th>
        <th style="width:180px;">Actions</th>
      </tr>
    </thead>
    <tbody>
      <c:forEach var="u" items="${users}">
        <tr>
          <td>${u.id}</td>
          <td>${u.userName}</td>
          <td>${u.fullName}</td>
          <td>${u.email}</td>
          <td>${u.roleid}</td>
          <td class="actions">
            <a class="btn-edit" href="${pageContext.request.contextPath}${role}/user/edit?id=${u.id}">✏️ Edit</a>
            <form class="inline" action="${pageContext.request.contextPath}${role}/user/delete" method="post"
                  onsubmit="return confirmDelete('${u.userName}')">
              <input type="hidden" name="id" value="${u.id}">
              <button type="submit" class="btn-del">🗑 Delete</button>
            </form>
          </td>
        </tr>
      </c:forEach>
    </tbody>
  </table>
</body>
</html>
