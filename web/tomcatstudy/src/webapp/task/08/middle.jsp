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
  String name = request.getParameter("name");
  String id = request.getParameter("id");

  application.setAttribute("name", name);
  application.setAttribute("id", id);
%>

<p>${applicationScope.get("name")}님 반갑습니다.<br>${applicationScope.get("name")}님의 ID는 ${applicationScope.get("id")}입니다.</p>
<h2>Session 영역에 저장될 내용 입력</h2>
<form action="middle2.jsp" method="post">
  <label for="email">E-mail: </label>
  <input type="email" id="email" name="email" value="hong@example.com">
  <br>
  <label for="addr">주소: </label>
  <input type="text" id="addr" name="addr" value="서울시">
  <br>
  <label for="tel">전화: </label>
  <input type="tel" id="tel" name="tel" value="010-1111-2222">
  <br><br>
  <input type="submit" value="제출">
</form>
</body>
</html>
