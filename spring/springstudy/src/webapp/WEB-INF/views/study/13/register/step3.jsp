<%@ page contentType="text/html; charset=utf-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<!DOCTYPE html>
<html>
<head>
  <title><spring:message code="ch13.member.register"/></title>
</head>
<body>
<p>
  <spring:message code="ch13.register.done">
    <spring:argument value="${registerRequest.name}"/>
    <spring:argument value="${registerRequest.email}"/>
  </spring:message>
</p>
<p>
  <a href="<c:url value='/study/13/main'/>">
    [<spring:message code="ch13.go.main"/>]
  </a>
</p>
</body>
</html>
