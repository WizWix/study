<%@ page import="helper.ext.StringExtension" %>
<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="ko">
<head>
  <meta charset="utf-8">
  <meta http-equiv="X-UA-Compatible" content="IE=edge">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>Session Login Test</title>
</head>
<body>
<%
  var s = (String) session.getAttribute("login");
  if (StringExtension.isValid(s)) {
    out.println("<p>이미 %s으로 로그인했습니다.</p>".formatted(s));
    out.println("<p><button onclick=\"window.location.href='logout.jsp'\">로그아웃</button></p>");
    return;
  } else {
%>
<form action="login.jsp" method="post">
  <label for="id">ID: </label><input type="text" id="id" name="id" value="hong"><br>
  <label for="pw">PW: </label><input type="password" id="pw" name="pw" value="1234"><br>
  <br>
  <input type="submit" value="로그인">
  <input type="reset" value="다시 작성">
</form>
<% } %>
</body>
</html>
