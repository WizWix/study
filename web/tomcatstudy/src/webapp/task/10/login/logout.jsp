<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<% if (session != null) session.removeAttribute("login"); %>
<!DOCTYPE html>
<html lang="ko">
<head>
  <meta charset="utf-8">
  <meta http-equiv="X-UA-Compatible" content="IE=edge">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>Logged Out</title>
</head>
<body>
<p>로그아웃 되었습니다.</p>
<p><button onclick="window.location.href='./'">로그인 페이지로 이동</button></p>
</body>
</html>
