<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
  <meta charset="utf-8">
  <meta http-equiv="X-UA-Compatible" content="IE=edge">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>RequestDispatcher Test Result</title>
  <link rel="stylesheet" type="text/css" href="../../_style/base.css"/>
</head>
<body>
<h2>Application 영역에 저장될 내용 입력</h2>
<form action="middle.jsp" method="post">
  <label for="name">이름: </label>
  <input type="text" id="name" name="name" value="홍길동">
  <br>
  <label for="id">ID: </label>
  <input type="text" id="id" name="id" value="hong">
  <br><br>
  <input type="submit" value="제출">
</form>
</body>
</html>
