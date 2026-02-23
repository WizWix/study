<%@ page import="helper.ext.HttpServletExtension" %>
<%@ page import="task.task09.StringSet" %>
<%@ page import="java.util.Set" %>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
  <meta charset="utf-8">
  <meta http-equiv="X-UA-Compatible" content="IE=edge">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>상품 리스트</title>
  <link rel="stylesheet" type="text/css" href="../../../_style/base.css"/>
</head>
<body>
<%
  var c = HttpServletExtension.getCookie(request, "cart");
  if (c == null) c = new Cookie("cart", "");

  String car = request.getParameter("car");
  if (car != null) {
    Set<String> cartSet = StringSet.stringToSet(c.getValue());
    cartSet.add(car);
    c.setValue(StringSet.setToString(cartSet));
    response.addCookie(c);
    out.println("<p>장바구니에 %s를 추가했습니다.</p>".formatted(car.toUpperCase()));
  } else {
    out.println("<p>상품이 선택되지 않았습니다.</p>");
  }
%>
<p>
  <button onclick="window.location.href='cart.jsp'">장바구니로 이동</button>
</p>
<p>
  <button onclick="window.location.href='./'">상품 리스트로 이동</button>
</p>
</body>
</html>
