<%@ page contentType="text/html; charset=utf-8" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<!DOCTYPE html>
<html>
<head>
  <title><spring:message code="ch13.member.register"/></title>
</head>
<body>
<h2><spring:message code="ch13.member.info"/></h2>
<form:form action="step3" modelAttribute="registerRequest">
  <p>
    <label><spring:message code="ch13.email"/>:<br>
      <form:input path="email"/>
      <form:errors path="email"/>
    </label>
  </p>
  <p>
    <label><spring:message code="ch13.name"/>:<br>
      <form:input path="name"/>
      <form:errors path="name"/>
    </label>
  </p>
  <p>
    <label><spring:message code="ch13.password"/>:<br>
      <form:password path="password"/>
      <form:errors path="password"/>
    </label>
  </p>
  <p>
    <label><spring:message code="ch13.password.confirm"/>:<br>
      <form:password path="confirmPassword"/>
      <form:errors path="confirmPassword"/>
    </label>
  </p>
  <input type="submit" value="<spring:message code="ch13.register.btn" />">
</form:form>
</body>
</html>
