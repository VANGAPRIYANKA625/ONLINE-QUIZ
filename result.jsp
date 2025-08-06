<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<html>
<head><title>Result</title></head>
<body>
<h2>Your Score: <%= request.getAttribute("score") %></h2>
<a href="index.jsp">Try Again</a>
</body>
</html>