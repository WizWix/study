<%@ page import="project.proj01.Database" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="ko">
<head>
  <meta charset="utf-8">
  <meta http-equiv="X-UA-Compatible" content="IE=edge">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>Employee List</title>
  <link rel="stylesheet" type="text/css" href="../../_style/base.css"/>
</head>
<body>
<% pageContext.setAttribute("list", new Database().select()); %>
<h1>직원 목록</h1>
<table>
  <tr>
    <th>ID</th>
    <th>이름</th>
    <th>연봉</th>
    <th>부서 번호</th>
  </tr>
  <c:forEach items="${list}" var="e">
    <tr>
      <td>${e.id}</td>
      <td>${e.name}</td>
      <td>${e.salary}</td>
      <td>${e.deptNo}</td>
    </tr>
  </c:forEach>
</table>
</body>
</html>
