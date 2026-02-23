<%@ page import="helper.ext.HttpServletExtension" %>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<% if (!HttpServletExtension.acceptsGetOnly(request, response)) return; %>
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
<table>
  <tr>
    <th colspan="2">Application 영역에 저장된 데이터</th>
  </tr>
  <tr>
    <th>이름</th>
    <td>${applicationScope.get("name")}</td>
  </tr>
  <tr>
    <th>아이디</th>
    <td>${applicationScope.get("id")}</td>
  </tr>
  <tr>
    <th colspan="2">Session 영역에 저장된 데이터</th>
  </tr>
  <tr>
    <th>주소</th>
    <td>${sessionScope.get("addr")}</td>
  </tr>
  <tr>
    <th>전화</th>
    <td>${sessionScope.get("tel")}</td>
  </tr>
  <tr>
    <th>E-mail</th>
    <td>${sessionScope.get("email")}</td>
  </tr>
</table>
</body>
</html>
