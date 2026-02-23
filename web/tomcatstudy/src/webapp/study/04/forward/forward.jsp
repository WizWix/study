<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<% request.setCharacterEncoding("utf-8"); %>
<!-- This page won't be rendered to client properly because of forwarding -->
<!-- Something like one-way trip -->
<!DOCTYPE html>
<html>
<head>
  <title>Forward Start (Invisible)</title>
</head>
<body>
<jsp:forward page='<%= request.getParameter("forwardPage") %>'>
  <jsp:param name="tel" value="010-1234-5678"/>
</jsp:forward>
<!-- The line below jsp:forward won't be executed -->
<p>This won't be displayed</p>
</body>
</html>
<!-- NOTE: Mixing code block is possible like this: -->
<%--
<%
  if (true) {
%>
<jsp:forward page="">
  <jsp:param name="" value=""/>
</jsp:forward>
<%
  }
%>
--%>
