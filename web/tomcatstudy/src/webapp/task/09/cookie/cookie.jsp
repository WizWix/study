<%@ page import="helper.ext.HttpServletExtension" %>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
  <meta charset="utf-8">
  <meta http-equiv="X-UA-Compatible" content="IE=edge">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>쿠키 연습 결과</title>
  <link rel="stylesheet" type="text/css" href="../../../_style/base.css"/>
</head>
<body>
<%
  var c = HttpServletExtension.getCookie(request, "name");

  if (c != null) {
    out.println("<p>쿠키 이름: " + c.getName() + "<br>쿠키 값: " + c.getValue() + "<br>쿠키 수명: " + c.getMaxAge() + "</p>");
  } else {
    out.println("<p>쿠키 없음</p>");
  }
%>
</body>
</html>
