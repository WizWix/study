<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
  <meta charset="utf-8">
  <meta http-equiv="X-UA-Compatible" content="IE=edge">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>쿠키 연습</title>
  <link rel="stylesheet" type="text/css" href="../../../_style/base.css"/>
</head>
<body>
<%
  var c = new Cookie("name", "hongkildong");
  c.setMaxAge(3);
  response.addCookie(c);
  out.println("<p>쿠키 이름: " + c.getName() + "<br>쿠키 값: " + c.getValue() + "<br>쿠키 수명: " + c.getMaxAge() + "</p>");
%>
<p><a href="cookie.jsp">쿠키 값 확인하기</a></p>
</body>
</html>
