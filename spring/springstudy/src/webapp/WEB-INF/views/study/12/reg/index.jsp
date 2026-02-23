<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="ko">
<head>
  <meta charset="utf-8">
  <meta http-equiv="X-UA-Compatible" content="IE=edge">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title><spring:message code="ch12.title.register"/></title>
  <link rel="stylesheet" href="<c:url value="/_style/base.css"/>"/>
</head>
<body>
<h1><spring:message code="ch12.heading.welcome"/></h1>
<form action="./reg/tos" method="post">
  <%--suppress HtmlFormInputWithoutLabel --%>
  <input type="submit" value="<spring:message code="ch12.btn.register"/>">
</form>
</body>
</html>
