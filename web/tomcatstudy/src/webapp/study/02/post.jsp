<%@ page import="java.lang.String" %>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
  <title>Form Result (Post)</title>
</head>
<body>
<%
  String id = request.getParameter("id");
  String pw = request.getParameter("pw");
%>
<p>ID: <%= id %>
</p>
<p>PW: <%= pw %>
</p>
</body>
</html>
