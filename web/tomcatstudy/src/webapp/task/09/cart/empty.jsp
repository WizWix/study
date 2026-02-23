<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
  <meta charset="utf-8">
  <meta http-equiv="X-UA-Compatible" content="IE=edge">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>장바구니 비우기 완료</title>
  <link rel="stylesheet" type="text/css" href="../../../_style/base.css"/>
</head>
<body>
<%
  var c = new Cookie("cart", "");
  c.setMaxAge(0);
  response.addCookie(c);
%>
<p>장바구니를 비웠습니다.</p>
<p><button onclick="window.location.href='cart.jsp'">장바구니로 이동</button></p>
<p><button onclick="window.location.href='./'">상품 리스트로 이동</button></p>
</body>
</html>
