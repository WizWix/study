<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="ko">
<head>
  <meta charset="utf-8">
  <meta http-equiv="X-UA-Compatible" content="IE=edge">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>결과</title>
  <link rel="stylesheet" href="<c:url value="/_style/base.css"/>"/>
</head>
<body>
<h1>응답 내용</h1>
<p>응답 내용:</p>
<ul>
  <%--suppress ELValidationInspection--%>
  <c:forEach var="res" items="${answer.responses}" varStatus="s">
    <li>${s.index + 1}번 문항: ${res}</li>
  </c:forEach>
</ul>
<%--suppress ELValidationInspection--%>
<p>응답자 직위: ${answer.p.position}</p>
<p>응답자 나이: ${answer.p.age}</p>
</body>
</html>
