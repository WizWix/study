<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="ko">
<head>
  <meta charset="utf-8">
  <meta http-equiv="X-UA-Compatible" content="IE=edge">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <link rel="stylesheet" type="text/css" href="../../../../_style/base.css"/>
  <title>상품 정보</title>
</head>
<body>
<p>
  사용자: ${param.user}<br>
  상품 코드: ${requestScope.code}<br>
  상품 이름: ${requestScope.get("name")}<br>
  단가 (EL): ${requestScope.price}<br> <!-- 'price' also works, but IDE doesn't like it -->
  단가 (JSTL): <c:out value="${requestScope.price}"/><br>
  단가 (JSP): <%= request.getAttribute("price") %><br> <!-- '.getParameter()' isn't available for this -->
</p>
</body>
</html>
