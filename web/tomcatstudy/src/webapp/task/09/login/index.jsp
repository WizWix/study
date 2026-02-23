<%--suppress IfStatementWithIdenticalBranches--%>
<%@ page import="helper.ext.HttpServletExtension" %>
<%@ page import="java.lang.String" %>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
  <meta charset="utf-8">
  <meta http-equiv="X-UA-Compatible" content="IE=edge">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>로그인 연습</title>
  <link rel="stylesheet" type="text/css" href="../../../_style/base.css"/>
</head>
<body>
<%
  var c = HttpServletExtension.getCookie(request, "login");
  String userId = (c != null) ? c.getValue() : null;
%>
<% if (userId == null) { %>
<form action="login.jsp" method="post">
  <label for="id">ID: </label><input type="text" id="id" name="id" value="hong"><br>
  <label for="pw">PW: </label><input type="password" id="pw" name="pw" value="1234"><br>
  <br>
  <input type="submit" value="로그인">
</form>
<% } else { %>
<p>현재 <%= userId %>로 로그인 됨</p>
<button onclick="window.location.href='logout.jsp'">로그아웃</button>
<% } %>
</body>
</html>
