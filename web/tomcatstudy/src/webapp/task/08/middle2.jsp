<%@ page import="helper.ext.HttpServletExtension" %>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<% if (!HttpServletExtension.acceptsPostOnly(request, response)) return; %>
<!DOCTYPE html>
<html>
<head>
  <meta charset="utf-8">
  <meta http-equiv="X-UA-Compatible" content="IE=edge">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>RequestDispatcher Test Result</title>
  <link rel="stylesheet" type="text/css" href="../../_style/base.css"/>
</head>
<body>
<%
  String email = request.getParameter("email");
  String addr = request.getParameter("addr");
  String tel = request.getParameter("tel");

  session.setAttribute("email", email);
  session.setAttribute("addr", addr);
  session.setAttribute("tel", tel);
%>
<h2>${applicationScope.get("name")}님의 정보가 저장되었습니다.</h2>
<p><a href="result.jsp">확인하기</a></p>
</body>
</html>
