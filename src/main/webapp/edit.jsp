<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<form action="todo" method="post">
    <input type="text" name="task" value="<%= request.getParameter("value") %>" required>
    <input type="hidden" name="index" value="<%= request.getParameter("index") %>">
    <input type="hidden" name="action" value="update">
    <button>Update</button>
</form>

</body>
</html>