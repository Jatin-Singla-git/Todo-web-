<%@page import="java.util.List"%>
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
    <input type="text" name="task" placeholder="Add task" required>
    <input type="hidden" name="action" value="add">
    <button>Add</button>
</form>
<br>
<a href="todo?action=undo">Undo Last Delete</a>
<br>
<ul>
<%
    List<String> tasks = (List<String>) request.getAttribute("tasks");
    if (tasks != null) {
        for (int i = 0; i < tasks.size(); i++) {
%>
    <li>
        <%= tasks.get(i) %>
        <a href="todo?action=delete&index=<%= i %>">Delete</a>
        <a href="edit.jsp?index=<%= i %>&value=<%= tasks.get(i) %>">Edit</a>
        
    </li>
<%
        }
    }
%>
</ul>
</body>
</html>