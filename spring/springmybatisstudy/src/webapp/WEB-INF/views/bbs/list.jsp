<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="ko">
<head>
  <meta charset="utf-8">
  <meta http-equiv="X-UA-Compatible" content="IE=edge">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>BBS List</title>
  <link rel="stylesheet" href="<c:url value="/resources/_style/base.css"/>"/>
</head>
<body>
<table>
  <tr>
    <th>번호</th>
    <th>작성자</th>
    <th>내용</th>
    <th>번호</th>
  </tr>
  <c:forEach items="${list}" var="item" varStatus="s">
    <tr>
      <td>${item.mId}</td>
      <td>${item.mWriter}</td>
      <td>${item.mContent}</td>
      <td><button onclick="location.href='/bss/delete?id=${item.mId}'">삭제</button></td>
    </tr>
  </c:forEach>
</table>
</body>
</html>
