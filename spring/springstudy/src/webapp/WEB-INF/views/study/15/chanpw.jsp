<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="ko">
<head>
  <meta charset="utf-8">
  <meta http-equiv="X-UA-Compatible" content="IE=edge">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>Title</title>
</head>
<body>
<form:form modelAttribute="ch15_ChangePasswordCommand2" action="/study/15/api/members/chanpw">
  <form:input type="email" path="email"/>
  <form:password path="currentPassword"/>
  <form:password path="newPassword"/>
  <input type="submit"/>
</form:form>
</body>
</html>
