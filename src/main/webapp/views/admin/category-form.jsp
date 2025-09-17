<%@ page contentType="text/html; charset=UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html>
<head>
<title>Create/Update Category - Admin</title>
<style>
    body {
        font-family: Arial, sans-serif;
        margin: 30px;
        background: #f9fafc;
    }
    h1 {
        margin-bottom: 20px;
    }
    form {
        width: 400px;
        padding: 20px;
        background: #fff;
        border-radius: 6px;
        box-shadow: 0 2px 6px rgba(0,0,0,0.1);
    }
    label {
        display: block;
        margin-top: 15px;
        font-weight: bold;
    }
    input[type=text], input[type=file] {
        width: 100%;
        padding: 8px;
        margin-top: 5px;
        border: 1px solid #ddd;
        border-radius: 4px;
    }
    button {
        margin-top: 20px;
        width: 100%;
        padding: 10px;
        background: #28a745;
        color: #fff;
        border: none;
        border-radius: 4px;
        font-size: 16px;
        cursor: pointer;
    }
    button:hover {
        background: #218838;
    }
</style>
</head>
<body>
    <h1>${category != null ? 'Edit' : 'Create'} Category</h1>
    <form action="${pageContext.request.contextPath}${role}/category${category != null ? '/edit' : '/add'}"
          method="post" enctype="multipart/form-data">
        
        <input type="hidden" name="id" value="${category != null ? category.cate_id : ''}">
        
        <label for="name">Category Name</label>
        <input type="text" id="name" name="name"
               value="${category != null ? category.cateName : ''}" required />
        
        <label for="icon">Icon (Upload Image)</label>
        <input type="file" id="icon" name="icon" accept="image/*" />
        
        <button type="submit">${category != null ? 'Update' : 'Create'} Category</button>
    </form>
</body>
</html>
