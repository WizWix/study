<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="ko">
<head>
  <meta charset="utf-8">
  <meta http-equiv="X-UA-Compatible" content="IE=edge">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>RequestDispatcher</title>
</head>
<body>
<%
  pageContext.setAttribute("test", "test");
  request.setAttribute("test", "test");
  session.setAttribute("test", "test");
  application.setAttribute("test", "test");

  request.getRequestDispatcher("sec.jsp").forward(request, response);
%>
</body>
</html>
