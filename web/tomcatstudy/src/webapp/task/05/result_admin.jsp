<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
  <meta charset="utf-8">
  <meta http-equiv="X-UA-Compatible" content="IE=edge">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>Logged as Admin</title>
</head>
<body style="background-color: yellow">
<h2>관리자로 로그인 성공</h2>
<p>${requestScope.get("name")} ${param.get("id")}님 환영합니다.</p>
</body>
</html>
