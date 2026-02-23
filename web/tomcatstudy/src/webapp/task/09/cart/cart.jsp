<%@ page import="helper.ext.CookieExtension" %>
<%@ page import="helper.ext.HttpServletExtension" %>
<%@ page import="task.task09.StringSet" %>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
  <meta charset="utf-8">
  <meta http-equiv="X-UA-Compatible" content="IE=edge">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>장바구니</title>
  <link rel="stylesheet" type="text/css" href="../../../_style/base.css"/>
</head>
<body>
<h2>장바구니</h2>
<%
  var cart = HttpServletExtension.getCookie(request, "cart");
  if (CookieExtension.isValid(cart)) {
    out.print("<ul>");
    var cartSet = StringSet.stringToSet(cart.getValue());
    for (String s : cartSet) out.println("<li>" + s.toUpperCase() + "</li>");
    out.print("</ul>");
  } else {
    out.println("<p>장바구니가 비어있습니다.</p>");
  }
%>
<p>
  <button onclick="window.location.href='empty.jsp'">장바구니 비우기</button>
</p>
<p>
  <button onclick="window.location.href='./'">상품 리스트로 이동</button>
</p>
</body>
</html>
