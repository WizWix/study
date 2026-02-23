<%@ page contentType="text/html; charset=utf-8" %>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<!DOCTYPE html>
<html>
<head>
  <title><spring:message code="ch14.member.register"/></title>
</head>
<body>
<h2><spring:message code="ch14.term"/></h2>
<p>약관 내용</p>
<form action="./step2" method="post">
  <label>
    <input type="checkbox" name="agree" value="true">
    <spring:message code="ch14.term.agree"/>
  </label>
  <input type="submit" value="<spring:message code="ch14.next.btn" />"/>
</form>
</body>
</html>
