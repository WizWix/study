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
<h2>상품 리스트</h2>
<form action="save.jsp" method="post">
  <input type="radio" id="bmw" name="car" value="bmw"><label for="bmw">BMW</label><br>
  <input type="radio" id="sm5" name="car" value="sm5"><label for="sm5">SM5</label><br>
  <input type="radio" id="k7" name="car" value="k7"><label for="k7">K7</label><br>
  <br>
  <input type="submit" value="저장">
</form>
<p>
  <button onclick="window.location.href='cart.jsp'">장바구니로 이동</button>
</p>
</body>
</html>
