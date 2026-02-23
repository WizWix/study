<%--@elvariable id="name" type="java.lang.String"--%>
<%@ taglib prefix="c" uri="http://java.sun.com/jstl/core" %>
<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="ko">
<head>
  <meta charset="utf-8">
  <meta http-equiv="X-UA-Compatible" content="IE=edge">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>완료</title>
  <link rel="stylesheet" href="<c:url value="/_style/base.css"/>"/>
</head>
<body>
<p><b>${name}</b>님의 회원 가입이 완료되었습니다.</p>
<p><button onclick="window.location.href='../reg'">초기 화면으로 이동</button></p>
</body>
</html>
