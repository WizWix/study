<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
  <title>Forward Test</title>
</head>
<body>
<h2>Forward</h2>
<form action="forward.jsp" method="post">
  <label for="name">이름: </label>
  <input type="text" id="name" name="name" value="홍길동">
  <br>
  <label for="age">나이: </label>
  <input type="number" id="age" name="age" value="20">
  <br>
  <label for="addr">주소: </label>
  <input type="text" id="addr" name="addr" value="서울시">
  <input type="hidden" name="forwardPage" value="forward_result.jsp">
  <br><br>
  <input type="submit" value="제출">
</form>
</body>
</html>
