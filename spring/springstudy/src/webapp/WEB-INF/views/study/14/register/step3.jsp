<%@ page contentType="text/html; charset=utf-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<!DOCTYPE html>
<html>
<head>
  <title><spring:message code="ch14.member.register"/></title>
</head>
<body>
<p>
  <spring:message code="ch14.register.done">
    <spring:argument value="${registerRequest.name}"/>
    <spring:argument value="${registerRequest.email}"/>
  </spring:message>
</p>
<p>
  <a href="<c:url value='/study/14/main'/>">
    [<spring:message code="ch14.go.main"/>]
  </a>
</p>
</body>
</html>
