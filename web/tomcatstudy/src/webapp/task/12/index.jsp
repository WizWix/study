<%@ page import="task.task12.Login" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="ko">
<head>
  <meta charset="utf-8">
  <meta http-equiv="X-UA-Compatible" content="IE=edge">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>JSTL 실습</title>
</head>
<body>
<h4>JSTL Core 라이브러리 실습 1</h4>
<c:set var="page1" value="page scope에 저장됨" scope="page"/>
<c:set var="request1" value="request scope에 저장됨" scope="request"/>
<c:set var="session1" value="session scope에 저장됨" scope="session"/>
<c:set var="application1" value="application scope에 저장됨" scope="application"/>
<p>
  <c:out value="Hello World"/><br>
  <c:out value="${page1}"/>
</p>
<h4>JSTL Core 라이브러리 실습 2</h4>
<c:set var="l" value="<%= new Login() %>"/>
<c:set target="${l}" property="id" value="abcd"/>
<c:set target="${l}" property="pw" value="1234"/>
<p>
  사용자 ID: <c:out value="${l.id}"/><br>
  사용자 PW: <c:out value="${l.pw}"/>
</p>
<h4>JSTL Core 라이브러리 실습 3</h4>
<p>
  삭제 전: <c:out value="${request1}"/><br>
  <c:remove var="request1"/>
  삭제 후: <c:out value="${request1}"/>
</p>
<h4>JSTL Core 라이브러리 실습 4</h4>
<p>
  <c:out value="${page1}"/><br>
  <c:out value="${request1}"/><br>
  <c:out value="${session1}"/><br>
  <c:out value="${application1}"/>
</p>
<h4>JSTL Core 라이브러리 실습 5</h4>
<c:set var="mc" value="빨강"/>
<c:if test="${mc.equals('빨강')}">
  <p>색상은 빨강색이다.</p>
</c:if>
<h4>JSTL Core 라이브러리 실습 6</h4>
<c:set var="grade" value="97.5"/>
<c:choose>
  <c:when test="${grade >= 97.0}">
    <p>학점은 S이다.</p>
  </c:when>
  <c:when test="${grade >= 90.0}">
    <p>학점은 A이다.</p>
  </c:when>
  <c:when test="${grade >= 80.0}">
    <p>학점은 B이다.</p>
  </c:when>
  <c:otherwise>
    <p>학점은 C이다.</p>
  </c:otherwise>
</c:choose>
</body>
</html>
