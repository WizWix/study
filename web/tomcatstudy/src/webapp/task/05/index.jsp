<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
  <meta charset="utf-8">
  <meta http-equiv="X-UA-Compatible" content="IE=edge">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>Login</title>
</head>
<body>
<h2>로그인</h2>
<form action="result.jsp" method="post">
  <label for="id">ID: </label>
  <input type="text" id="id" name="id" value="admin">
  <br>
  <label for="pw">PW: </label>
  <input type="password" id="pw" name="pw" value="1234">
  <br>
  <input type="radio" id="type-user" name="type" value="user"><label for="type-user">사용자</label>
  <input type="radio" id="type-admin" name="type" value="admin"><label for="type-admin">관리자</label>
  <br><br>
  <input type="submit" value="로그인">
</form>
</body>
</html>
