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
<p>이름: ${param.get("name")}<br>나이: ${param.get("age")}<br>주소: ${requestScope.get("addr")}<br>전화: ${requestScope.get("tel")}</p>
<p>${requestScope.get("user").toString()}</p>
</body>
</html>
