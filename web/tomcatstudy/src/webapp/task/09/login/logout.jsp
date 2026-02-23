<%@ page import="helper.ext.HttpServletExtension" %>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
  <meta charset="utf-8">
  <meta http-equiv="X-UA-Compatible" content="IE=edge">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>로그아웃 결과</title>
  <link rel="stylesheet" type="text/css" href="../../../_style/base.css"/>
</head>
<body>
<%
  var c = HttpServletExtension.getCookie(request, "login");
  if (c == null) {
    out.println("<p>이미 로그아웃되었습니다.</p>");
  } else {
    c.setMaxAge(0);
    response.addCookie(c);
    out.println("<p>로그아웃되었습니다.</p>");
  }
%>
<button onclick="window.location.href='../login'">돌아가기</button>
</body>
</html>
