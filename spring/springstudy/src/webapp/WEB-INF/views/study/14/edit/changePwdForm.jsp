<%@ page contentType="text/html; charset=utf-8" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<!DOCTYPE html>
<html>
<head>
  <title><spring:message code="ch14.change.pwd.title"/></title>
</head>
<body>
<form:form modelAttribute="Ch14_ChangePasswordCommand">
  <p>
    <label><spring:message code="ch14.currentPassword"/>:<br>
      <form:input path="currentPassword"/>
      <form:errors path="currentPassword"/>
    </label>
  </p>
  <p>
    <label><spring:message code="ch14.newPassword"/>:<br>
      <form:password path="newPassword"/>
      <form:errors path="newPassword"/>
    </label>
  </p>
  <input type="submit" value="<spring:message code="ch14.change.btn" />">
</form:form>
</body>
</html>
