<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
  <meta charset="utf-8">
  <meta http-equiv="X-UA-Compatible" content="IE=edge">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>Add New Employee</title>
  <link rel="stylesheet" type="text/css" href="../../_style/base.css"/>
</head>
<body>
<h2>새 직원 정보 입력</h2>
<form action="result.jsp" method="post">
  <label for="id">ID: </label>
  <input type="number" id="id" name="id">
  <br>
  <label for="name">이름: </label>
  <input type="text" id="name" name="name">
  <br>
  <label for="salary">연봉: </label>
  <input type="number" id="salary" name="salary">
  <br>
  <label for="deptno">부서번호: </label>
  <input type="number" id="deptno" name="deptno">
  <br><br>
  <input type="submit" value="등록">
</form>
</body>
</html>
