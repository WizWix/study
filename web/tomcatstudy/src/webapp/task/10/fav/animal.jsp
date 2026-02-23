<%--suppress HtmlFormInputWithoutLabel--%>
<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="ko">
<head>
  <meta charset="utf-8">
  <meta http-equiv="X-UA-Compatible" content="IE=edge">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>선호 테스트</title>
</head>
<body>
<h2>좋아하는 음식은?</h2>
<%--suppress HtmlUnknownTarget--%>
<form action="result">
  <input type="text" name="food" value="<%= request.getParameter("food") %>" hidden="hidden">
  <input type="text" name="animal" value="고양이">
  <input type="submit" value="확인">
</form>
</body>
</html>
