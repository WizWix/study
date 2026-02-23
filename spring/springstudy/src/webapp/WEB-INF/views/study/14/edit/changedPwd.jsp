<%@ page contentType="text/html; charset=utf-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<!DOCTYPE html>
<html>
<head>
  <title><spring:message code="ch14.change.pwd.title"/></title>
</head>
<body>
<p><spring:message code="ch14.change.pwd.done"/></p>
<p><a href="<c:url value='/study/14/main'/>">[<spring:message code="ch14.go.main"/>]</a></p>
</body>
</html>
