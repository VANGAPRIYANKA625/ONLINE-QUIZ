<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.*, quizapp.Question, quizapp.QuizData" %>
<html>
<head><title>Quiz</title></head>
<body>
<form action="QuizServlet" method="post">
<%
    List<Question> questions = QuizData.getQuestions();
    for(int i=0; i<questions.size(); i++){
        Question q = questions.get(i);
%>
    <p><b><%= q.getQuestion() %></b></p>
    <% for(int j=0; j<q.getOptions().length; j++){ %>
        <input type="radio" name="q<%= i %>" value="<%= j+1 %>"><%= q.getOptions()[j] %><br>
    <% } %>
    <br>
<% } %>
<input type="submit" value="Submit Quiz">
</form>
</body>
</html>