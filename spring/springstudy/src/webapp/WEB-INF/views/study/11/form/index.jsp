<%--suppress ELValidationInspection,XmlUnresolvedReference--%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="ko">
<head>
  <meta charset="utf-8">
  <meta http-equiv="X-UA-Compatible" content="IE=edge">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>로그인</title>
  <link rel="stylesheet" href="<c:url value="/_style/base.css"/>"/>
</head>
<body>
<h1>로그인</h1>
<form:form modelAttribute="ch11_FormCommand">
  <p>
    <label for="loginType">로그인 타입 (form:select)</label>
    <form:select path="loginType" items="${loginTypes}"/>
  </p>
  <p>
    <label for="loginType">로그인 타입 (form:options)</label>
    <form:select path="loginType">
      <option value="">---- 선택하세요 ----</option>
      <form:options items="${loginTypes}"/>
    </form:select>
  </p>
  <p>
    <label>선호 OS</label>
    <form:checkboxes path="favoriteOsName" items="${favoriteOsNames}"/>
  </p>
  <p>
    <label>선호 OS</label>
    <form:checkboxes path="favoriteOsCode" items="${favoriteOsCodes}" itemValue="code" itemLabel="label"/>
  </p>
  <p>
    <label for="jobCode">직업 코드 (form:select)</label>
    <form:select path="jobCode">
      <option value="">---- 선택하세요 ----</option>
      <form:options items="${jobCodes}" itemValue="code" itemLabel="label"/>
    </form:select>
  </p>
  <p>
    <label for="allowNoti">알람 설정</label>
    <form:checkbox path="allowNoti"/>
  </p>
  <p><input type="submit" value="가입 완료"></p>
</form:form>
</body>
</html>
