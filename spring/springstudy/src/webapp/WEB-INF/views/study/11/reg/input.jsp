<%@ taglib prefix="c" uri="http://java.sun.com/jstl/core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="ko">
<head>
  <meta charset="utf-8">
  <meta http-equiv="X-UA-Compatible" content="IE=edge">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>회원 정보 입력</title>
  <link rel="stylesheet" href="<c:url value="/_style/base.css"/>"/>
</head>
<body>
<h1>회원 정보 입력</h1>
<form:form id="form" action="./done" method="post" modelAttribute="rr">
  <p><label for="email">이메일: </label><br><form:input path="email" type="email" id="email" name="email"/></p>
  <p><label for="name">이름: </label><br><form:input path="name" id="name" name="name"/></p>
  <p><label for="password1">비밀번호: </label><br><form:input path="password1" type="password" id="password1" name="password1"/></p>
  <p><label for="password2">비밀번호 확인: </label><br><form:input path="password2" type="password" id="password2" name="password2"/></p>
  <br>
  <input type="submit" value="제출">
</form:form>
<script>
  const f = document.getElementById('form');
  f.addEventListener('submit', (e) => {
    const pw1 = document.getElementById('password1');
    const pw2 = document.getElementById('password2');
    if (pw1.value !== pw2.value) {
      e.preventDefault();
      alert('비밀번호가 일치하지 않습니다.')
      pw1.value = '';
      pw2.value = '';
    }
  });
</script>
</body>
</html>
