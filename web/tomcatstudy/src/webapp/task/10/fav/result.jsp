<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="ko">
<head>
  <meta charset="utf-8">
  <meta http-equiv="X-UA-Compatible" content="IE=edge">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>선호 결과</title>
</head>
<body>
<h2>선호 테스트</h2>
<p>당신은 ${param.containsKey("food") ? param.get("food") : "null"}와(과) ${param.containsKey("animal") ? param.get("animal") : "null"}을(를) 좋아합니다.</p>
</body>
</html>
