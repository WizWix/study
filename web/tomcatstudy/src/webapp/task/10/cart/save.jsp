<%@ page import="helper.ext.StringExtension" %>
<%@ page import="java.util.ArrayList" %>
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
  var sc = session.getAttribute("cart");
  ArrayList<String> c;
  if (sc instanceof ArrayList<?> tc) {
    if (tc.stream().allMatch(i -> i instanceof String)) {
      //noinspection unchecked
      c = (ArrayList<String>) tc;
    } else {
      c = new ArrayList<>();
      session.setAttribute("cart", c);
    }
  } else {
    c = new ArrayList<>();
    session.setAttribute("cart", c);
  }

  String car = request.getParameter("car");
  if (StringExtension.isValid(car)) {
    c.add(car);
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
