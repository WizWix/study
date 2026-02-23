<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="ko">
<head>
  <meta charset="utf-8">
  <meta http-equiv="X-UA-Compatible" content="IE=edge">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title><spring:message code="ch12.title.tos"/></title>
  <link rel="stylesheet" href="<c:url value="/_style/base.css"/>"/>
</head>
<body>
<h1><spring:message code="ch12.heading.tos"/></h1>
<p><spring:message code="ch12.message.term"/></p>
<form id="form" action="./input" method="post">
  <input type="checkbox" id="agree" name="agree"/>
  <label for="agree"><spring:message code="ch12.checkbox.term.agree"/></label>
  <input type="submit" value="<spring:message code="ch12.btn.next"/>"/>
</form>
<script>
  const f = document.getElementById('form');
  f.addEventListener('submit', (e) => {
    const a = document.getElementById('agree');
    if (!a.checked) {
      e.preventDefault();
      alert('약관에 동의해야 합니다.');
    }
  })
</script>
</body>
</html>
