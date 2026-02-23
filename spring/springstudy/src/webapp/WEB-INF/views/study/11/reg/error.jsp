<%@ taglib prefix="c" uri="http://java.sun.com/jstl/core" %>
<jsp:useBean id="reason" scope="request" type="java.lang.String"/>
<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="ko">
<head>
  <meta charset="utf-8">
  <meta http-equiv="X-UA-Compatible" content="IE=edge">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>오류</title>
  <link rel="stylesheet" href="<c:url value="/_style/base.css"/>"/>
</head>
<body>
<h1>오류</h1>
<p>${reason}</p>
<button onclick="window.location.href='../reg'">메인 화면으로 이동</button>
</body>
</html>
